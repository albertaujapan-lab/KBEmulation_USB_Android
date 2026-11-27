package com.acs.kbemulation_usb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Registry of implemented keyboard-emulation test cases.
 */
final class TestCaseRepository {

    private static final String CARD_ORDER_INSTRUCTIONS =
            "Please present cards in the below orders.\n\n"
                    + "1. Mifare 7B UID\n"
                    + "2. ACOS-RT V1.09 (Type B)\n"
                    + "3. Suica\n"
                    + "4. Topaz\n"
                    + "5. Innovatron\n"
                    + "6. SRIX512\n"
                    + "7. PicoPass 2K\n"
                    + "8. NXP ICode SLIX\n"
                    + "9. CTS";

    private static final Map<Integer, TestCase> TEST_CASES = new HashMap<>();

    static {
        TEST_CASES.put(1, new TestCase(
                1,
                "Test_Case01",
                "HID_CCID",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2C 2C FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1E 65 EA A9 48 80 01 00 00 00 01 01 04 10 C3 0B 0E 05 2A 0A 3C 00 "
                        + "00 22 17 C5 38 87 0B 2E 34 0D 02 D0 AE 31 95 04 08 00 12 E0 "
                        + "C9 D7 A9 84 50 01 04 E0 F7 EB 82 0D "
        ));

        TEST_CASES.put(2, new TestCase(
                2,
                "Test_Case02",
                "Cap_Off",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1e 65 ea a9 48 80\n"
                        + "01 00 00 00\n"
                        + "01 01 04 10 c3 0b 0e 05\n"
                        + "2a 0a 3c 00\n"
                        + "00 22 17 c5\n"
                        + "38 87 0b 2e 34 0d 02 d0\n"
                        + "ae 31 95 04 08 00 12 e0\n"
                        + "c9 d7 a9 84 50 01 04 e0\n"
                        + "f7 eb 82 0d\n"
        ));
    }

    private TestCaseRepository() {
    }

    @Nullable
    static TestCase getTestCase(int testNo, @SuppressWarnings("unused") @NonNull String language) {
        return TEST_CASES.get(testNo);
    }
}
