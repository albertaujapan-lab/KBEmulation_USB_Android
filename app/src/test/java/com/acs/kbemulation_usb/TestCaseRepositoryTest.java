package com.acs.kbemulation_usb;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.Arrays;

public class TestCaseRepositoryTest {

    @Test
    public void testCase01MatchesSpecification() {
        TestCase tc = TestCaseRepository.getTestCase(1, "English");
        assertNotNull(tc);
        assertEquals(1, tc.getTestNo());
        assertEquals("Test_Case01", tc.getTitle());
        assertEquals("HID_CCID", tc.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2C 2C FF"),
                tc.getEscapeCommands());
        assertEquals(
                "04 1E 65 EA A9 48 80 01 00 00 00 01 01 04 10 C3 0B 0E 05 2A 0A 3C 00 "
                        + "00 22 17 C5 38 87 0B 2E 34 0D 02 D0 AE 31 95 04 08 00 12 E0 "
                        + "C9 D7 A9 84 50 01 04 E0 F7 EB 82 0D ",
                tc.getExpectedUid());
    }

    @Test
    public void testCase02MatchesSpecification() {
        TestCase tc = TestCaseRepository.getTestCase(2, "English");
        assertNotNull(tc);
        assertEquals(2, tc.getTestNo());
        assertEquals("Test_Case02", tc.getTitle());
        assertEquals("Cap_Off", tc.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 20 00", "E0 00 00 91 03 2C 28 FF"),
                tc.getEscapeCommands());
        assertEquals(
                "04 1e 65 ea a9 48 80\n"
                        + "01 00 00 00\n"
                        + "01 01 04 10 c3 0b 0e 05\n"
                        + "2a 0a 3c 00\n"
                        + "00 22 17 c5\n"
                        + "38 87 0b 2e 34 0d 02 d0\n"
                        + "ae 31 95 04 08 00 12 e0\n"
                        + "c9 d7 a9 84 50 01 04 e0\n"
                        + "f7 eb 82 0d\n",
                tc.getExpectedUid());
    }

    @Test
    public void testCase03Through10MatchSpecification() {
        TestCase tc3 = TestCaseRepository.getTestCase(3, "English");
        assertNotNull(tc3);
        assertEquals(3, tc3.getTestNo());
        assertEquals("Test_Case03", tc3.getTitle());
        assertEquals("Reversed All (0x01) & iOS on-Screen Keyboard", tc3.getSubtitle());
        assertEquals(
                Arrays.asList(
                        "E0 00 00 90 02 30 01",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 01"),
                tc3.getEscapeCommands());
        assertEquals(
                "80 48 A9 EA 65 1E 04\n"
                        + "00 00 00 01\n"
                        + "05 0E 0B C3 10 04 01 01\n"
                        + "00 3C 0A 2A\n"
                        + "C5 17 22 00\n"
                        + "D0 02 0D 34 2E 0B 87 38\n"
                        + "E0 12 00 08 04 95 31 AE\n"
                        + "E0 04 01 50 84 A9 D7 C9\n"
                        + "0D 82 EB F7\n",
                tc3.getExpectedUid());

        TestCase tc4 = TestCaseRepository.getTestCase(4, "English");
        assertNotNull(tc4);
        assertEquals("Test_Case04", tc4.getTitle());
        assertEquals("Output_Format1 (Decimal in Byte) & iOS onScreen Keyboard", tc4.getSubtitle());
        assertEquals(
                Arrays.asList(
                        "E0 00 00 90 02 31 00",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 01"),
                tc4.getEscapeCommands());
        assertEquals(
                "004 030 101 234 169 072 128\n"
                        + "001 000 000 000\n"
                        + "001 001 004 016 195 011 014 005\n"
                        + "042 010 060 000\n"
                        + "000 034 023 197\n"
                        + "056 135 011 046 052 013 002 208\n"
                        + "174 049 149 004 008 000 018 224\n"
                        + "201 215 169 132 080 001 004 224\n"
                        + "247 235 130 013\n",
                tc4.getExpectedUid());

        TestCase tc5 = TestCaseRepository.getTestCase(5, "English");
        assertNotNull(tc5);
        assertEquals("Test_Case05", tc5.getTitle());
        assertEquals("Output_Format2 (Decimal Word)", tc5.getSubtitle());
        assertEquals(
                Arrays.asList(
                        "E0 00 00 90 02 32 00",
                        "E0 00 00 91 03 2C 28 FF",
                        "E0 00 00 94 01 00"),
                tc5.getEscapeCommands());
        assertEquals(
                "1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "1 6 7 7 7 2 1 6\n"
                        + "7 2 3 4 3 5 3 9 0 5 2 9 0 8 0 3 7\n"
                        + "7 0 5 3 1 3 7 9 2\n"
                        + "2 2 3 4 3 0 9\n"
                        + "4 0 7 3 2 3 6 6 8 1 0 4 9 5 7 2 0 4 8\n"
                        + "1 2 5 5 1 9 7 7 4 8 1 0 0 4 9 1 3 3 7 6\n"
                        + "1 4 5 4 4 2 7 9 9 0 7 3 5 9 3 2 7 4 5 6\n"
                        + "4 1 5 9 4 0 6 6 0 5\n",
                tc5.getExpectedUid());

        TestCase tc6 = TestCaseRepository.getTestCase(6, "English");
        assertNotNull(tc6);
        assertEquals("Test_Case06", tc6.getTitle());
        assertEquals("Output_Format3 (6H-6H)", tc6.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 33 00", "E0 00 00 91 03 2C 28 FF"),
                tc6.getEscapeCommands());
        assertEquals(
                "A9 48 80\n"
                        + "00 00 00\n"
                        + "0B 0E 05\n"
                        + "0A 3C 00\n"
                        + "22 17 C5\n"
                        + "0D 02 D0\n"
                        + "00 12 E0\n"
                        + "01 04 E0\n"
                        + "EB 82 0D\n",
                tc6.getExpectedUid());

        TestCase tc7 = TestCaseRepository.getTestCase(7, "English");
        assertNotNull(tc7);
        assertEquals("Test_Case07", tc7.getTitle());
        assertEquals("Output_Format4 (8H-8H)", tc7.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 34 00", "E0 00 00 91 03 2C 28 FF"),
                tc7.getEscapeCommands());
        assertEquals(
                "EA A9 48 80\n"
                        + "01 00 00 00\n"
                        + "C3 0B 0E 05\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "34 0D 02 D0\n"
                        + "08 00 12 E0\n"
                        + "50 01 04 E0\n"
                        + "F7 EB 82 0D\n",
                tc7.getExpectedUid());

        TestCase tc8 = TestCaseRepository.getTestCase(8, "English");
        assertNotNull(tc8);
        assertEquals("Test_Case08", tc8.getTitle());
        assertEquals("Output_Format5 (10H-10H)", tc8.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 35 00", "E0 00 00 91 03 2C 28 FF"),
                tc8.getEscapeCommands());
        assertEquals(
                "65 EA A9 48 80\n"
                        + "00 01 00 00 00\n"
                        + "10 C3 0B 0E 05\n"
                        + "00 2A 0A 3C 00\n"
                        + "00 00 22 17 C5\n"
                        + "2E 34 0D 02 D0\n"
                        + "04 08 00 12 E0\n"
                        + "84 50 01 04 E0\n"
                        + "00 F7 EB 82 0D\n",
                tc8.getExpectedUid());

        TestCase tc9 = TestCaseRepository.getTestCase(9, "English");
        assertNotNull(tc9);
        assertEquals("Test_Case09", tc9.getTitle());
        assertEquals("Output_Format6 (14H-14H)", tc9.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 36 00", "E0 00 00 91 03 2C 28 FF"),
                tc9.getEscapeCommands());
        assertEquals(
                "04 1E 65 EA A9 48 80\n"
                        + "00 00 00 01 00 00 00\n"
                        + "01 04 10 C3 0B 0E 05\n"
                        + "00 00 00 2A 0A 3C 00\n"
                        + "00 00 00 00 22 17 C5\n"
                        + "87 0B 2E 34 0D 02 D0\n"
                        + "31 95 04 08 00 12 E0\n"
                        + "D7 A9 84 50 01 04 E0\n"
                        + "00 00 00 F7 EB 82 0D\n",
                tc9.getExpectedUid());

        TestCase tc10 = TestCaseRepository.getTestCase(10, "English");
        assertNotNull(tc10);
        assertEquals("Test_Case10", tc10.getTitle());
        assertEquals("Output_Format7 (20H-20H)", tc10.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 37 00", "E0 00 00 91 03 2C 28 FF"),
                tc10.getEscapeCommands());
        assertEquals(
                "00 00 00 04 1E 65 EA A9 48 80\n"
                        + "00 00 00 00 00 00 01 00 00 00\n"
                        + "00 00 01 01 04 10 C3 0B 0E 05\n"
                        + "00 00 00 00 00 00 2A 0A 3C 00\n"
                        + "00 00 00 00 00 00 00 22 17 C5\n"
                        + "00 00 38 87 0B 2E 34 0D 02 D0\n"
                        + "00 00 AE 31 95 04 08 00 12 E0\n"
                        + "00 00 C9 D7 A9 84 50 01 04 E0\n"
                        + "00 00 00 00 00 00 F7 EB 82 0D\n",
                tc10.getExpectedUid());

        for (int testNo = 2; testNo <= 10; testNo++) {
            TestCase tc = TestCaseRepository.getTestCase(testNo, "English");
            assertNotNull(tc);
            assertEquals(9, tc.getExpectedUid().split("\n", -1).length - 1);
            for (String cmd : tc.getEscapeCommands()) {
                assertNotNull(Hex.toByteArray(cmd));
            }
        }
    }

    @Test
    public void testCase11Through20MatchSpecification() {
        TestCase tc11 = TestCaseRepository.getTestCase(11, "English");
        assertNotNull(tc11);
        assertEquals(11, tc11.getTestNo());
        assertEquals("Test_Case11", tc11.getTitle());
        assertEquals("Output_Format8 (6H-8D)", tc11.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 38 00", "E0 00 00 91 03 2C 28 FF"),
                tc11.getEscapeCommands());
        assertEquals(
                "1 1 0 9 4 1 4 4\n"
                        + "0 0 0 0 0 0 0 0\n"
                        + "0 0 7 2 4 4 8 5\n"
                        + "0 0 6 7 0 7 2 0\n"
                        + "0 2 2 3 4 3 0 9\n"
                        + "0 0 8 5 2 6 8 8\n"
                        + "0 0 0 0 4 8 3 2\n"
                        + "0 0 0 6 6 7 8 4\n"
                        + "1 5 4 3 4 2 5 3\n",
                tc11.getExpectedUid());

        TestCase tc12 = TestCaseRepository.getTestCase(12, "English");
        assertNotNull(tc12);
        assertEquals("Test_Case12", tc12.getTitle());
        assertEquals("Output_Format9 (6H-10D)", tc12.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 39 00", "E0 00 00 91 03 2C 28 FF"),
                tc12.getEscapeCommands());
        assertEquals(
                "0 0 1 1 0 9 4 1 4 4\n"
                        + "0 0 0 0 0 0 0 0 0 0\n"
                        + "0 0 0 0 7 2 4 4 8 5\n"
                        + "0 0 0 0 6 7 0 7 2 0\n"
                        + "0 0 0 2 2 3 4 3 0 9\n"
                        + "0 0 0 0 8 5 2 6 8 8\n"
                        + "0 0 0 0 0 0 4 8 3 2\n"
                        + "0 0 0 0 0 6 6 7 8 4\n"
                        + "0 0 1 5 4 3 4 2 5 3\n",
                tc12.getExpectedUid());

        TestCase tc13 = TestCaseRepository.getTestCase(13, "English");
        assertNotNull(tc13);
        assertEquals("Test_Case13", tc13.getTitle());
        assertEquals("Output_Format10 (8H-10D)", tc13.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 3A 00", "E0 00 00 91 03 2C 28 FF"),
                tc13.getEscapeCommands());
        assertEquals(
                "3 9 3 6 9 6 2 6 8 8\n"
                        + "0 0 1 6 7 7 7 2 1 6\n"
                        + "3 2 7 2 2 8 1 6 0 5\n"
                        + "0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 2 2 3 4 3 0 9\n"
                        + "0 8 7 3 2 6 7 9 2 0\n"
                        + "0 1 3 4 2 2 2 5 6 0\n"
                        + "1 3 4 2 2 4 4 0 6 4\n"
                        + "4 1 5 9 4 0 6 6 0 5\n",
                tc13.getExpectedUid());

        TestCase tc14 = TestCaseRepository.getTestCase(14, "English");
        assertNotNull(tc14);
        assertEquals("Test_Case14", tc14.getTitle());
        assertEquals("Output_Format11 (10H-14D)", tc14.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 3B 00", "E0 00 00 91 03 2C 28 FF"),
                tc14.getEscapeCommands());
        assertEquals(
                "0 0 4 3 7 7 2 8 6 5 9 5 8 4\n"
                        + "0 0 0 0 0 0 1 6 7 7 7 2 1 6\n"
                        + "0 0 0 7 1 9 9 1 7 5 8 3 4 1\n"
                        + "0 0 0 0 0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 0 0 0 0 2 2 3 4 3 0 9\n"
                        + "0 0 1 9 8 4 4 1 7 6 3 5 3 6\n"
                        + "0 0 0 1 7 3 1 4 0 9 1 7 4 4\n"
                        + "0 0 5 6 8 2 7 7 9 2 7 1 3 6\n"
                        + "0 0 0 0 4 1 5 9 4 0 6 6 0 5\n",
                tc14.getExpectedUid());

        TestCase tc15 = TestCaseRepository.getTestCase(15, "English");
        assertNotNull(tc15);
        assertEquals("Test_Case15", tc15.getTitle());
        assertEquals("Output_Format12 (2H4H-8D)", tc15.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 3C 00", "E0 00 00 91 03 2C 28 FF"),
                tc15.getEscapeCommands());
        assertEquals(
                "1 6 9 1 8 5 6 0\n"
                        + "0 0 0 0 0 0 0 0\n"
                        + "0 1 1 0 3 5 8 9\n"
                        + "0 1 0 1 5 3 6 0\n"
                        + "0 3 4 0 6 0 8 5\n"
                        + "0 1 3 0 0 7 2 0\n"
                        + "0 0 0 0 4 8 3 2\n"
                        + "0 0 1 0 1 2 4 8\n"
                        + "2 3 5 3 3 2 9 3\n",
                tc15.getExpectedUid());

        TestCase tc16 = TestCaseRepository.getTestCase(16, "English");
        assertNotNull(tc16);
        assertEquals("Test_Case16", tc16.getTitle());
        assertEquals("Output_Format13 (14H-17D)", tc16.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 3D 00", "E0 00 00 91 03 2C 28 FF"),
                tc16.getEscapeCommands());
        assertEquals(
                "0 1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "0 0 0 0 0 0 0 0 0 1 6 7 7 7 2 1 6\n"
                        + "0 0 2 8 5 9 4 5 0 1 4 9 8 0 1 0 1\n"
                        + "0 0 0 0 0 0 0 0 7 0 5 3 1 3 7 9 2\n"
                        + "0 0 0 0 0 0 0 0 0 0 2 2 3 4 3 0 9\n"
                        + "3 8 0 1 1 4 1 4 9 2 5 6 0 7 6 3 2\n"
                        + "1 3 9 5 6 1 1 8 4 0 5 4 5 2 5 1 2\n"
                        + "6 0 7 0 3 5 0 5 7 3 5 8 1 2 3 2 0\n"
                        + "0 0 0 0 0 0 0 4 1 5 9 4 0 6 6 0 5\n",
                tc16.getExpectedUid());

        TestCase tc17 = TestCaseRepository.getTestCase(17, "English");
        assertNotNull(tc17);
        assertEquals("Test_Case17", tc17.getTitle());
        assertEquals("Output_Format14 (14H-17D Removing Leading 0s)", tc17.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 7D 00", "E0 00 00 91 03 2C 28 FF"),
                tc17.getEscapeCommands());
        assertEquals(
                "1 1 5 9 3 2 2 9 8 4 3 3 5 4 8 8\n"
                        + "1 6 7 7 7 2 1 6\n"
                        + "2 8 5 9 4 5 0 1 4 9 8 0 1 0 1\n"
                        + "7 0 5 3 1 3 7 9 2\n"
                        + "2 2 3 4 3 0 9\n"
                        + "3 8 0 1 1 4 1 4 9 2 5 6 0 7 6 3 2\n"
                        + "1 3 9 5 6 1 1 8 4 0 5 4 5 2 5 1 2\n"
                        + "6 0 7 0 3 5 0 5 7 3 5 8 1 2 3 2 0\n"
                        + "4 1 5 9 4 0 6 6 0 5\n",
                tc17.getExpectedUid());

        TestCase tc18 = TestCaseRepository.getTestCase(18, "English");
        assertNotNull(tc18);
        assertEquals("Test_Case18", tc18.getTitle());
        assertEquals("Character_Test1", tc18.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 FF 28 2D"),
                tc18.getEscapeCommands());
        assertEquals(
                "-041E65EAA94880\n"
                        + "-01000000\n"
                        + "-01010410C30B0E05\n"
                        + "-2A0A3C00\n"
                        + "-002217C5\n"
                        + "-38870B2E340D02D0\n"
                        + "-AE319504080012E0\n"
                        + "-C9D7A984500104E0\n"
                        + "-F7EB820D\n",
                tc18.getExpectedUid());

        TestCase tc19 = TestCaseRepository.getTestCase(19, "English");
        assertNotNull(tc19);
        assertEquals("Test_Case19", tc19.getTitle());
        assertEquals("Character_Test2", tc19.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 33 28 2D"),
                tc19.getEscapeCommands());
        assertEquals(
                "-04;1E;65;EA;A9;48;80\n"
                        + "-01;00;00;00\n"
                        + "-01;01;04;10;C3;0B;0E;05\n"
                        + "-2A;0A;3C;00\n"
                        + "-00;22;17;C5\n"
                        + "-38;87;0B;2E;34;0D;02;D0\n"
                        + "-AE;31;95;04;08;00;12;E0\n"
                        + "-C9;D7;A9;84;50;01;04;E0\n"
                        + "-F7;EB;82;0D\n",
                tc19.getExpectedUid());

        TestCase tc20 = TestCaseRepository.getTestCase(20, "English");
        assertNotNull(tc20);
        assertEquals("Test_Case20", tc20.getTitle());
        assertEquals("Character_Test3", tc20.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 27 2C 36"),
                tc20.getEscapeCommands());
        assertEquals(
                ",0401E0650EA0A9048080 "
                        + ",01000000000 "
                        + ",010010040100C300B00E005 "
                        + ",2A00A03C000 "
                        + ",000220170C5 "
                        + ",3808700B02E03400D0020D0 "
                        + ",AE0310950040080000120E0 "
                        + ",C90D70A90840500010040E0 "
                        + ",F70EB08200D ",
                tc20.getExpectedUid());

        for (int testNo = 11; testNo <= 20; testNo++) {
            TestCase tc = TestCaseRepository.getTestCase(testNo, "English");
            assertNotNull(tc);
            if (testNo <= 19) {
                assertEquals(9, tc.getExpectedUid().split("\n", -1).length - 1);
            } else {
                assertEquals(9, tc.getExpectedUid().split(" ", -1).length - 1);
            }
            for (String cmd : tc.getEscapeCommands()) {
                assertNotNull(Hex.toByteArray(cmd));
            }
        }
    }

    @Test
    public void testCase21MatchesSpecification() {
        TestCase tc21 = TestCaseRepository.getTestCase(21, "English");
        assertNotNull(tc21);
        assertEquals(21, tc21.getTestNo());
        assertEquals("Test_Case21", tc21.getTitle());
        assertEquals("Character_Test4", tc21.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2C 2B 28"),
                tc21.getEscapeCommands());
        assertEquals(
                "\n04 1E 65 EA A9 48 80\t"
                        + "\n01 00 00 00\t"
                        + "\n01 01 04 10 C3 0B 0E 05\t"
                        + "\n2A 0A 3C 00\t"
                        + "\n00 22 17 C5\t"
                        + "\n38 87 0B 2E 34 0D 02 D0\t"
                        + "\nAE 31 95 04 08 00 12 E0\t"
                        + "\nC9 D7 A9 84 50 01 04 E0\t"
                        + "\nF7 EB 82 0D\t",
                tc21.getExpectedUid());
        assertEquals(9, tc21.getExpectedUid().split("\t", -1).length - 1);
        assertEquals(9, tc21.getExpectedUid().split("\n", -1).length - 1);
        for (String cmd : tc21.getEscapeCommands()) {
            assertNotNull(Hex.toByteArray(cmd));
        }
    }

    @Test
    public void testCase22Through31MatchSpecification() {
        TestCase tc22 = TestCaseRepository.getTestCase(22, "English");
        assertNotNull(tc22);
        assertEquals(22, tc22.getTestNo());
        assertEquals("Test_Case22", tc22.getTitle());
        assertEquals("Character_Test5", tc22.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2C 2D FF"),
                tc22.getEscapeCommands());
        assertEquals(
                "04 1E 65 EA A9 48 80-"
                        + "01 00 00 00-"
                        + "01 01 04 10 C3 0B 0E 05-"
                        + "2A 0A 3C 00-"
                        + "00 22 17 C5-"
                        + "38 87 0B 2E 34 0D 02 D0-"
                        + "AE 31 95 04 08 00 12 E0-"
                        + "C9 D7 A9 84 50 01 04 E0-"
                        + "F7 EB 82 0D-",
                tc22.getExpectedUid());

        TestCase tc23 = TestCaseRepository.getTestCase(23, "English");
        assertNotNull(tc23);
        assertEquals("Test_Case23", tc23.getTitle());
        assertEquals("Character_Test6", tc23.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2C 2A FF"),
                tc23.getEscapeCommands());
        assertEquals(
                "04 1E 65 EA A9 48 801 00 00 001 01 04 10 C3 0B 0E 02A 0A 3C 000 22 17 C"
                        + "38 87 0B 2E 34 0D 02 DAE 31 95 04 08 00 12 EC9 D7 A9 84 50 01 04 E"
                        + "F7 EB 82 0",
                tc23.getExpectedUid());

        TestCase tc24 = TestCaseRepository.getTestCase(24, "English");
        assertNotNull(tc24);
        assertEquals("Test_Case24", tc24.getTitle());
        assertEquals("Character_Test7", tc24.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 36 33 FF"),
                tc24.getEscapeCommands());
        assertEquals(
                "04,1E,65,EA,A9,48,80;01,00,00,00;01,01,04,10,C3,0B,0E,05;2A,0A,3C,00;"
                        + "00,22,17,C5;38,87,0B,2E,34,0D,02,D0;AE,31,95,04,08,00,12,E0;"
                        + "C9,D7,A9,84,50,01,04,E0;F7,EB,82,0D;",
                tc24.getExpectedUid());

        TestCase tc25 = TestCaseRepository.getTestCase(25, "English");
        assertNotNull(tc25);
        assertEquals("Test_Case25", tc25.getTitle());
        assertEquals("Character_Test8", tc25.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2D 36 FF"),
                tc25.getEscapeCommands());
        assertEquals(
                "04-1E-65-EA-A9-48-80,01-00-00-00,01-01-04-10-C3-0B-0E-05,2A-0A-3C-00,"
                        + "00-22-17-C5,38-87-0B-2E-34-0D-02-D0,AE-31-95-04-08-00-12-E0,"
                        + "C9-D7-A9-84-50-01-04-E0,F7-EB-82-0D,",
                tc25.getExpectedUid());

        TestCase tc26 = TestCaseRepository.getTestCase(26, "English");
        assertNotNull(tc26);
        assertEquals("Test_Case26", tc26.getTitle());
        assertEquals("Character_Test9", tc26.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 2D 28 FF"),
                tc26.getEscapeCommands());
        assertEquals(
                "04-1E-65-EA-A9-48-80\n"
                        + "01-00-00-00\n"
                        + "01-01-04-10-C3-0B-0E-05\n"
                        + "2A-0A-3C-00\n"
                        + "00-22-17-C5\n"
                        + "38-87-0B-2E-34-0D-02-D0\n"
                        + "AE-31-95-04-08-00-12-E0\n"
                        + "C9-D7-A9-84-50-01-04-E0\n"
                        + "F7-EB-82-0D\n",
                tc26.getExpectedUid());

        TestCase tc27 = TestCaseRepository.getTestCase(27, "English");
        assertNotNull(tc27);
        assertEquals("Test_Case27", tc27.getTitle());
        assertEquals("Character_Test10", tc27.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 00", "E0 00 00 91 03 28 FF 33"),
                tc27.getEscapeCommands());
        assertEquals(
                ";04\n1E\n65\nEA\nA9\n48\n80"
                        + ";01\n00\n00\n00"
                        + ";01\n01\n04\n10\nC3\n0B\n0E\n05"
                        + ";2A\n0A\n3C\n00"
                        + ";00\n22\n17\nC5"
                        + ";38\n87\n0B\n2E\n34\n0D\n02\nD0"
                        + ";AE\n31\n95\n04\n08\n00\n12\nE0"
                        + ";C9\nD7\nA9\n84\n50\n01\n04\nE0"
                        + ";F7\nEB\n82\n0D",
                tc27.getExpectedUid());
        assertEquals(9, tc27.getExpectedUid().split(";", -1).length - 1);

        TestCase tc28 = TestCaseRepository.getTestCase(28, "English");
        assertNotNull(tc28);
        assertEquals("Test_Case28", tc28.getTitle());
        assertEquals("4-Byte UID", tc28.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 10 00", "E0 00 00 91 03 2C 28 FF"),
                tc28.getEscapeCommands());
        assertEquals(
                "01 00 00 00\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "F7 EB 82 0D\n",
                tc28.getExpectedUid());
        assertEquals(4, tc28.getExpectedUid().split("\n", -1).length - 1);

        TestCase tc29 = TestCaseRepository.getTestCase(29, "English");
        assertNotNull(tc29);
        assertEquals("Test_Case29", tc29.getTitle());
        assertEquals("Reverse All (0x06)", tc29.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 06", "E0 00 00 91 03 2C 28 FF"),
                tc29.getEscapeCommands());
        assertEquals(
                "80 48 A9 EA 65 1E 04\n"
                        + "00 00 00 01\n"
                        + "05 0E 0B C3 10 04 01 01\n"
                        + "00 3C 0A 2A\n"
                        + "C5 17 22 00\n"
                        + "D0 02 0D 34 2E 0B 87 38\n"
                        + "E0 12 00 08 04 95 31 AE\n"
                        + "E0 04 01 50 84 A9 D7 C9\n"
                        + "0D 82 EB F7\n",
                tc29.getExpectedUid());

        TestCase tc30 = TestCaseRepository.getTestCase(30, "English");
        assertNotNull(tc30);
        assertEquals("Test_Case30", tc30.getTitle());
        assertEquals("Reversed All except 15693 & Caps Sync", tc30.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 20 02", "E0 00 00 91 03 2C 28 FF"),
                tc30.getEscapeCommands());
        assertEquals(
                "80 48 a9 ea 65 1e 04\n"
                        + "00 00 00 01\n"
                        + "05 0e 0b c3 10 04 01 01\n"
                        + "00 3c 0a 2a\n"
                        + "c5 17 22 00\n"
                        + "d0 02 0d 34 2e 0b 87 38\n"
                        + "ae 31 95 04 08 00 12 e0\n"
                        + "c9 d7 a9 84 50 01 04 e0\n"
                        + "0d 82 eb f7\n",
                tc30.getExpectedUid());

        TestCase tc31 = TestCaseRepository.getTestCase(31, "English");
        assertNotNull(tc31);
        assertEquals("Test_Case31", tc31.getTitle());
        assertEquals("Reversed 15693 Only & Caps Sync", tc31.getSubtitle());
        assertEquals(
                Arrays.asList("E0 00 00 90 02 30 04", "E0 00 00 91 03 2C 28 FF"),
                tc31.getEscapeCommands());
        assertEquals(
                "04 1E 65 EA A9 48 80\n"
                        + "01 00 00 00\n"
                        + "01 01 04 10 C3 0B 0E 05\n"
                        + "2A 0A 3C 00\n"
                        + "00 22 17 C5\n"
                        + "38 87 0B 2E 34 0D 02 D0\n"
                        + "E0 12 00 08 04 95 31 AE\n"
                        + "E0 04 01 50 84 A9 D7 C9\n"
                        + "F7 EB 82 0D\n",
                tc31.getExpectedUid());

        for (int testNo = 22; testNo <= 31; testNo++) {
            TestCase tc = TestCaseRepository.getTestCase(testNo, "English");
            assertNotNull(tc);
            for (String cmd : tc.getEscapeCommands()) {
                assertNotNull(Hex.toByteArray(cmd));
            }
        }
    }

    @Test
    public void testCase32Through45MatchSpecification() {
        String expectedInstruction = "Please put Mifare 7B UID card on top of the reader.";

        TestCase tc32 = TestCaseRepository.getTestCase(32, "English");
        assertNotNull(tc32);
        assertEquals(32, tc32.getTestNo());
        assertEquals("Test_Case32", tc32.getTitle());
        assertEquals("Customized Characters Test#001 - !@ #$ %^", tc32.getSubtitle());
        assertEquals(
                Arrays.asList(
                        "E0 00 00 90 02 30 00",
                        "E0 00 00 91 0F FE FE FE 02 20 20 21 02 22 20 23 02 1E 20 1F"),
                tc32.getEscapeCommands());
        assertEquals("!@04#$1E#$65#$EA#$A9#$48#$80%^", tc32.getExpectedUid());

        TestCase tc33 = TestCaseRepository.getTestCase(33, "English");
        assertNotNull(tc33);
        assertEquals("&*04()1E()65()EA()A9()48()80_+", tc33.getExpectedUid());

        TestCase tc34 = TestCaseRepository.getTestCase(34, "English");
        assertNotNull(tc34);
        assertEquals("{}04||1E||65||EA||A9||48||80:\"", tc34.getExpectedUid());

        TestCase tc35 = TestCaseRepository.getTestCase(35, "English");
        assertNotNull(tc35);
        assertEquals("~<04>?1E>?65>?EA>?A9>?48>?80 -", tc35.getExpectedUid());

        TestCase tc36 = TestCaseRepository.getTestCase(36, "English");
        assertNotNull(tc36);
        assertEquals("E0 00 00 90 02 20 00", tc36.getEscapeCommands().get(0));
        assertEquals("aB04cD1ecD65cDeacDa9cD48cD80eF", tc36.getExpectedUid());

        TestCase tc37 = TestCaseRepository.getTestCase(37, "English");
        assertNotNull(tc37);
        assertEquals(
                "E0 00 00 91 0F FE FE FE 00 0C 20 0D 00 0E 20 0F 00 0A 20 0B",
                tc37.getEscapeCommands().get(1));
        assertEquals("gH04iJ1eiJ65iJeaiJa9iJ48iJ80kL", tc37.getExpectedUid());

        TestCase tc38 = TestCaseRepository.getTestCase(38, "English");
        assertNotNull(tc38);
        assertEquals("Mn04Op1eOp65OpeaOpa9Op48Op80Qr", tc38.getExpectedUid());

        TestCase tc39 = TestCaseRepository.getTestCase(39, "English");
        assertNotNull(tc39);
        assertEquals("St04Uv1eUv65UveaUva9Uv48Uv80Wx", tc39.getExpectedUid());

        TestCase tc40 = TestCaseRepository.getTestCase(40, "English");
        assertNotNull(tc40);
        assertEquals("Yz04121e126512ea12a91248128034", tc40.getExpectedUid());

        TestCase tc41 = TestCaseRepository.getTestCase(41, "English");
        assertNotNull(tc41);
        assertEquals("5604781e786578ea78a97848788090", tc41.getExpectedUid());

        TestCase tc42 = TestCaseRepository.getTestCase(42, "English");
        assertNotNull(tc42);
        assertEquals("[]04\\\\1e\\\\65\\\\ea\\\\a9\\\\48\\\\80;'", tc42.getExpectedUid());

        TestCase tc43 = TestCaseRepository.getTestCase(43, "English");
        assertNotNull(tc43);
        assertEquals("`,04./1e./65./ea./a9./48./80A", tc43.getExpectedUid());

        TestCase tc44 = TestCaseRepository.getTestCase(44, "English");
        assertNotNull(tc44);
        assertEquals("\t-04  1e  65  ea  a9  48  80\t\n", tc44.getExpectedUid());

        TestCase tc45 = TestCaseRepository.getTestCase(45, "English");
        assertNotNull(tc45);
        assertEquals("0 1 6 e a 4 ", tc45.getExpectedUid());

        for (int testNo = 32; testNo <= 45; testNo++) {
            TestCase tc = TestCaseRepository.getTestCase(testNo, "English");
            assertNotNull(tc);
            assertEquals("Test_Case" + testNo, tc.getTitle());
            assertEquals(expectedInstruction, tc.getInstructions());
            assertEquals(2, tc.getEscapeCommands().size());
            for (String cmd : tc.getEscapeCommands()) {
                assertNotNull(Hex.toByteArray(cmd));
            }
        }
    }

    @Test
    public void testCase46MatchesSpecification() {
        TestCase tc46 = TestCaseRepository.getTestCase(46, "English");
        assertNotNull(tc46);
        assertEquals(46, tc46.getTestNo());
        assertEquals("Test_Case46", tc46.getTitle());
        assertEquals("Desfire RW1 Test", tc46.getSubtitle());
        assertEquals("Please put Desfire Card on top of the reader.", tc46.getInstructions());
        assertEquals(2, tc46.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc46.getEscapeCommands().get(0));
        assertEquals(506, cmd1.length);
        assertEquals("E0 00 00 94 01 01", tc46.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc46.getEscapeCommands().get(1)));
        assertEquals(
                "9000\n"
                        + "qwertyuiopasdfghjklzxcvbnm\n"
                        + "Aa\n"
                        + "!@#$%^&*()_+[]{}\\|;:'\",<.>/?`~-=\n"
                        + "0102030405060708090a\n"
                        + "010 009 008 007 006 005 004 003 002 001!!\n"
                        + "00217304205466536202\n"
                        + "\t01@02@03@04@05@06@07@08@09@0a@0b@0c@0d@0e@0f@10@90@00#$%^&*()\n"
                        + "-_=+[{]}0102030405060708090A0B0C0D0E0F10\n"
                        + "\\||;:\"00000000000000010Ab\n",
                tc46.getExpectedUid());
    }

    @Test
    public void testCase47MatchesSpecification() {
        TestCase tc47 = TestCaseRepository.getTestCase(47, "English");
        assertNotNull(tc47);
        assertEquals(47, tc47.getTestNo());
        assertEquals("Test_Case47", tc47.getTitle());
        assertEquals("Desfire RW2 Test", tc47.getSubtitle());
        assertEquals("Please put Desfire Card on top of the reader.", tc47.getInstructions());
        assertEquals(2, tc47.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc47.getEscapeCommands().get(0));
        assertEquals(334, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc47.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc47.getEscapeCommands().get(1)));
        assertEquals(
                "\"0A\t09\t08\t07\t06\t05\t04\t03\t02\t01~,<.>\n"
                        + "01_02_03_04_05_06_07_08_09_0A_0B_0C_0D_0E_0F_10g\n"
                        + " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~~\n"
                        + "~~}|{zyxwvutsrqponmlkjihgfedcba`_^]\\[ZYXWVUTSRQPONMLKJIHGFEDCBA@?>=<;:9876543210/.-,+*)('&%$#\"! -90-00\n",
                tc47.getExpectedUid());
    }

    @Test
    public void testCase48MatchesSpecification() {
        TestCase tc48 = TestCaseRepository.getTestCase(48, "English");
        assertNotNull(tc48);
        assertEquals(48, tc48.getTestNo());
        assertEquals("Test_Case48", tc48.getTitle());
        assertEquals("Desfire RW3 Test", tc48.getSubtitle());
        assertEquals("Please put Desfire Card on top of the reader.", tc48.getInstructions());
        assertEquals(2, tc48.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc48.getEscapeCommands().get(0));
        assertEquals(504, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc48.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc48.getEscapeCommands().get(1)));
        assertEquals(
                "abcdefghijkl20$21$22$23ABCDEFGHIJKL\n"
                        + "mnopqrstuvwxyz1220\\21\\22\\23MNOPQRSTUVWXYZ!@\n"
                        + "34567890\t -=[20 21 22 23#$%^&*()\t _+{\n"
                        + "`,./20212223\"~<>?",
                tc48.getExpectedUid());
    }

    @Test
    public void testCase49MatchesSpecification() {
        TestCase tc49 = TestCaseRepository.getTestCase(49, "English");
        assertNotNull(tc49);
        assertEquals(49, tc49.getTestNo());
        assertEquals("Test_Case49", tc49.getTitle());
        assertEquals("Desfire Offset Test", tc49.getSubtitle());
        assertEquals("Please put Desfire Card on top of the reader.", tc49.getInstructions());
        assertEquals(2, tc49.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc49.getEscapeCommands().get(0));
        assertEquals(468, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc49.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc49.getEscapeCommands().get(1)));

        StringBuilder expected = new StringBuilder();
        for (int b = 0x01; b <= 0xFE; b++) {
            expected.append(String.format("%02X", b));
        }
        expected.append("9000\n");
        for (int b = 0xAB; b <= 0xFE; b++) {
            expected.append(String.format("%02X", b));
        }
        expected.append("9000\n");
        for (int b = 0x56; b <= 0xFE; b++) {
            expected.append(String.format("%02X", b));
        }
        expected.append("9000\n");
        expected.append("FE9000\n");
        expected.append("abacadaeafb0b1b2b3b4\n");
        expected.append("180 179 178 177 176 175 174 173 172 171\n");
        expected.append("171 172 173 174 175 176 177 178 179 180\n");
        assertEquals(expected.toString(), tc49.getExpectedUid());
    }

    @Test
    public void testCase50MatchesSpecification() {
        TestCase tc50 = TestCaseRepository.getTestCase(50, "English");
        assertNotNull(tc50);
        assertEquals(50, tc50.getTestNo());
        assertEquals("Test_Case50", tc50.getTitle());
        assertEquals("Desfire DDDD Test", tc50.getSubtitle());
        assertEquals("Please put Desfire Card on top of the reader.", tc50.getInstructions());
        assertEquals(2, tc50.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc50.getEscapeCommands().get(0));
        assertEquals(236, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc50.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc50.getEscapeCommands().get(1)));
        assertEquals(
                "255 255 128 000 000 000 000 000 000 001\n"
                        + "9223372036854775809\n"
                        + "18446744073709551615\n"
                        + "\n",
                tc50.getExpectedUid());
    }

    @Test
    public void testCase51MatchesSpecification() {
        TestCase tc51 = TestCaseRepository.getTestCase(51, "English");
        assertNotNull(tc51);
        assertEquals(51, tc51.getTestNo());
        assertEquals("Test_Case51", tc51.getTitle());
        assertEquals("Suica Script Test", tc51.getSubtitle());
        assertEquals(
                "Please put Suica Card (Pattern use) on top of the reader.",
                tc51.getInstructions());
        assertEquals(2, tc51.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc51.getEscapeCommands().get(0));
        assertEquals(208, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc51.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc51.getEscapeCommands().get(1)));
        assertEquals(
                "c003009000\n"
                        + "C003009000\n"
                        + "000144000003192\n"
                        + "192003001100001\n"
                        + "c0\n03\n00\n90\n00\n92\n01\n00\n96\n02\n00\n00\n97\n14\n14\n01\n01\n01\n03\n10\n"
                        + "cf\n0b\n01\n04\n10\n0b\n4b\n42\n84\n85\nd0\nff\n00\n03\n90\n00\n"
                        + "00 90 00 03 c0\n",
                tc51.getExpectedUid());
    }

    @Test
    public void testCase52MatchesSpecification() {
        TestCase tc52 = TestCaseRepository.getTestCase(52, "English");
        assertNotNull(tc52);
        assertEquals(52, tc52.getTestNo());
        assertEquals("Test_Case52", tc52.getTitle());
        assertEquals("SLIX2 Script Test", tc52.getSubtitle());
        assertEquals("Please put SLIX2 on top of the reader.", tc52.getInstructions());
        assertEquals(2, tc52.getEscapeCommands().size());
        byte[] cmd1 = Hex.toByteArray(tc52.getEscapeCommands().get(0));
        assertEquals(495, cmd1.length);
        assertEquals("E0 00 00 94 01 00", tc52.getEscapeCommands().get(1));
        assertNotNull(Hex.toByteArray(tc52.getEscapeCommands().get(1)));

        String[] lines = tc52.getExpectedUid().split("\n", -1);
        assertEquals(5, lines.length);
        assertEquals("", lines[4]);
        String[] line1Bytes = lines[0].split(" ");
        String[] line2Bytes = lines[1].split(" ");
        assertEquals(160, line1Bytes.length);
        assertEquals(162, line2Bytes.length);
        for (int i = 0; i < 160; i++) {
            assertEquals(line1Bytes[159 - i].toLowerCase(), line2Bytes[i]);
        }
        assertEquals("90", line2Bytes[160]);
        assertEquals("00", line2Bytes[161]);
        assertEquals("55 aa 55 aa 00 01 02 03 00 00", lines[2]);
        assertEquals("00 00 03 02 01 00 aa 55 aa 55", lines[3]);
    }

    @Test
    public void unimplementedTestCaseReturnsNull() {
        assertNull(TestCaseRepository.getTestCase(53, "English"));
    }
}
