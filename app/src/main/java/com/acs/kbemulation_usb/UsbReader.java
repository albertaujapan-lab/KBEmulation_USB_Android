package com.acs.kbemulation_usb;

import android.content.Context;
import android.hardware.usb.UsbManager;

import androidx.annotation.NonNull;

import com.acs.smartcard.Reader;

/**
 * Thread-safe singleton holding {@link UsbManager} and {@link Reader} so an open USB
 * reader connection survives Activity configuration changes (e.g., screen rotation).
 */
public final class UsbReader {

    private static volatile UsbReader sInstance;

    private final UsbManager mManager;
    private final Reader mReader;

    private UsbReader(@NonNull Context appContext) {
        mManager = (UsbManager) appContext.getSystemService(Context.USB_SERVICE);
        mReader = new Reader(mManager);
    }

    @NonNull
    public static UsbReader getInstance(@NonNull Context context) {
        if (sInstance == null) {
            synchronized (UsbReader.class) {
                if (sInstance == null) {
                    sInstance = new UsbReader(context.getApplicationContext());
                }
            }
        }
        return sInstance;
    }

    public UsbManager getManager() {
        return mManager;
    }

    @NonNull
    public Reader getReader() {
        return mReader;
    }
}
