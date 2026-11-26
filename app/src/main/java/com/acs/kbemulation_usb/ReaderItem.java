package com.acs.kbemulation_usb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * Represents a discovered USB smart card reader in the PICC Reader Spinner.
 * Displays the USB product name (falling back to the USB device path if null/blank)
 * while preserving the unique USB device path for unambiguous lookup.
 */
final class ReaderItem {

    private final String mDeviceName;
    private final String mDisplayName;

    ReaderItem(@NonNull String deviceName, @Nullable String productName) {
        mDeviceName = deviceName;
        mDisplayName = resolveDisplayName(deviceName, productName);
    }

    @NonNull
    static String resolveDisplayName(@NonNull String deviceName, @Nullable String productName) {
        if (productName != null) {
            String trimmed = productName.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return deviceName;
    }

    @NonNull
    String getDeviceName() {
        return mDeviceName;
    }

    @NonNull
    String getDisplayName() {
        return mDisplayName;
    }

    @NonNull
    @Override
    public String toString() {
        return mDisplayName;
    }
}
