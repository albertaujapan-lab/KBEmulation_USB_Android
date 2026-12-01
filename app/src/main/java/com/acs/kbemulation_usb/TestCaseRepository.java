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

    private static final String MIFARE_7B_INSTRUCTIONS =
            "Please put Mifare 7B UID card on top of the reader.";

    private static final String DESFIRE_INSTRUCTIONS =
            "Please put Desfire Card on top of the reader.";

    private static final String SUICA_PATTERN_INSTRUCTIONS =
            "Please put Suica Card (Pattern use) on top of the reader.";

    private static final String SLIX2_INSTRUCTIONS =
            "Please put SLIX2 on top of the reader.";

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

        TEST_CASES.put(21, new TestCase(
                21,
                "Test_Case21",
                "Character_Test4",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2C 2B 28"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "\n04 1E 65 EA A9 48 80\t"
                        + "\n01 00 00 00\t"
                        + "\n01 01 04 10 C3 0B 0E 05\t"
                        + "\n2A 0A 3C 00\t"
                        + "\n00 22 17 C5\t"
                        + "\n38 87 0B 2E 34 0D 02 D0\t"
                        + "\nAE 31 95 04 08 00 12 E0\t"
                        + "\nC9 D7 A9 84 50 01 04 E0\t"
                        + "\nF7 EB 82 0D\t"
        ));

        TEST_CASES.put(22, new TestCase(
                22,
                "Test_Case22",
                "Character_Test5",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2C 2D FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1E 65 EA A9 48 80-"
                        + "01 00 00 00-"
                        + "01 01 04 10 C3 0B 0E 05-"
                        + "2A 0A 3C 00-"
                        + "00 22 17 C5-"
                        + "38 87 0B 2E 34 0D 02 D0-"
                        + "AE 31 95 04 08 00 12 E0-"
                        + "C9 D7 A9 84 50 01 04 E0-"
                        + "F7 EB 82 0D-"
        ));

        TEST_CASES.put(23, new TestCase(
                23,
                "Test_Case23",
                "Character_Test6",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2C 2A FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1E 65 EA A9 48 8"
                        + "01 00 00 0"
                        + "01 01 04 10 C3 0B 0E 0"
                        + "2A 0A 3C 0"
                        + "00 22 17 C"
                        + "38 87 0B 2E 34 0D 02 D"
                        + "AE 31 95 04 08 00 12 E"
                        + "C9 D7 A9 84 50 01 04 E"
                        + "F7 EB 82 0"
        ));

        TEST_CASES.put(24, new TestCase(
                24,
                "Test_Case24",
                "Character_Test7",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 36 33 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04,1E,65,EA,A9,48,80;"
                        + "01,00,00,00;"
                        + "01,01,04,10,C3,0B,0E,05;"
                        + "2A,0A,3C,00;"
                        + "00,22,17,C5;"
                        + "38,87,0B,2E,34,0D,02,D0;"
                        + "AE,31,95,04,08,00,12,E0;"
                        + "C9,D7,A9,84,50,01,04,E0;"
                        + "F7,EB,82,0D;"
        ));

        TEST_CASES.put(25, new TestCase(
                25,
                "Test_Case25",
                "Character_Test8",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2D 36 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04-1E-65-EA-A9-48-80,"
                        + "01-00-00-00,"
                        + "01-01-04-10-C3-0B-0E-05,"
                        + "2A-0A-3C-00,"
                        + "00-22-17-C5,"
                        + "38-87-0B-2E-34-0D-02-D0,"
                        + "AE-31-95-04-08-00-12-E0,"
                        + "C9-D7-A9-84-50-01-04-E0,"
                        + "F7-EB-82-0D,"
        ));

        TEST_CASES.put(26, new TestCase(
                26,
                "Test_Case26",
                "Character_Test9",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 2D 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04-1E-65-EA-A9-48-80\n"
                        + "01-00-00-00\n"
                        + "01-01-04-10-C3-0B-0E-05\n"
                        + "2A-0A-3C-00\n"
                        + "00-22-17-C5\n"
                        + "38-87-0B-2E-34-0D-02-D0\n"
                        + "AE-31-95-04-08-00-12-E0\n"
                        + "C9-D7-A9-84-50-01-04-E0\n"
                        + "F7-EB-82-0D\n"
        ));

        TEST_CASES.put(27, new TestCase(
                27,
                "Test_Case27",
                "Character_Test10",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 03 28 FF 33"
                ),
                CARD_ORDER_INSTRUCTIONS,
                ";04\n1E\n65\nEA\nA9\n48\n80"
                        + ";01\n00\n00\n00"
                        + ";01\n01\n04\n10\nC3\n0B\n0E\n05"
                        + ";2A\n0A\n3C\n00"
                        + ";00\n22\n17\nC5"
                        + ";38\n87\n0B\n2E\n34\n0D\n02\nD0"
                        + ";AE\n31\n95\n04\n08\n00\n12\nE0"
                        + ";C9\nD7\nA9\n84\n50\n01\n04\nE0"
                        + ";F7\nEB\n82\n0D"
        ));

        TEST_CASES.put(28, new TestCase(
                28,
                "Test_Case28",
                "4-Byte UID",
                Arrays.asList(
                        "E0 00 00 90 02 10 00",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "01 00 00 00\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "F7 EB 82 0D\n"
        ));

        TEST_CASES.put(29, new TestCase(
                29,
                "Test_Case29",
                "Reverse All (0x06)",
                Arrays.asList(
                        "E0 00 00 90 02 30 06",
                        "E0 00 00 91 03 2C 28 FF"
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

        TEST_CASES.put(30, new TestCase(
                30,
                "Test_Case30",
                "Reversed All except 15693 & Caps Sync",
                Arrays.asList(
                        "E0 00 00 90 02 20 02",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "80 48 a9 ea 65 1e 04\n"
                        + "00 00 00 01\n"
                        + "05 0e 0b c3 10 04 01 01\n"
                        + "00 3c 0a 2a\n"
                        + "c5 17 22 00\n"
                        + "d0 02 0d 34 2e 0b 87 38\n"
                        + "ae 31 95 04 08 00 12 e0\n"
                        + "c9 d7 a9 84 50 01 04 e0\n"
                        + "0d 82 eb f7\n"
        ));

        TEST_CASES.put(31, new TestCase(
                31,
                "Test_Case31",
                "Reversed 15693 Only & Caps Sync",
                Arrays.asList(
                        "E0 00 00 90 02 30 04",
                        "E0 00 00 91 03 2C 28 FF"
                ),
                CARD_ORDER_INSTRUCTIONS,
                "04 1E 65 EA A9 48 80\n"
                        + "01 00 00 00\n"
                        + "01 01 04 10 C3 0B 0E 05\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "38 87 0B 2E 34 0D 02 D0\n"
                        + "E0 12 00 08 04 95 31 AE\n"
                        + "E0 04 01 50 84 A9 D7 C9\n"
                        + "F7 EB 82 0D\n"
        ));

        TEST_CASES.put(32, new TestCase(
                32,
                "Test_Case32",
                "Customized Characters Test#001 - !@ #$ %^",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 0F FE FE FE 02 20 20 21 02 22 20 23 02 1E 20 1F"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "!@04#$1E#$65#$EA#$A9#$48#$80%^"
        ));

        TEST_CASES.put(33, new TestCase(
                33,
                "Test_Case33",
                "Customized Characters Test#002 -  &* () _+",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 0F FE FE FE 02 26 20 27 02 2D 20 2E 02 24 20 25"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "&*04()1E()65()EA()A9()48()80_+"
        ));

        TEST_CASES.put(34, new TestCase(
                34,
                "Test_Case34",
                "Customized Characters Test#003 - {} || :",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 0F FE FE FE 20 31 02 32 20 33 02 34 20 2F 02 30"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "{}04||1E||65||EA||A9||48||80:\""
        ));

        TEST_CASES.put(35, new TestCase(
                35,
                "Test_Case35",
                "Customized Characters Test#004 - ~< >? <SPACE>-",
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 0F FE FE FE 20 37 02 38 00 2C 00 2D 20 35 02 36"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "~<04>?1E>?65>?EA>?A9>?48>?80 -"
        ));

        TEST_CASES.put(36, new TestCase(
                36,
                "Test_Case36",
                "Customized Characters Test#005 - aB cD eF",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 06 20 07 00 08 20 09 00 04 20 05"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "aB04cD1ecD65cDeacDa9cD48cD80eF"
        ));

        TEST_CASES.put(37, new TestCase(
                37,
                "Test_Case37",
                "Customized Characters Test#006 - gH iJ kL",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 0C 20 0D 00 0E 20 0F 00 0A 20 0B"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "gH04iJ1eiJ65iJeaiJa9iJ48iJ80kL"
        ));

        TEST_CASES.put(38, new TestCase(
                38,
                "Test_Case38",
                "Customized Characters Test#007 - Mn Op Qr",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 20 12 00 13 20 14 00 15 20 10 00 11"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "Mn04Op1eOp65OpeaOpa9Op48Op80Qr"
        ));

        TEST_CASES.put(39, new TestCase(
                39,
                "Test_Case39",
                "Customized Characters Test#008 - St Uv Wx",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 20 18 00 19 20 1A 00 1B 20 16 00 17"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "St04Uv1eUv65UveaUva9Uv48Uv80Wx"
        ));

        TEST_CASES.put(40, new TestCase(
                40,
                "Test_Case40",
                "Customized Characters Test#009 - Yz 12 34",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 1E 00 1F 00 20 00 21 20 1C 00 1D"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "Yz04121e126512ea12a91248128034"
        ));

        TEST_CASES.put(41, new TestCase(
                41,
                "Test_Case41",
                "Customized Characters Test#010 - 56 78 90",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 24 00 25 00 26 00 27 00 22 00 23"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "5604781e786578ea78a97848788090"
        ));

        TEST_CASES.put(42, new TestCase(
                42,
                "Test_Case42",
                "Customized Characters Test#011 - [] \\ ;'",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 31 00 32 00 33 00 34 00 2F 00 30"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "[]04\\\\1e\\\\65\\\\ea\\\\a9\\\\48\\\\80;'"
        ));

        TEST_CASES.put(43, new TestCase(
                43,
                "Test_Case43",
                "Customized Characters Test#012 - `, ./ <CAP>a",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 37 00 38 00 39 00 04 00 35 00 36"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "`,04./1e./65./ea./a9./48./80A"
        ));

        TEST_CASES.put(44, new TestCase(
                44,
                "Test_Case44",
                "Customized Characters Test#013 - \\t- <SPACE><SPACE> \\t\\n",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 2C 00 2C 00 2B 00 28 00 2B 00 2D"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "\t-04  1e  65  ea  a9  48  80\t\n"
        ));

        TEST_CASES.put(45, new TestCase(
                45,
                "Test_Case45",
                "Customized Characters Test#014 - <SPACE><DEL> <DEL><SPACE> <DEL><DEL>\\t\\n",
                Arrays.asList(
                        "E0 00 00 90 02 20 00",
                        "E0 00 00 91 0F FE FE FE 00 2A 00 2C 00 2A 00 2A 00 2C 00 2A"
                ),
                MIFARE_7B_INSTRUCTIONS,
                "0 1 6 e a 4 "
        ));

        TEST_CASES.put(46, new TestCase(
                46,
                "Test_Case46",
                "Desfire RW1 Test",
                Arrays.asList(
                        "E0 00 00 E6 01 F4 01 01 F1 0A "
                                + "00 07 00 00 00 0A 60 01 00 A4 00 00 02 3F 00 "
                                + "08 5C 66 20 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 28 40 00 00 A4 00 00 02 23 47 "
                                + "08 5C 66 21 5C 63 14 71 77 65 72 74 79 75 69 6F 70 61 73 64 66 67 68 6A 6B 6C 7A "
                                + "5C 63 06 78 63 76 62 6E 6D 5C 78 00 28 "
                                + "00 17 00 00 00 12 00 00 00 D6 87 00 00 00 10 01 02 03 04 05 06 07 08 09 0A 0B 0C 0D 0E 0F 10 "
                                + "01 5C 66 00 5C 78 02 04 5C 64 5C 78 00 04 5C 78 00 28 "
                                + "00 17 00 00 00 2E 00 00 00 D6 87 00 00 00 10 01 02 03 04 05 06 07 08 09 0A 0B 0C 0D 0E 0F 10 "
                                + "01 5C 66 01 5C 63 0C 21 40 23 24 25 5E 26 2A 28 29 5F 2B "
                                + "5C 63 14 5B 5D 7B 7D 5C 7C 3B 3A 27 22 2C 3C 2E 3E 2F 3F 60 7E 2D 3D 5C 78 00 28 "
                                + "00 07 00 00 00 0A 00 00 00 B0 87 00 00 00 10 "
                                + "01 5C 66 00 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 16 00 00 00 B0 87 00 00 00 10 "
                                + "07 5C 66 01 5C 73 00 2C 5C 64 5C 78 02 1E 5C 78 20 1E 5C 78 00 28 "
                                + "00 07 00 00 00 0E 00 00 00 B0 87 00 00 00 10 "
                                + "01 5C 66 02 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 32 00 00 00 B0 87 00 00 00 10 "
                                + "08 5C 66 20 5C 78 20 2B 5C 73 02 1F 5C 64 "
                                + "5C 78 20 20 5C 78 20 21 5C 78 20 22 5C 78 20 23 5C 78 20 24 "
                                + "5C 78 20 25 5C 78 20 26 5C 78 20 27 5C 78 20 28 "
                                + "00 07 00 00 00 32 00 00 00 B0 87 00 00 00 10 "
                                + "20 5C 66 20 5C 78 00 2D 5C 78 02 2D 5C 78 00 2E 5C 78 02 2E "
                                + "5C 78 00 2F 5C 78 20 2F 5C 78 00 30 5C 78 02 30 5C 64 "
                                + "5C 78 00 1E 5C 78 00 2A 5C 78 00 28 "
                                + "00 07 00 00 00 36 00 00 00 B0 87 00 00 00 10 "
                                + "00 5C 66 20 5C 78 00 31 5C 78 02 31 5C 78 02 32 5C 78 00 33 "
                                + "5C 78 02 33 5C 78 02 34 5C 73 00 2A 5C 64 "
                                + "5C 78 00 39 5C 78 00 04 5C 78 00 39 5C 78 00 05 5C 78 00 28",
                        "E0 00 00 94 01 01"
                ),
                DESFIRE_INSTRUCTIONS,
                "9000\n"
                        + "qwertyuiopasdfghjklzxcvbnm\n"
                        + "Aa\n"
                        + "!@#$%^&*()_+[]{}\\|;:'\",<.>/?`~-=\n"
                        + "0102030405060708090a\n"
                        + "010 009 008 007 006 005 004 003 002 001!!\n"
                        + "00217304205466536202\n"
                        + "\t01@02@03@04@05@06@07@08@09@0a@0b@0c@0d@0e@0f@10@90@00#$%^&*()\n"
                        + "-_=+[{]}0102030405060708090A0B0C0D0E0F10\n"
                        + "\\||;:\"00000000000000010Ab\n"
        ));

        TEST_CASES.put(47, new TestCase(
                47,
                "Test_Case47",
                "Desfire RW2 Test",
                Arrays.asList(
                        "E0 00 00 E6 01 48 01 01 45 08 "
                                + "00 07 00 00 00 01 60 01 00 A4 00 00 02 3F 00 00 "
                                + "00 07 00 00 00 01 20 01 00 A4 00 00 02 23 47 00 "
                                + "00 17 00 00 00 01 00 01 00 D6 87 00 00 00 10 01 02 03 04 05 06 07 08 09 0A 0B 0C 0D 0E 0F 10 00 "
                                + "00 07 00 00 00 26 20 01 00 B0 87 00 00 00 10 "
                                + "29 5C 66 00 5C 78 02 34 5C 73 00 2B 5C 64 5C 78 02 35 5C 78 00 36 5C 78 02 36 5C 78 00 37 5C 78 02 37 5C 78 00 28 "
                                + "00 07 00 00 00 16 00 00 00 B0 87 00 00 00 10 "
                                + "00 5C 66 20 5C 73 20 2D 5C 78 00 39 5C 64 5C 78 00 39 5C 78 00 0A "
                                + "00 67 00 00 00 01 00 01 00 D6 87 00 00 00 60 "
                                + "20 21 22 23 24 25 26 27 28 29 2A 2B 2C 2D 2E 2F "
                                + "30 31 32 33 34 35 36 37 38 39 3A 3B 3C 3D 3E 3F "
                                + "40 41 42 43 44 45 46 47 48 49 4A 4B 4C 4D 4E 4F "
                                + "50 51 52 53 54 55 56 57 58 59 5A 5B 5C 5D 5E 5F "
                                + "60 61 62 63 64 65 66 67 68 69 6A 6B 6C 6D 6E 6F "
                                + "70 71 72 73 74 75 76 77 78 79 7A 7B 7C 7D 7E 7E 00 "
                                + "00 07 00 00 00 0E 00 00 00 B0 87 00 00 00 60 "
                                + "00 5C 66 21 5C 78 00 28 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 0E 00 00 00 B0 87 00 00 00 60 "
                                + "48 5C 66 21 5C 73 00 2D 5C 64 5C 78 00 28",
                        "E0 00 00 94 01 00"
                ),
                DESFIRE_INSTRUCTIONS,
                "\"0A\t09\t08\t07\t06\t05\t04\t03\t02\t01~,<.>\n"
                        + "01_02_03_04_05_06_07_08_09_0A_0B_0C_0D_0E_0F_10g\n"
                        + " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~~\n"
                        + "~~}|{zyxwvutsrqponmlkjihgfedcba`_^]\\[ZYXWVUTSRQPONMLKJIHGFEDCBA@?>=<;:9876543210/.-,+*)('&%$#\"! -90-00\n"
        ));

        TEST_CASES.put(48, new TestCase(
                48,
                "Test_Case48",
                "Desfire RW3 Test",
                Arrays.asList(
                        "E0 00 00 E6 01 F2 01 01 EF 04 "
                                + "00 07 00 00 00 01 00 01 00 A4 00 00 02 3F 00 00 "
                                + "00 07 00 00 00 01 00 01 00 A4 00 00 02 23 47 00 "
                                + "00 07 00 00 01 84 00 00 00 B0 87 00 00 00 04 "
                                + "00 5C 66 20 5C 62 5C 73 02 21 "
                                + "5C 78 00 00 5C 78 00 04 5C 78 00 05 5C 78 00 06 5C 78 00 07 "
                                + "5C 78 00 08 5C 78 00 09 5C 78 00 0A 5C 78 00 0B 5C 78 00 0C "
                                + "5C 78 00 0D 5C 78 00 0E 5C 78 00 0F 5C 64 "
                                + "5C 78 20 00 5C 78 20 04 5C 78 20 05 5C 78 20 06 5C 78 20 07 "
                                + "5C 78 20 08 5C 78 20 09 5C 78 20 0A 5C 78 20 0B 5C 78 20 0C "
                                + "5C 78 20 0D 5C 78 20 0E 5C 78 20 0F 5C 78 00 28 "
                                + "5C 73 00 31 "
                                + "5C 78 00 10 5C 78 00 11 5C 78 00 12 5C 78 00 13 5C 78 00 14 "
                                + "5C 78 00 15 5C 78 00 16 5C 78 00 17 5C 78 00 18 5C 78 00 19 "
                                + "5C 78 00 1A 5C 78 00 1B 5C 78 00 1C 5C 78 00 1D 5C 78 00 1E "
                                + "5C 78 00 1F 5C 64 "
                                + "5C 78 02 10 5C 78 02 11 5C 78 02 12 5C 78 02 13 5C 78 02 14 "
                                + "5C 78 02 15 5C 78 02 16 5C 78 02 17 5C 78 02 18 5C 78 02 19 "
                                + "5C 78 02 1A 5C 78 02 1B 5C 78 02 1C 5C 78 02 1D 5C 78 02 1E "
                                + "5C 78 02 1F 5C 78 00 28 "
                                + "5C 73 00 2C "
                                + "5C 78 00 20 5C 78 00 21 5C 78 00 22 5C 78 00 23 5C 78 00 24 "
                                + "5C 78 00 25 5C 78 00 26 5C 78 00 27 5C 78 00 27 5C 78 00 2A "
                                + "5C 78 00 2B 5C 78 00 2C 5C 78 00 2D 5C 78 00 2E 5C 78 00 2F 5C 64 "
                                + "5C 78 20 20 5C 78 20 21 5C 78 20 22 5C 78 20 23 5C 78 20 24 "
                                + "5C 78 20 25 5C 78 20 26 5C 78 20 27 5C 78 20 27 5C 78 20 2A "
                                + "5C 78 20 2B 5C 78 20 2C 5C 78 20 2D 5C 78 20 2E 5C 78 20 2F "
                                + "5C 78 00 28 "
                                + "00 07 00 00 00 2C 00 00 00 B0 87 00 00 00 04 "
                                + "01 5C 66 00 5C 78 00 35 5C 78 00 36 5C 78 00 37 5C 78 00 38 5C 64 "
                                + "5C 78 20 34 5C 78 20 35 5C 78 20 36 5C 78 20 37 5C 78 20 38 5C 62",
                        "E0 00 00 94 01 00"
                ),
                DESFIRE_INSTRUCTIONS,
                "abcdefghijkl20$21$22$23ABCDEFGHIJKL\n"
                        + "mnopqrstuvwxyz1220\\21\\22\\23MNOPQRSTUVWXYZ!@\n"
                        + "34567890\t -=[20 21 22 23#$%^&*()\t _+{\n"
                        + "`,./20212223\"~<>?"
        ));

        TEST_CASES.put(49, new TestCase(
                49,
                "Test_Case49",
                "Desfire Offset Test",
                Arrays.asList(
                        "E0 00 00 E6 01 CE 01 01 CB 07 "
                                + "00 07 00 00 00 01 00 01 00 A4 00 00 02 3F 00 00 "
                                + "00 07 00 00 00 01 00 01 00 A4 00 00 02 23 47 00 "
                                + "01 07 00 00 00 01 00 01 00 D6 87 00 00 01 00 "
                                + "01 02 03 04 05 06 07 08 09 0A 0B 0C 0D 0E 0F 10 "
                                + "11 12 13 14 15 16 17 18 19 1A 1B 1C 1D 1E 1F 20 "
                                + "21 22 23 24 25 26 27 28 29 2A 2B 2C 2D 2E 2F 30 "
                                + "31 32 33 34 35 36 37 38 39 3A 3B 3C 3D 3E 3F 40 "
                                + "41 42 43 44 45 46 47 48 49 4A 4B 4C 4D 4E 4F 50 "
                                + "51 52 53 54 55 56 57 58 59 5A 5B 5C 5D 5E 5F 60 "
                                + "61 62 63 64 65 66 67 68 69 6A 6B 6C 6D 6E 6F 70 "
                                + "71 72 73 74 75 76 77 78 79 7A 7B 7C 7D 7E 7F 80 "
                                + "81 82 83 84 85 86 87 88 89 8A 8B 8C 8D 8E 8F 90 "
                                + "91 92 93 94 95 96 97 98 99 9A 9B 9C 9D 9E 9F A0 "
                                + "A1 A2 A3 A4 A5 A6 A7 A8 A9 AA AB AC AD AE AF B0 "
                                + "B1 B2 B3 B4 B5 B6 B7 B8 B9 BA BB BC BD BE BF C0 "
                                + "C1 C2 C3 C4 C5 C6 C7 C8 C9 CA CB CC CD CE CF D0 "
                                + "D1 D2 D3 D4 D5 D6 D7 D8 D9 DA DB DC DD DE DF E0 "
                                + "E1 E2 E3 E4 E5 E6 E7 E8 E9 EA EB EC ED EE EF F0 "
                                + "F1 F2 F3 F4 F5 F6 F7 F8 F9 FA FB FC FD FE FF 00 00 "
                                + "00 07 00 00 00 2C 00 01 00 B0 87 00 00 00 FE "
                                + "28 5C 66 20 5C 6D 00 FE 5C 64 5C 78 00 28 "
                                + "5C 6D AA 54 5C 64 5C 78 00 28 "
                                + "5C 6D 55 A9 5C 64 5C 78 00 28 "
                                + "5C 6D FD 01 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 0E 00 01 00 B0 87 00 00 00 FE "
                                + "01 5C 66 00 5C 6D AA 54 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 12 00 01 00 B0 87 00 00 00 FE "
                                + "03 5C 66 01 5C 6D AA 54 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 12 00 01 00 B0 87 00 00 00 FE "
                                + "05 5C 66 01 5C 73 00 2C 5C 6D AA 54 5C 64 5C 78 00 28",
                        "E0 00 00 94 01 00"
                ),
                DESFIRE_INSTRUCTIONS,
                "0102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F20"
                        + "2122232425262728292A2B2C2D2E2F303132333435363738393A3B3C3D3E3F40"
                        + "4142434445464748494A4B4C4D4E4F505152535455565758595A5B5C5D5E5F60"
                        + "6162636465666768696A6B6C6D6E6F707172737475767778797A7B7C7D7E7F80"
                        + "8182838485868788898A8B8C8D8E8F909192939495969798999A9B9C9D9E9FA0"
                        + "A1A2A3A4A5A6A7A8A9AAABACADAEAFB0B1B2B3B4B5B6B7B8B9BABBBCBDBEBFC0"
                        + "C1C2C3C4C5C6C7C8C9CACBCCCDCECFD0D1D2D3D4D5D6D7D8D9DADBDCDDDEDFE0"
                        + "E1E2E3E4E5E6E7E8E9EAEBECEDEEEFF0F1F2F3F4F5F6F7F8F9FAFBFCFDFE9000\n"
                        + "ABACADAEAFB0B1B2B3B4B5B6B7B8B9BABBBCBDBEBFC0"
                        + "C1C2C3C4C5C6C7C8C9CACBCCCDCECFD0D1D2D3D4D5D6D7D8D9DADBDCDDDEDFE0"
                        + "E1E2E3E4E5E6E7E8E9EAEBECEDEEEFF0F1F2F3F4F5F6F7F8F9FAFBFCFDFE9000\n"
                        + "565758595A5B5C5D5E5F606162636465666768696A6B6C6D6E6F70"
                        + "7172737475767778797A7B7C7D7E7F808182838485868788898A8B8C8D8E8F90"
                        + "9192939495969798999A9B9C9D9E9FA0A1A2A3A4A5A6A7A8A9AAABACADAEAFB0"
                        + "B1B2B3B4B5B6B7B8B9BABBBCBDBEBFC0C1C2C3C4C5C6C7C8C9CACBCCCDCECFD0"
                        + "D1D2D3D4D5D6D7D8D9DADBDCDDDEDFE0E1E2E3E4E5E6E7E8E9EAEBECEDEEEFF0"
                        + "F1F2F3F4F5F6F7F8F9FAFBFCFDFE9000\n"
                        + "FE9000\n"
                        + "abacadaeafb0b1b2b3b4\n"
                        + "180 179 178 177 176 175 174 173 172 171\n"
                        + "171 172 173 174 175 176 177 178 179 180\n"
        ));

        TEST_CASES.put(50, new TestCase(
                50,
                "Test_Case50",
                "Desfire DDDD Test",
                Arrays.asList(
                        "E0 00 00 E6 00 E6 01 00 E3 09 "
                                + "00 07 00 00 00 01 00 01 00 A4 00 00 02 3F 00 00 "
                                + "00 07 00 00 00 01 00 00 00 A4 00 00 02 23 47 00 "
                                + "00 21 00 00 00 01 00 01 00 D6 87 00 00 00 1A "
                                + "FF FF 80 00 00 00 00 00 00 01 FF FF FF FF FF FF FF FF 00 00 00 00 00 00 00 00 00 "
                                + "00 07 00 00 00 0E 00 00 00 B0 87 00 00 00 10 "
                                + "01 5C 66 01 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 0A 00 01 00 B0 87 00 00 00 10 "
                                + "11 5C 66 02 5C 64 5C 78 00 28 "
                                + "00 0F 00 00 00 01 00 01 00 D6 87 00 00 00 08 "
                                + "FF FF FF FF FF FF FF FF 00 "
                                + "00 07 00 00 00 0A 00 01 00 B0 87 00 00 00 08 "
                                + "01 5C 66 02 5C 64 5C 78 00 28 "
                                + "00 0F 00 00 00 01 00 01 00 D6 87 00 00 00 08 "
                                + "00 00 00 00 00 00 00 00 00 "
                                + "00 07 00 00 00 0A 00 01 00 B0 87 00 00 00 08 "
                                + "11 5C 66 02 5C 64 5C 78 00 28",
                        "E0 00 00 94 01 00"
                ),
                DESFIRE_INSTRUCTIONS,
                "255 255 128 000 000 000 000 000 000 001\n"
                        + "9223372036854775809\n"
                        + "18446744073709551615\n"
                        + "\n"
        ));

        TEST_CASES.put(51, new TestCase(
                51,
                "Test_Case51",
                "Suica Script Test",
                Arrays.asList(
                        "E0 00 00 E6 00 CA 01 00 C7 06 "
                                + "00 07 00 07 00 0A 20 03 FF C2 00 00 02 81 00 "
                                + "C0 03 00 90 00 90 00 00 5C 66 20 5C 64 5C 78 00 28 "
                                + "00 07 00 07 00 0A 00 03 FF C2 00 00 02 84 00 "
                                + "C0 03 00 90 00 90 00 21 5C 66 00 5C 64 5C 78 00 28 "
                                + "00 0B 00 07 00 0A 00 03 FF C2 00 00 06 FF 6E 03 05 01 89 "
                                + "C0 03 00 90 00 90 00 23 5C 66 01 5C 64 5C 78 00 28 "
                                + "00 09 00 00 00 0A 00 01 FF C2 00 02 04 8F 02 03 01 "
                                + "05 5C 66 01 5C 64 5C 78 00 28 "
                                + "00 14 00 00 00 0E 00 01 FF C2 00 01 0F 5F 46 04 40 42 0F 00 95 06 06 00 FF FF 01 00 "
                                + "08 5C 66 20 5C 73 00 28 5C 64 5C 78 00 28 "
                                + "00 07 00 00 00 0E 00 01 FF C2 00 00 02 82 00 "
                                + "07 5C 66 00 5C 73 00 2C 5C 64 5C 78 00 28",
                        "E0 00 00 94 01 00"
                ),
                SUICA_PATTERN_INSTRUCTIONS,
                "c003009000\n"
                        + "C003009000\n"
                        + "000144000003192\n"
                        + "192003001100001\n"
                        + "c0\n03\n00\n90\n00\n92\n01\n00\n96\n02\n00\n00\n97\n14\n14\n01\n01\n01\n03\n10\n"
                        + "cf\n0b\n01\n04\n10\n0b\n4b\n42\n84\n85\nd0\nff\n00\n03\n90\n00\n"
                        + "00 90 00 03 c0\n"
        ));

        TEST_CASES.put(52, new TestCase(
                52,
                "Test_Case52",
                "SLIX2 Script Test",
                Arrays.asList(
                        "E0 00 00 E6 01 E9 01 01 E6 05 "
                                + "00 08 00 A6 00 0E 00 03 FF FB 00 00 03 23 00 27 "
                                + "55 AA AA 55 AA AA 00 01 02 03 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "11 11 11 11 22 22 22 22 33 33 33 33 44 44 44 44 "
                                + "55 55 55 55 66 66 66 66 77 77 77 77 88 88 88 88 0A 0B 0C 0D "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "55 AA AA 55 AA AA 90 00 "
                                + "20 5C 66 20 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 08 00 00 00 0E 00 01 FF FB 00 00 03 23 00 27 "
                                + "48 5C 66 20 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 08 00 00 00 0E 00 01 FF FB 00 00 03 23 00 27 "
                                + "03 5C 66 00 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 08 00 03 00 0E 00 02 FF FB 00 00 03 23 00 27 01 02 03 "
                                + "20 5C 66 20 5C 73 00 2C 5C 64 5C 78 00 28 "
                                + "00 08 00 A6 00 0E 00 03 FF FB 00 00 03 23 00 27 "
                                + "55 AA AA 55 AA AA 00 01 02 03 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "11 11 11 11 22 22 22 22 33 33 33 33 44 44 44 44 "
                                + "55 55 55 55 66 66 66 66 77 77 77 77 88 88 88 88 0A 0B 0C 0D "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "00 00 00 00 00 00 00 00 00 00 00 00 "
                                + "55 AA AA 55 AA AA 90 00 "
                                + "05 5C 66 00 5C 73 00 2C 5C 64 5C 78 00 28",
                        "E0 00 00 94 01 00"
                ),
                SLIX2_INSTRUCTIONS,
                "55 AA 55 AA 00 01 02 03 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "11 11 11 11 22 22 22 22 33 33 33 33 44 44 44 44 "
                        + "55 55 55 55 66 66 66 66 77 77 77 77 88 88 88 88 0A 0B 0C 0D "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 55 AA 55 AA\n"
                        + "aa 55 aa 55 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 0d 0c 0b 0a "
                        + "88 88 88 88 77 77 77 77 66 66 66 66 55 55 55 55 "
                        + "44 44 44 44 33 33 33 33 22 22 22 22 11 11 11 11 "
                        + "00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 "
                        + "03 02 01 00 aa 55 aa 55 90 00\n"
                        + "55 aa 55 aa 00 01 02 03 00 00\n"
                        + "00 00 03 02 01 00 aa 55 aa 55\n"
        ));
    }

    private TestCaseRepository() {
    }

    @Nullable
    static TestCase getTestCase(int testNo, @SuppressWarnings("unused") @NonNull String language) {
        return TEST_CASES.get(testNo);
    }
}
