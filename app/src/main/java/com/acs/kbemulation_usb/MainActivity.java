package com.acs.kbemulation_usb;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.PendingIntentCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.acs.smartcard.CommunicationErrorException;
import com.acs.smartcard.Reader;
import com.acs.smartcard.ReaderException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public class MainActivity extends AppCompatActivity {

    private static final String ACTION_USB_PERMISSION =
            "com.acs.kbemulation_usb.USB_PERMISSION";

    private static final int STATE_SCAN = 0;
    private static final int STATE_CONNECT = 1;
    private static final int STATE_DISCONNECT = 2;

    private static final String KEY_CONNECTION_STATE = "connection_state";
    private static final String KEY_READER_DEVICE_NAMES = "reader_device_names";
    private static final String KEY_READER_DISPLAY_NAMES = "reader_display_names";
    private static final String KEY_READER_SELECTED_POS = "reader_selected_pos";
    private static final String KEY_SLOT_ITEMS = "slot_items";
    private static final String KEY_SLOT_SELECTED_POS = "slot_selected_pos";
    private static final String KEY_TEST_NO_TEXT = "test_no_text";
    private static final String KEY_LANGUAGE_SELECTED_POS = "language_selected_pos";
    private static final String KEY_APDU_LOG = "apdu_log";
    private static final String KEY_UID_LOG = "uid_log";

    private UsbManager mUsbManager;
    private Reader mReader;
    private PendingIntent mPermissionIntent;
    private ExecutorService mUsbExecutor;

    private Spinner mReaderSpinner;
    private ArrayAdapter<ReaderItem> mReaderAdapter;

    private Spinner mSlotSpinner;
    private ArrayAdapter<String> mSlotAdapter;

    private Spinner mLanguageSpinner;

    private Button mScanConnectButton;
    private Button mStartButton;
    private Button mCheckButton;
    private EditText mTestNoEditText;

    private ScrollView mApduVerticalScrollView;
    private TextView mApduTextView;
    private EditText mUidEditText;

    private static final int CONTROL_RESPONSE_BUFFER_SIZE = 65538;

    private static final String[] INIT_ESCAPE_COMMANDS = {
            "E0 00 00 21 01 07",
            "E0 00 01 20 02 77 0F",
            "E0 00 00 90 02 30 00",
            "E0 00 00 91 03 2C 2C FF",
            "E0 00 00 93 01 00",
            "E0 00 00 94 01 00",
            "E0 00 00 E6 01 00"
    };

    private int mConnectionState = STATE_SCAN;
    private boolean mReceiverRegistered = false;
    private boolean mIsRunning = false;
    private boolean mWaitingForCheck = false;
    private final AtomicBoolean mStopRequested = new AtomicBoolean(false);

    private int mActiveSlotNum = 0;
    private String mActiveLanguage = "English";
    private List<Integer> mSelectedTests = Collections.emptyList();
    private int mNextTestIndex = 0;
    @Nullable
    private TestCase mActiveTestCase = null;

    private final BroadcastReceiver mUsbReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();

            if (ACTION_USB_PERMISSION.equals(action)) {
                UsbDevice device = intent.getParcelableExtra(
                        UsbManager.EXTRA_DEVICE, UsbDevice.class);
                boolean granted = intent.getBooleanExtra(
                        UsbManager.EXTRA_PERMISSION_GRANTED, false);

                if (granted && device != null) {
                    openReaderAsync(device);
                } else {
                    String name = (device != null)
                            ? ReaderItem.resolveDisplayName(
                                    device.getDeviceName(), device.getProductName())
                            : "selected USB reader";
                    appendApduLog("USB permission denied for " + name + ".");
                    setConnectionState(STATE_CONNECT);
                }
            } else if (UsbManager.ACTION_USB_DEVICE_DETACHED.equals(action)) {
                UsbDevice detachedDevice = intent.getParcelableExtra(
                        UsbManager.EXTRA_DEVICE, UsbDevice.class);
                handleUsbDetached(detachedDevice);
            }
        }
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        UsbReader usbReader = UsbReader.getInstance(this);
        mUsbManager = usbReader.getManager();
        mReader = usbReader.getReader();
        mUsbExecutor = Executors.newSingleThreadExecutor();

        bindViews();
        registerUsbReceiver();

        if (savedInstanceState != null) {
            restoreUiState(savedInstanceState);
        } else if (mReader.isOpened()) {
            syncFromOpenedReader();
        } else {
            setConnectionState(STATE_SCAN);
        }
    }

    private void bindViews() {
        mReaderSpinner = findViewById(R.id.spinner_reader);
        mReaderAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item);
        mReaderAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        mReaderSpinner.setAdapter(mReaderAdapter);

        mSlotSpinner = findViewById(R.id.spinner_slot);
        mSlotAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item);
        mSlotAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        mSlotSpinner.setAdapter(mSlotAdapter);

        mLanguageSpinner = findViewById(R.id.spinner_language);
        ArrayAdapter<CharSequence> languageAdapter = ArrayAdapter.createFromResource(
                this, R.array.language_options, android.R.layout.simple_spinner_item);
        languageAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        mLanguageSpinner.setAdapter(languageAdapter);
        mLanguageSpinner.setSelection(0);

        mScanConnectButton = findViewById(R.id.button_scan_connect);
        mStartButton = findViewById(R.id.button_start);
        mCheckButton = findViewById(R.id.button_check);
        mCheckButton.setEnabled(false);
        mTestNoEditText = findViewById(R.id.edit_text_test_no);

        mApduVerticalScrollView = findViewById(R.id.scroll_apdu_vertical);
        mApduTextView = findViewById(R.id.text_view_apdu);
        mUidEditText = findViewById(R.id.text_view_uid);
        mUidEditText.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == KeyEvent.KEYCODE_TAB
                    && (event.hasNoModifiers() || event.hasModifiers(KeyEvent.META_SHIFT_ON))) {
                if (event.getAction() == KeyEvent.ACTION_DOWN) {
                    Editable editable = mUidEditText.getText();
                    if (editable != null) {
                        int start = Math.max(mUidEditText.getSelectionStart(), 0);
                        int end = Math.max(mUidEditText.getSelectionEnd(), 0);
                        editable.replace(Math.min(start, end), Math.max(start, end), "\t");
                    }
                }
                return true;
            }
            return false;
        });

        mScanConnectButton.setOnClickListener(v -> onScanConnectClicked());
        mStartButton.setOnClickListener(v -> onStartStopClicked());
        mCheckButton.setOnClickListener(v -> onCheckClicked());
    }

    private void registerUsbReceiver() {
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            flags |= PendingIntent.FLAG_ALLOW_UNSAFE_IMPLICIT_INTENT;
        }
        mPermissionIntent = PendingIntentCompat.getBroadcast(
                this, 0, new Intent(ACTION_USB_PERMISSION), flags, true);

        IntentFilter filter = new IntentFilter();
        filter.addAction(ACTION_USB_PERMISSION);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        ContextCompat.registerReceiver(
                this, mUsbReceiver, filter, ContextCompat.RECEIVER_EXPORTED);
        mReceiverRegistered = true;
    }

    private void onScanConnectClicked() {
        switch (mConnectionState) {
            case STATE_SCAN:
                scanReaders();
                break;
            case STATE_CONNECT:
                connectSelectedReader();
                break;
            case STATE_DISCONNECT:
                disconnectReaderAsync();
                break;
            default:
                setConnectionState(STATE_SCAN);
                break;
        }
    }

    private void onStartStopClicked() {
        if (mIsRunning) {
            mStopRequested.set(true);
            mCheckButton.setEnabled(false);
            if (mWaitingForCheck) {
                appendApduRawLine("\nStopped by user.");
                finishTestRun();
            } else {
                mStartButton.setEnabled(false);
            }
            return;
        }

        // Step 1: Clear both APDU and UID text areas on Start.
        mApduTextView.setText("");
        mUidEditText.setText("");

        if (!mReader.isOpened()) {
            appendApduRawLine("Error: Reader is not connected.");
            return;
        }

        Object selectedSlotObj = mSlotSpinner.getSelectedItem();
        if (selectedSlotObj == null) {
            appendApduRawLine("Error: No slot selected.");
            return;
        }

        final int slotNum;
        try {
            slotNum = Integer.parseInt(selectedSlotObj.toString());
        } catch (NumberFormatException e) {
            appendApduRawLine("Error: Invalid slot number.");
            return;
        }

        Object selectedLangObj = mLanguageSpinner.getSelectedItem();
        final String selectedLanguage = (selectedLangObj != null)
                ? selectedLangObj.toString()
                : "English";
        int maxTestNo = TestNumberParser.getMaxTestNo(selectedLanguage);

        final List<Integer> selectedTests;
        try {
            selectedTests = TestNumberParser.parse(
                    mTestNoEditText.getText().toString(), maxTestNo);
        } catch (IllegalArgumentException e) {
            appendApduRawLine("Error: " + e.getMessage());
            return;
        }

        mIsRunning = true;
        mWaitingForCheck = false;
        mStopRequested.set(false);
        mActiveSlotNum = slotNum;
        mActiveLanguage = selectedLanguage;
        mSelectedTests = selectedTests;
        mNextTestIndex = 0;
        mActiveTestCase = null;

        mScanConnectButton.setEnabled(false);
        mSlotSpinner.setEnabled(false);
        mLanguageSpinner.setEnabled(false);
        mTestNoEditText.setEnabled(false);
        mCheckButton.setEnabled(false);
        mStartButton.setText(R.string.btn_stop);
        mStartButton.setEnabled(true);
        focusUidInput();

        executeInitEscapeCommandsAsync(slotNum, selectedLanguage);
    }

    @NonNull
    private static String resolveLanguageByteHex(@NonNull String language) {
        if ("French".equalsIgnoreCase(language) || "France".equalsIgnoreCase(language)) {
            return "01";
        }
        if ("Lithuanian".equalsIgnoreCase(language)) {
            return "03";
        }
        return "00";
    }

    private void executeInitEscapeCommandsAsync(int slotNum, @NonNull String language) {
        final List<String> commands = new ArrayList<>(INIT_ESCAPE_COMMANDS.length + 1);
        Collections.addAll(commands, INIT_ESCAPE_COMMANDS);
        commands.add("E0 00 00 92 01 " + resolveLanguageByteHex(language));

        mUsbExecutor.execute(() -> {
            boolean ok = sendEscapeCommandsBlocking(slotNum, commands);
            runOnUiThread(() -> {
                if (!ok || mStopRequested.get() || !mReader.isOpened()) {
                    finishTestRun();
                } else {
                    startNextTestCase();
                }
            });
        });
    }

    /**
     * Sends a sequence of CCID escape commands on the current background thread, logging
     * outgoing commands, responses, and any exceptions to {@link #mApduTextView}.
     *
     * @return {@code true} if all commands completed without exception or cancellation.
     */
    private boolean sendEscapeCommandsBlocking(int slotNum, @NonNull List<String> commands) {
        byte[] responseBuffer = new byte[CONTROL_RESPONSE_BUFFER_SIZE];

        for (String commandHex : commands) {
            if (mStopRequested.get() || !mReader.isOpened()) {
                return false;
            }

            byte[] commandBytes = Hex.toByteArray(commandHex);
            final String sentLine = "< " + commandHex;
            runOnUiThread(() -> {
                if (!isDestroyed() && !isFinishing()) {
                    appendApduRawLine(sentLine);
                }
            });

            try {
                int responseLength = mReader.control(
                        slotNum,
                        Reader.IOCTL_CCID_ESCAPE,
                        commandBytes,
                        commandBytes.length,
                        responseBuffer,
                        responseBuffer.length);
                final String responseLine =
                        "> " + Hex.toHexString(responseBuffer, responseLength);
                runOnUiThread(() -> {
                    if (!isDestroyed() && !isFinishing()) {
                        appendApduRawLine(responseLine);
                    }
                });
            } catch (Exception e) {
                final String errorLine = formatException(e);
                runOnUiThread(() -> {
                    if (!isDestroyed() && !isFinishing()) {
                        appendApduRawLine(errorLine);
                    }
                });
                return false;
            }
        }

        return !mStopRequested.get() && mReader.isOpened();
    }

    private void startNextTestCase() {
        if (isDestroyed() || isFinishing() || mStopRequested.get() || !mReader.isOpened()) {
            finishTestRun();
            return;
        }

        TestCase nextTest = findNextImplementedTestCase();
        if (nextTest == null) {
            finishTestRun();
            return;
        }

        mActiveTestCase = nextTest;
        mWaitingForCheck = false;
        mCheckButton.setEnabled(false);

        // Step 1: Clear both text_view_apdu and text_view_uid.
        mApduTextView.setText("");
        mUidEditText.setText("");

        // Step 2: Display test header.
        appendApduRawLine(nextTest.formatHeader());

        final int slotNum = mActiveSlotNum;
        final List<String> testCommands = nextTest.getEscapeCommands();

        // Steps 3-4: Send test escape commands and display commands/responses.
        mUsbExecutor.execute(() -> {
            boolean ok = sendEscapeCommandsBlocking(slotNum, testCommands);
            runOnUiThread(() -> {
                if (isDestroyed() || isFinishing()) {
                    return;
                }
                if (!ok || mStopRequested.get() || !mReader.isOpened()) {
                    finishTestRun();
                    return;
                }

                // Steps 5-6: Display card presentation order, enable Check, focus UID input.
                appendApduRawLine("\n" + nextTest.getInstructions());
                mWaitingForCheck = true;
                mCheckButton.setEnabled(true);
                focusUidInput();
            });
        });
    }

    @Nullable
    private TestCase findNextImplementedTestCase() {
        while (mNextTestIndex < mSelectedTests.size()) {
            int testNo = mSelectedTests.get(mNextTestIndex++);
            TestCase tc = TestCaseRepository.getTestCase(testNo, mActiveLanguage);
            if (tc != null) {
                return tc;
            }
        }
        return null;
    }

    private boolean hasMoreImplementedTests() {
        for (int i = mNextTestIndex; i < mSelectedTests.size(); i++) {
            if (TestCaseRepository.getTestCase(mSelectedTests.get(i), mActiveLanguage) != null) {
                return true;
            }
        }
        return false;
    }

    private void onCheckClicked() {
        if (!mIsRunning || !mWaitingForCheck || mActiveTestCase == null) {
            return;
        }

        TestCase currentTest = mActiveTestCase;
        mWaitingForCheck = false;
        mCheckButton.setEnabled(false);

        String actualUid = mUidEditText.getText().toString();
        String expectedUid = currentTest.getExpectedUid();

        if (expectedUid.equals(actualUid)) {
            appendApduRawLine("\n" + currentTest.getTitle() + ": PASS");
            mActiveTestCase = null;
            if (hasMoreImplementedTests()) {
                startNextTestCase();
            } else {
                finishTestRun();
            }
        } else {
            appendApduRawLine("\n" + currentTest.getTitle() + ": FAIL");
            appendApduRawLine("Expected: \"" + escapeForDisplay(expectedUid) + "\"");
            appendApduRawLine("Actual  : \"" + escapeForDisplay(actualUid) + "\"");
            mActiveTestCase = null;
            finishTestRun();
        }
    }

    @NonNull
    private static String escapeForDisplay(@NonNull String value) {
        return value.replace("\r", "\\r").replace("\n", "\\n").replace("\t", "\\t");
    }

    private void finishTestRun() {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        mIsRunning = false;
        mWaitingForCheck = false;
        mActiveTestCase = null;
        mStopRequested.set(false);
        mCheckButton.setEnabled(false);
        mStartButton.setText(R.string.btn_start);
        mLanguageSpinner.setEnabled(true);
        mTestNoEditText.setEnabled(true);

        if (mConnectionState == STATE_DISCONNECT && mReader.isOpened()) {
            mScanConnectButton.setEnabled(true);
            mStartButton.setEnabled(true);
            mSlotSpinner.setEnabled(mSlotAdapter.getCount() > 0);
        }
    }

    private void scanReaders() {
        mReaderAdapter.clear();
        mSlotAdapter.clear();

        if (mUsbManager != null) {
            for (UsbDevice device : mUsbManager.getDeviceList().values()) {
                if (mReader.isSupported(device)) {
                    mReaderAdapter.add(new ReaderItem(
                            device.getDeviceName(), device.getProductName()));
                }
            }
        }

        if (mReaderAdapter.getCount() > 0) {
            mReaderSpinner.setSelection(0);
            setConnectionState(STATE_CONNECT);
        } else {
            setConnectionState(STATE_SCAN);
        }
    }

    private void connectSelectedReader() {
        Object selected = mReaderSpinner.getSelectedItem();
        if (!(selected instanceof ReaderItem)) {
            setConnectionState(STATE_SCAN);
            return;
        }

        ReaderItem item = (ReaderItem) selected;
        UsbDevice device = findUsbDevice(item.getDeviceName());
        if (device == null) {
            appendApduLog("Selected reader is no longer connected: " + item.getDisplayName());
            scanReaders();
            return;
        }

        mScanConnectButton.setEnabled(false);

        if (mUsbManager.hasPermission(device)) {
            openReaderAsync(device);
        } else {
            mUsbManager.requestPermission(device, mPermissionIntent);
        }
    }

    @Nullable
    private UsbDevice findUsbDevice(@NonNull String deviceName) {
        if (mUsbManager == null) {
            return null;
        }
        UsbDevice direct = mUsbManager.getDeviceList().get(deviceName);
        if (direct != null) {
            return direct;
        }
        for (UsbDevice device : mUsbManager.getDeviceList().values()) {
            if (deviceName.equals(device.getDeviceName())) {
                return device;
            }
        }
        return null;
    }

    private void openReaderAsync(@NonNull UsbDevice device) {
        mUsbExecutor.execute(() -> {
            int numSlots = 0;
            Exception failure = null;

            try {
                // Only escape commands (Reader.control) are used; open() alone is sufficient.
                mReader.open(device);
                numSlots = mReader.getNumSlots();
            } catch (Exception e) {
                failure = e;
                if (mReader.isOpened()) {
                    try {
                        mReader.close();
                    } catch (Exception ignored) {
                        // Best-effort cleanup after partial open failure.
                    }
                }
            }

            final int resolvedNumSlots = numSlots;
            final Exception resolvedFailure = failure;

            runOnUiThread(() -> {
                if (isDestroyed() || isFinishing()) {
                    return;
                }

                if (resolvedFailure != null) {
                    appendApduLog(formatException(resolvedFailure));
                    setConnectionState(STATE_CONNECT);
                } else {
                    mSlotAdapter.clear();
                    for (int i = 0; i < resolvedNumSlots; i++) {
                        mSlotAdapter.add(Integer.toString(i));
                    }
                    if (resolvedNumSlots > 0) {
                        mSlotSpinner.setSelection(0);
                    }
                    setConnectionState(STATE_DISCONNECT);
                }
            });
        });
    }

    private void disconnectReaderAsync() {
        mScanConnectButton.setEnabled(false);
        mStartButton.setEnabled(false);
        mSlotSpinner.setEnabled(false);
        mReaderAdapter.clear();
        mSlotAdapter.clear();

        mUsbExecutor.execute(() -> {
            try {
                if (mReader.isOpened()) {
                    mReader.close();
                }
            } catch (Exception e) {
                final String msg = formatException(e);
                runOnUiThread(() -> {
                    if (!isDestroyed() && !isFinishing()) {
                        appendApduLog(msg);
                    }
                });
            }

            runOnUiThread(() -> {
                if (isDestroyed() || isFinishing()) {
                    return;
                }
                setConnectionState(STATE_SCAN);
            });
        });
    }

    private void handleUsbDetached(@Nullable UsbDevice detachedDevice) {
        if (detachedDevice == null) {
            return;
        }

        UsbDevice openedDevice = mReader.getDevice();
        if (mReader.isOpened() && detachedDevice.equals(openedDevice)) {
            mStopRequested.set(true);
            mIsRunning = false;
            mWaitingForCheck = false;
            mActiveTestCase = null;
            mCheckButton.setEnabled(false);
            mStartButton.setText(R.string.btn_start);
            mLanguageSpinner.setEnabled(true);
            mTestNoEditText.setEnabled(true);
            appendApduLog("USB reader detached: " + ReaderItem.resolveDisplayName(
                    detachedDevice.getDeviceName(), detachedDevice.getProductName()));
            disconnectReaderAsync();
            return;
        }

        if (mConnectionState == STATE_CONNECT) {
            String detachedName = detachedDevice.getDeviceName();
            for (int i = mReaderAdapter.getCount() - 1; i >= 0; i--) {
                ReaderItem item = mReaderAdapter.getItem(i);
                if (item != null && detachedName.equals(item.getDeviceName())) {
                    mReaderAdapter.remove(item);
                }
            }
            if (mReaderAdapter.getCount() == 0) {
                setConnectionState(STATE_SCAN);
            }
        }
    }

    private void setConnectionState(int newState) {
        mConnectionState = newState;

        switch (newState) {
            case STATE_SCAN:
                mScanConnectButton.setText(R.string.btn_scan);
                mScanConnectButton.setEnabled(true);
                mStartButton.setEnabled(false);
                mReaderSpinner.setEnabled(true);
                mSlotSpinner.setEnabled(false);
                break;

            case STATE_CONNECT:
                mScanConnectButton.setText(R.string.btn_connect);
                mScanConnectButton.setEnabled(true);
                mStartButton.setEnabled(false);
                mReaderSpinner.setEnabled(true);
                mSlotSpinner.setEnabled(false);
                break;

            case STATE_DISCONNECT:
                mScanConnectButton.setText(R.string.btn_disconnect);
                mScanConnectButton.setEnabled(true);
                mStartButton.setEnabled(true);
                mReaderSpinner.setEnabled(false);
                mSlotSpinner.setEnabled(mSlotAdapter.getCount() > 0);
                break;

            default:
                break;
        }
    }

    private void syncFromOpenedReader() {
        mReaderAdapter.clear();
        UsbDevice opened = mReader.getDevice();
        if (opened != null) {
            mReaderAdapter.add(new ReaderItem(
                    opened.getDeviceName(), opened.getProductName()));
            mReaderSpinner.setSelection(0);
        }

        mSlotAdapter.clear();
        int numSlots = mReader.getNumSlots();
        for (int i = 0; i < numSlots; i++) {
            mSlotAdapter.add(Integer.toString(i));
        }
        if (numSlots > 0) {
            mSlotSpinner.setSelection(0);
        }

        setConnectionState(STATE_DISCONNECT);
    }

    @NonNull
    private String formatException(@NonNull Exception e) {
        String type = e.getClass().getSimpleName();
        String message = e.getMessage();
        if (e instanceof CommunicationErrorException) {
            CommunicationErrorException cee = (CommunicationErrorException) e;
            if (cee.isCcidError()) {
                String errorCodeHex = String.format(
                        Locale.US, "0x%02X", cee.getCcidErrorCode() & 0xFF);
                return (message != null && !message.isEmpty())
                        ? "ReaderException (" + type + ", Error Code=" + errorCodeHex + "): " + message
                        : "ReaderException (" + type + ", Error Code=" + errorCodeHex + ")";
            }
        }
        if (e instanceof ReaderException) {
            return (message != null && !message.isEmpty())
                    ? "ReaderException (" + type + "): " + message
                    : "ReaderException (" + type + ")";
        }
        return (message != null && !message.isEmpty())
                ? type + ": " + message
                : type;
    }

    private void focusUidInput() {
        mUidEditText.post(() -> {
            if (isDestroyed() || isFinishing()) {
                return;
            }
            mUidEditText.requestFocus();
            mUidEditText.setSelection(mUidEditText.getText().length());
        });
    }

    private void appendApduRawLine(@NonNull String line) {
        mApduTextView.append(line + "\n");
        mApduVerticalScrollView.post(() -> {
            View child = mApduVerticalScrollView.getChildAt(0);
            if (child != null) {
                int scrollY = Math.max(0,
                        child.getBottom()
                                - mApduVerticalScrollView.getHeight()
                                + mApduVerticalScrollView.getPaddingBottom());
                mApduVerticalScrollView.scrollTo(0, scrollY);
            }
        });
    }

    private void appendApduLog(@NonNull String message) {
        String timestamp = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        appendApduRawLine("[" + timestamp + "] " + message);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putInt(KEY_CONNECTION_STATE, mConnectionState);

        ArrayList<String> deviceNames = new ArrayList<>();
        ArrayList<String> displayNames = new ArrayList<>();
        for (int i = 0; i < mReaderAdapter.getCount(); i++) {
            ReaderItem item = mReaderAdapter.getItem(i);
            if (item != null) {
                deviceNames.add(item.getDeviceName());
                displayNames.add(item.getDisplayName());
            }
        }
        outState.putStringArrayList(KEY_READER_DEVICE_NAMES, deviceNames);
        outState.putStringArrayList(KEY_READER_DISPLAY_NAMES, displayNames);
        outState.putInt(KEY_READER_SELECTED_POS, mReaderSpinner.getSelectedItemPosition());

        ArrayList<String> slots = new ArrayList<>();
        for (int i = 0; i < mSlotAdapter.getCount(); i++) {
            String slot = mSlotAdapter.getItem(i);
            if (slot != null) {
                slots.add(slot);
            }
        }
        outState.putStringArrayList(KEY_SLOT_ITEMS, slots);
        outState.putInt(KEY_SLOT_SELECTED_POS, mSlotSpinner.getSelectedItemPosition());

        outState.putString(KEY_TEST_NO_TEXT, mTestNoEditText.getText().toString());
        outState.putInt(KEY_LANGUAGE_SELECTED_POS, mLanguageSpinner.getSelectedItemPosition());
        outState.putString(KEY_APDU_LOG, mApduTextView.getText().toString());
        outState.putString(KEY_UID_LOG, mUidEditText.getText().toString());
    }

    private void restoreUiState(@NonNull Bundle savedInstanceState) {
        ArrayList<String> deviceNames =
                savedInstanceState.getStringArrayList(KEY_READER_DEVICE_NAMES);
        ArrayList<String> displayNames =
                savedInstanceState.getStringArrayList(KEY_READER_DISPLAY_NAMES);
        mReaderAdapter.clear();
        if (deviceNames != null && displayNames != null) {
            int count = Math.min(deviceNames.size(), displayNames.size());
            for (int i = 0; i < count; i++) {
                mReaderAdapter.add(new ReaderItem(deviceNames.get(i), displayNames.get(i)));
            }
        }
        int readerPos = savedInstanceState.getInt(KEY_READER_SELECTED_POS, 0);
        if (readerPos >= 0 && readerPos < mReaderAdapter.getCount()) {
            mReaderSpinner.setSelection(readerPos);
        }

        ArrayList<String> slots = savedInstanceState.getStringArrayList(KEY_SLOT_ITEMS);
        mSlotAdapter.clear();
        if (slots != null) {
            mSlotAdapter.addAll(slots);
        }
        int slotPos = savedInstanceState.getInt(KEY_SLOT_SELECTED_POS, 0);
        if (slotPos >= 0 && slotPos < mSlotAdapter.getCount()) {
            mSlotSpinner.setSelection(slotPos);
        }

        String testNo = savedInstanceState.getString(KEY_TEST_NO_TEXT);
        if (testNo != null) {
            mTestNoEditText.setText(testNo);
        }
        int langPos = savedInstanceState.getInt(KEY_LANGUAGE_SELECTED_POS, 0);
        if (langPos >= 0 && langPos < mLanguageSpinner.getCount()) {
            mLanguageSpinner.setSelection(langPos);
        }
        String apduLog = savedInstanceState.getString(KEY_APDU_LOG);
        if (apduLog != null) {
            mApduTextView.setText(apduLog);
        }
        String uidLog = savedInstanceState.getString(KEY_UID_LOG);
        if (uidLog != null) {
            mUidEditText.setText(uidLog);
        }

        int savedState = savedInstanceState.getInt(KEY_CONNECTION_STATE, STATE_SCAN);
        if (savedState == STATE_DISCONNECT && !mReader.isOpened()) {
            mSlotAdapter.clear();
            setConnectionState(STATE_SCAN);
        } else {
            setConnectionState(savedState);
        }
    }

    @Override
    protected void onDestroy() {
        mStopRequested.set(true);

        if (mReceiverRegistered) {
            unregisterReceiver(mUsbReceiver);
            mReceiverRegistered = false;
        }

        if (isFinishing() && mReader.isOpened()) {
            final Reader readerToClose = mReader;
            mUsbExecutor.execute(() -> {
                try {
                    if (readerToClose.isOpened()) {
                        readerToClose.close();
                    }
                } catch (Exception ignored) {
                    // Best-effort USB release on app exit.
                }
            });
        }

        mUsbExecutor.shutdown();
        super.onDestroy();
    }
}
