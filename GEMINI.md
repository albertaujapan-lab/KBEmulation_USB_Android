# Project Context: KBEmulation_USB & ACS Smart Card Library (`acssmc-1.1.8.aar`)

> Distilled from prior conversation **Android PCSC Reader Library Integration** (`a1944fbb-260b-4bd5-8810-720b45a63f4f`) conducted in `C:\Codes\acssmc-1.1.8-android12-20251125`.

## 1. Reference SDK & Demo Location

- **SDK Root:** `C:\Codes\acssmc-1.1.8-android12-20251125`
- **Class Library (AAR):** `C:\Codes\acssmc-1.1.8-android12-20251125\ReaderTest\app\libs\acssmc-1.1.8.aar`
  - Package: `com.acs.smartcard` (`minSdk 12`, bundles `classes.jar` and consumer ProGuard rules keeping `com.acs.smartcard.*`).
  - Supports ~100 ACS USB readers (VID `0x072F`; full list in `ReadMe.txt`).
- **Reference Demo App (`ReaderTest` v1.3.1):** `C:\Codes\acssmc-1.1.8-android12-20251125\ReaderTest`
  - Reference toolchain: AGP `8.13.1`, Java 11, `compileSdk`/`targetSdk 36`, AndroidX (`appcompat 1.7.1`, `material 1.13.0`, `activity 1.12.0`, `constraintlayout 2.2.1`).
  - Key reference classes: `MainActivity.java`, `UsbReader.java` (singleton), `Hex.java`.
- **API Javadocs:** `C:\Codes\acssmc-1.1.8-android12-20251125\doc\com\acs\smartcard\`

## 2. Agreed Design Decisions for `KBEmulation_USB`

- **Project Setup:** Android project named `KBEmulation_USB` in `C:\Codes\KBEmulation_USB_Android`, written in **Java**, `minSdk = 33` (Android 13+), `targetSdk = 36` (matching `ReaderTest`), copying `acssmc-1.1.8.aar` into `app/libs/`.
- **Escape Commands Only (No Card APDUs):**
  - This app sends **only reader escape commands** (`Reader.control()`), not smartcard APDUs (`Reader.transmit()`).
  - Therefore, **`Reader.open(device)` alone is sufficient** when connecting.
  - **Skip** `Reader.power()` and `Reader.setProtocol(PROTOCOL_T0 | PROTOCOL_T1)` on connect — those require a card to be present and powered, and otherwise throw a `ReaderException`.
  - `Reader.control(slotNum, Reader.IOCTL_CCID_ESCAPE, ...)` works immediately after `open(device)` without a card present.
- **USB Device Discovery & Multi-Slot Behavior on Android:**
  - Unlike desktop PC/SC (`SCardListReaders`), Android `UsbManager.getDeviceList()` returns **one `UsbDevice` per physical USB reader**, not one per slot.
  - Scan filters connected USB devices with `reader.isSupported(device)` and displays `device.getProductName()` in the `PICC Reader` combo box (fall back to `device.getDeviceName()` if `getProductName()` is `null`, and map selection back to the `UsbDevice` / `device.getDeviceName()` internally so identical readers remain unambiguous).
  - Reader slots cannot be enumerated until after `reader.open(device)` succeeds; call `reader.getNumSlots()` after opening to populate the `Slot#` combo box (`0 .. numSlots - 1`).
- **Scope (`Prompt1.txt`):**
  - Phase 1 covers the Portrait & Landscape layouts, USB Scan → Connect → Disconnect flow, `Slot#` population, and logging `ReaderException` details in TextView Control#1.
  - The `Start` button click event is intentionally deferred to a later phase.

## 3. `com.acs.smartcard.Reader` API Quick Reference

- **Manifest requirement:** `<uses-feature android:name="android.hardware.usb.host" />`
- **Constructor:** `new Reader(UsbManager manager)`
- **Discovery & Lifecycle:**
  - `boolean isSupported(UsbDevice device)`
  - `void open(UsbDevice device)` — claims the USB interface and starts monitoring slot states (throws `IllegalArgumentException` if unsupported or communication fails).
  - `void close()` — releases USB interfaces (**must** be called explicitly; Android does not auto-release on app exit).
  - `boolean isOpened()`, `UsbDevice getDevice()`, `String getReaderName()`, `int getNumSlots()`
- **Escape / Control Commands:**
  - `int control(int slotNum, int controlCode, byte[] inBuffer, int inBufferLength, byte[] outBuffer, int outBufferLength)` — returns response length.
  - Key control codes:
    - `Reader.IOCTL_CCID_ESCAPE` (`3500`) — standard CCID escape commands
    - `Reader.IOCTL_GET_FEATURE_REQUEST` (`3400`) — PC/SC 2.0 Part 10 feature discovery
    - `Reader.IOCTL_ACR128_READER_COMMAND` (`2079`) — legacy ACR128 reader commands
- **Card-Level APIs (if ever needed later):**
  - `setOnStateChangeListener(Reader.OnStateChangeListener)` (invoked on background thread), `getState(slotNum)`
  - `power(slotNum, CARD_POWER_DOWN | CARD_COLD_RESET | CARD_WARM_RESET)` → returns ATR
  - `setProtocol(slotNum, PROTOCOL_T0 | PROTOCOL_T1 | ...)` → transitions to `CARD_SPECIFIC`
  - `transmit(slotNum, sendBuf, sendLen, recvBuf, recvLen)` → ISO 7816 APDU (supports extended APDUs; `ReaderTest` allocates a `65538`-byte receive buffer)
- **Exceptions (all extend `ReaderException`):**
  `BufferOverflowException`, `CardTimeoutException`, `CommunicationErrorException`, `DevicePowerFailureException`, `DeviceProtocolErrorException`, `InsufficientBufferException`, `InternalErrorException`, `InvalidDeviceStateException`, `ProtocolMismatchException`, `RemovedCardException`, `UnpoweredCardException`, `UnresponsiveCardException`, `UnsupportedCardException`.

## 4. Critical Android Implementation Rules (from `ReaderTest`)

1. **Off-Main-Thread USB I/O:** `open()`, `close()`, `control()`, `power()`, `setProtocol()`, and `transmit()` are blocking USB calls. Always run them on background threads and update UI via `runOnUiThread(...)`.
2. **Android 14+ (API 34+) USB Permission Broadcast:**
   - Build `PendingIntent` with `PendingIntentCompat.getBroadcast(...)`, adding `PendingIntent.FLAG_ALLOW_UNSAFE_IMPLICIT_INTENT` on API 34+ when using an implicit `Intent(ACTION_USB_PERMISSION)` so `UsbManager` can populate `EXTRA_DEVICE` and `EXTRA_PERMISSION_GRANTED`.
   - Register the `BroadcastReceiver` with `ContextCompat.RECEIVER_EXPORTED` for both `ACTION_USB_PERMISSION` and `UsbManager.ACTION_USB_DEVICE_DETACHED`.
3. **Configuration Changes & Cleanup:**
   - Store `UsbManager` and `Reader` in a thread-safe singleton (following `ReaderTest`'s `UsbReader`) so an active USB connection survives screen rotation, and save/restore UI state.
   - Always unregister the `BroadcastReceiver` in `onDestroy()`, and call `reader.close()` off the main thread on **Disconnect**, on `ACTION_USB_DEVICE_DETACHED`, and when the activity is actually finishing (`if (isFinishing())`).
