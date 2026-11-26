package com.acs.kbemulation_usb;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ReaderItemTest {

    @Test
    public void usesProductNameWhenAvailable() {
        ReaderItem item = new ReaderItem("/dev/bus/usb/001/002", "ACS ACR1252 Dual Reader");
        assertEquals("ACS ACR1252 Dual Reader", item.getDisplayName());
        assertEquals("ACS ACR1252 Dual Reader", item.toString());
        assertEquals("/dev/bus/usb/001/002", item.getDeviceName());
    }

    @Test
    public void fallsBackToDeviceNameWhenProductNameIsNullOrBlank() {
        ReaderItem nullProduct = new ReaderItem("/dev/bus/usb/001/003", null);
        assertEquals("/dev/bus/usb/001/003", nullProduct.getDisplayName());

        ReaderItem blankProduct = new ReaderItem("/dev/bus/usb/001/004", "   ");
        assertEquals("/dev/bus/usb/001/004", blankProduct.getDisplayName());
    }
}
