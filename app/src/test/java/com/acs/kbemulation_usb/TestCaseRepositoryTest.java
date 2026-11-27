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
    public void unimplementedTestCaseReturnsNull() {
        assertNull(TestCaseRepository.getTestCase(3, "English"));
    }
}
