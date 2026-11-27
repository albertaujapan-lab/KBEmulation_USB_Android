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

        TEST_CASES.put(3, new TestCase(
                3,
                "Test_Case03",
                "Reversed All (0x01) & iOS on-Screen Keyboard",
                Arrays.asList(
                        "E0 00 00 90 02 30 01",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 01"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "80 48 A9 EA 65 1E 04\n"
                        + "00 00 00 01\n"
                        + "05 0E 0B C3 10 04 01 01\n"
                        + "00 3C 0A 2A\n"
                        + "C5 17 22 00\n"
                        + "D0 02 0D 34 2E 0B 87 38\n"
                        + "E0 12 00 08 04 95 31 AE\n"
                        + "E0 04 01 50 84 A9 D7 C9\n"
                        + "0D 82 EB F7\n"
        ));

        TEST_CASES.put(4, new TestCase(
                4,
                "Test_Case04",
                "Output_Format1 (Decimal in Byte) & iOS onScreen Keyboard",
                Arrays.asList(
                        "E0 00 00 90 02 31 00",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 01"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "004 030 101 234 169 072 128\n"
                        + "001 000 000 000\n"
                        + "001 001 004 016 195 011 014 005\n"
                        + "042 010 060 000\n"
                        + "000 034 023 197\n"
                        + "056 135 011 046 052 013 002 208\n"
                        + "174 049 149 004 008 000 018 224\n"
                        + "201 215 169 132 080 001 004 224\n"
                        + "247 235 130 013\n"
        ));

        TEST_CASES.put(5, new TestCase(
                5,
                "Test_Case05",
                "Output_Format2 (Decimal Word)",
                Arrays.asList(
                        "E0 00 00 90 02 32 00",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 00"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "1 6 7 7 7 2 1 6\n"
                        + "7 2 3 4 3 5 3 9 0 5 2 9 0 8 0 3 7\n"
                        + "7 0 5 3 1 3 7 9 2\n"
                        + "2 2 3 4 3 0 9\n"
                        + "4 0 7 3 2 3 6 6 8 1 0 4 9 5 7 2 0 4 8\n"
                        + "1 2 5 5 1 9 7 7 4 8 1 0 0 4 9 1 3 3 7 6\n"
                        + "1 4 5 4 4 2 7 9 9 0 7 3 5 9 3 2 7 4 5 6\n"
                        + "4 1 5 9 4 0 6 6 0 5\n"
        ));

        TEST_CASES.put(6, new TestCase(
                6,
                "Test_Case06",
                "Output_Format3 (6H-6H)",
                Arrays.asList(
                        "E0 00 00 90 02 33 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "A9 48 80\n"
                        + "00 00 00\n"
                        + "0B 0E 05\n"
                        + "0A 3C 00\n"
                        + "22 17 C5\n"
                        + "0D 02 D0\n"
                        + "00 12 E0\n"
                        + "01 04 E0\n"
                        + "EB 82 0D\n"
        ));

        TEST_CASES.put(7, new TestCase(
                7,
                "Test_Case07",
                "Output_Format4 (8H-8H)",
                Arrays.asList(
                        "E0 00 00 90 02 34 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "EA A9 48 80\n"
                        + "01 00 00 00\n"
                        + "C3 0B 0E 05\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "34 0D 02 D0\n"
                        + "08 00 12 E0\n"
                        + "50 01 04 E0\n"
                        + "F7 EB 82 0D\n"
        ));

        TEST_CASES.put(8, new TestCase(
                8,
                "Test_Case08",
                "Output_Format5 (10H-10H)",
                Arrays.asList(
                        "E0 00 00 90 02 35 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "65 EA A9 48 80\n"
                        + "00 01 00 00 00\n"
                        + "10 C3 0B 0E 05\n"
                        + "00 2A 0A 3C 00\n"
                        + "00 00 22 17 C5\n"
                        + "2E 34 0D 02 D0\n"
                        + "04 08 00 12 E0\n"
                        + "84 50 01 04 E0\n"
                        + "00 F7 EB 82 0D\n"
        ));

        TEST_CASES.put(9, new TestCase(
                9,
                "Test_Case09",
                "Output_Format6 (14H-14H)",
                Arrays.asList(
                        "E0 00 00 90 02 36 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1E 65 EA A9 48 80\n"
                        + "00 00 00 01 00 00 00\n"
                        + "01 04 10 C3 0B 0E 05\n"
                        + "00 00 00 2A 0A 3C 00\n"
                        + "00 00 00 00 22 17 C5\n"
                        + "87 0B 2E 34 0D 02 D0\n"
                        + "31 95 04 08 00 12 E0\n"
                        + "D7 A9 84 50 01 04 E0\n"
                        + "00 00 00 F7 EB 82 0D\n"
        ));

        TEST_CASES.put(10, new TestCase(
                10,
                "Test_Case10",
                "Output_Format7 (20H-20H)",
                Arrays.asList(
                        "E0 00 00 90 02 37 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "00 00 00 04 1E 65 EA A9 48 80\n"
                        + "00 00 00 00 00 00 01 00 00 00\n"
                        + "00 00 01 01 04 10 C3 0B 0E 05\n"
                        + "00 00 00 00 00 00 2A 0A 3C 00\n"
                        + "00 00 00 00 00 00 00 22 17 C5\n"
                        + "00 00 38 87 0B 2E 34 0D 02 D0\n"
                        + "00 00 AE 31 95 04 08 00 12 E0\n"
                        + "00 00 C9 D7 A9 84 50 01 04 E0\n"
                        + "00 00 00 00 00 00 F7 EB 82 0D\n"
        ));

        TEST_CASES.put(11, new TestCase(
                11,
                "Test_Case11",
                "Output_Format8 (6H-8D)",
                Arrays.asList(
                        "E0 00 00 90 02 38 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "1 1 0 9 4 1 4 4\n"
                        + "0 0 0 0 0 0 0 0\n"
                        + "0 0 7 2 4 4 8 5\n"
                        + "0 0 6 7 0 7 2 0\n"
                        + "0 2 2 3 4 3 0 9\n"
                        + "0 0 8 5 2 6 8 8\n"
                        + "0 0 0 0 4 8 3 2\n"
                        + "0 0 0 6 6 7 8 4\n"
                        + "1 5 4 3 4 2 5 3\n"
        ));

        TEST_CASES.put(12, new TestCase(
                12,
                "Test_Case12",
                "Output_Format9 (6H-10D)",
                Arrays.asList(
                        "E0 00 00 90 02 39 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "0 0 1 1 0 9 4 1 4 4\n"
                        + "0 0 0 0 0 0 0 0 0 0\n"
                        + "0 0 0 0 7 2 4 4 8 5\n"
                        + "0 0 0 0 6 7 0 7 2 0\n"
                        + "0 0 0 2 2 3 4 3 0 9\n"
                        + "0 0 0 0 8 5 2 6 8 8\n"
                        + "0 0 0 0 0 0 4 8 3 2\n"
                        + "0 0 0 0 0 6 6 7 8 4\n"
                        + "0 0 1 5 4 3 4 2 5 3\n"
        ));

        TEST_CASES.put(13, new TestCase(
                13,
                "Test_Case13",
                "Output_Format10 (8H-10D)",
                Arrays.asList(
                        "E0 00 00 90 02 3A 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "3 9 3 6 9 6 2 6 8 8\n"
                        + "0 0 1 6 7 7 7 2 1 6\n"
                        + "3 2 7 2 2 8 1 6 0 5\n"
                        + "0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 2 2 3 4 3 0 9\n"
                        + "0 8 7 3 2 6 7 9 2 0\n"
                        + "0 1 3 4 2 2 2 5 6 0\n"
                        + "1 3 4 2 2 4 4 0 6 4\n"
                        + "4 1 5 9 4 0 6 6 0 5\n"
        ));

        TEST_CASES.put(14, new TestCase(
                14,
                "Test_Case14",
                "Output_Format11 (10H-14D)",
                Arrays.asList(
                        "E0 00 00 90 02 3B 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "0 0 4 3 7 7 2 8 6 5 9 5 8 4\n"
                        + "0 0 0 0 0 0 1 6 7 7 7 2 1 6\n"
                        + "0 0 0 7 1 9 9 1 7 5 8 3 4 1\n"
                        + "0 0 0 0 0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 0 0 0 0 2 2 3 4 3 0 9\n"
                        + "0 0 1 9 8 4 4 1 7 6 3 5 3 6\n"
                        + "0 0 0 1 7 3 1 4 0 9 1 7 4 4\n"
                        + "0 0 5 6 8 2 7 7 9 2 7 1 3 6\n"
                        + "0 0 0 0 4 1 5 9 4 0 6 6 0 5\n"
        ));

        TEST_CASES.put(15, new TestCase(
                15,
                "Test_Case15",
                "Output_Format12 (2H4H-8D)",
                Arrays.asList(
                        "E0 00 00 90 02 3C 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "1 6 9 1 8 5 6 0\n"
                        + "0 0 0 0 0 0 0 0\n"
                        + "0 1 1 0 3 5 8 9\n"
                        + "0 1 0 1 5 3 6 0\n"
                        + "0 3 4 0 6 0 8 5\n"
                        + "0 1 3 0 0 7 2 0\n"
                        + "0 0 0 0 4 8 3 2\n"
                        + "0 0 1 0 1 2 4 8\n"
                        + "2 3 5 3 3 2 9 3\n"
        ));

        TEST_CASES.put(16, new TestCase(
                16,
                "Test_Case16",
                "Output_Format13 (14H-17D)",
                Arrays.asList(
                        "E0 00 00 90 02 3D 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "0 1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "0 0 0 0 0 0 0 0 0 1 6 7 7 7 2 1 6\n"
                        + "0 0 2 8 5 9 4 5 0 1 4 9 8 0 1 0 1\n"
                        + "0 0 0 0 0 0 0 0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 0 0 0 0 0 0 0 2 2 3 4 3 0 9\n"
                        + "3 8 0 1 1 4 1 4 9 2 5 6 0 7 6 3 2\n"
                        + "1 3 9 5 6 1 1 8 4 0 5 4 5 2 5 1 2\n"
                        + "6 0 7 0 3 5 0 5 7 3 5 8 1 2 3 2 0\n"
                        + "0 0 0 0 0 0 0 4 1 5 9 4 0 6 6 0 5\n"
        ));

        TEST_CASES.put(17, new TestCase(
                17,
                "Test_Case17",
                "Output_Format14 (14H-17D Removing Leading 0s)",
                Arrays.asList(
                        "E0 00 00 90 02 7D 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "1 6 7 7 7 2 1 6\n"
                        + "2 8 5 9 4 5 0 1 4 9 8 0 1 0 1\n"
                        + "7 0 5 3 1 3 7 9 2\n"
                        + "2 2 3 4 3 0 9\n"
                        + "3 8 0 1 1 4 1 4 9 2 5 6 0 7 6 3 2\n"
                        + "1 3 9 5 6 1 1 8 4 0 5 4 5 2 5 1 2\n"
                        + "6 0 7 0 3 5 0 5 7 3 5 8 1 2 3 2 0\n"
                        + "4 1 5 9 4 0 6 6 0 5\n"
        ));

        TEST_CASES.put(18, new TestCase(
                18,
                "Test_Case18",
                "Character_Test1",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 FF 28 2D"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "-041E65EAA94880\n"
                        + "-01000000\n"
                        + "-01010410C30B0E05\n"
                        + "-2A0A3C00\n"
                        + "-002217C5\n"
                        + "-38870B2E340D02D0\n"
                        + "-AE319504080012E0\n"
                        + "-C9D7A984500104E0\n"
                        + "-F7EB820D\n"
        ));

        TEST_CASES.put(19, new TestCase(
                19,
                "Test_Case19",
                "Character_Test2",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 33 28 2D"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "-04;1E;65;EA;A9;48;80\n"
                        + "-01;00;00;00\n"
                        + "-01;01;04;10;C3;0B;0E;05\n"
                        + "-2A;0A;3C;00\n"
                        + "-00;22;17;C5\n"
                        + "-38;87;0B;2E;34;0D;02;D0\n"
                        + "-AE;31;95;04;08;00;12;E0\n"
                        + "-C9;D7;A9;84;50;01;04;E0\n"
                        + "-F7;EB;82;0D\n"
        ));

        TEST_CASES.put(20, new TestCase(
                20,
                "Test_Case20",
                "Character_Test3",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 27 2C 36"
                ),
                CARD_ORDER_INSTRUCTIONS,
                ",0401E0650EA0A9048080 "
                        + ",01000000000 "
                        + ",010010040100C300B00E005 "
                        + ",2A00A03C000 "
                        + ",000220170C5 "
                        + ",3808700B02E03400D0020D0 "
                        + ",AE0310950040080000120E0 "
                        + ",C90D70A90840500010040E0 "
                        + ",F70EB08200D "
        ));
    }

    private TestCaseRepository() {
    }

    @Nullable
    static TestCase getTestCase(int testNo, @SuppressWarnings("unused") @NonNull String language) {
        return TEST_CASES.get(testNo);
    }
}
