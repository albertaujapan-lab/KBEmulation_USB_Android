package com.acs.kbemulation_usb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * Conversion helpers between hexadecimal strings and byte arrays.
 */
final class Hex {

    private static final char[] HEX_DIGITS = "0123456789ABCDEF".toCharArray();

    private Hex() {
    }

    @NonNull
    static String toHexString(@Nullable byte[] buffer) {
        if (buffer == null) {
            return "";
        }
        return toHexString(buffer, buffer.length);
    }

    @NonNull
    static String toHexString(@Nullable byte[] buffer, int length) {
        if (buffer == null || length <= 0) {
            return "";
        }

        int count = Math.min(length, buffer.length);
        StringBuilder builder = new StringBuilder(3 * count);
        for (int i = 0; i < count; i++) {
            int value = buffer[i] & 0xFF;
            if (i != 0) {
                builder.append(' ');
            }
            builder.append(HEX_DIGITS[value >>> 4]);
            builder.append(HEX_DIGITS[value & 0x0F]);
        }
        return builder.toString();
    }

    @NonNull
    static byte[] toByteArray(@Nullable String hexString) {
        if (hexString == null) {
            return new byte[0];
        }

        int hexCount = 0;
        for (int i = 0; i < hexString.length(); i++) {
            if (hexValue(hexString.charAt(i)) >= 0) {
                hexCount++;
            }
        }

        byte[] result = new byte[(hexCount + 1) / 2];
        int index = 0;
        boolean highNibble = true;

        for (int i = 0; i < hexString.length(); i++) {
            int value = hexValue(hexString.charAt(i));
            if (value >= 0) {
                if (highNibble) {
                    result[index] = (byte) (value << 4);
                } else {
                    result[index] |= (byte) value;
                    index++;
                }
                highNibble = !highNibble;
            }
        }

        return result;
    }

    private static int hexValue(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - 'A' + 10;
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'a' + 10;
        }
        return -1;
    }
}
