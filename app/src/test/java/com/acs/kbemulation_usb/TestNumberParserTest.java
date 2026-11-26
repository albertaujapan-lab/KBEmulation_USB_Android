package com.acs.kbemulation_usb;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

public class TestNumberParserTest {

    @Test
    public void getMaxTestNoRespectsLanguage() {
        assertEquals(45, TestNumberParser.getMaxTestNo("English"));
        assertEquals(31, TestNumberParser.getMaxTestNo("French"));
        assertEquals(31, TestNumberParser.getMaxTestNo("Lithuanian"));
        assertEquals(31, TestNumberParser.getMaxTestNo(null));
    }

    @Test
    public void parsesValidFormats() {
        assertEquals(
                Arrays.asList(1, 2, 3, 4, 5),
                TestNumberParser.parse("1-5", 45));
        assertEquals(
                Arrays.asList(1, 3, 5),
                TestNumberParser.parse("1,3,5", 45));
        assertEquals(
                Arrays.asList(1, 2, 3, 6, 7, 8),
                TestNumberParser.parse("1-3, 6-8", 45));
        assertEquals(
                Collections.singletonList(45),
                TestNumberParser.parse("45", 45));
        assertEquals(
                Collections.singletonList(31),
                TestNumberParser.parse("31", 31));
    }

    @Test
    public void rejectsInvalidFormatsAndOutOfRangeValues() {
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("   ", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("0-5", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("1-46", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("1-32", 31));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("5-3", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("1,2,", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("1-2-3", 45));
        assertThrows(IllegalArgumentException.class, () -> TestNumberParser.parse("1,a,3", 45));
    }

    @Test
    public void hexRoundTripWorks() {
        byte[] bytes = Hex.toByteArray("E0 00 00 21 01 07");
        assertArrayEquals(
                new byte[]{(byte) 0xE0, 0x00, 0x00, 0x21, 0x01, 0x07},
                bytes);
        assertEquals("E0 00 00 21 01 07", Hex.toHexString(bytes));
        assertEquals("E0 00 00", Hex.toHexString(bytes, 3));
    }
}
