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
    public void unimplementedTestCaseReturnsNull() {
        assertNull(TestCaseRepository.getTestCase(11, "English"));
    }
}
