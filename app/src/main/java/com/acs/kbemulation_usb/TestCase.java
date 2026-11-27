package com.acs.kbemulation_usb;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable definition of a keyboard-emulation test case.
 */
final class TestCase {

    private final int mTestNo;
    private final String mTitle;
    private final String mSubtitle;
    private final List<String> mEscapeCommands;
    private final String mInstructions;
    private final String mExpectedUid;

    TestCase(
            int testNo,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull List<String> escapeCommands,
            @NonNull String instructions,
            @NonNull String expectedUid) {
        mTestNo = testNo;
        mTitle = title;
        mSubtitle = subtitle;
        mEscapeCommands = Collections.unmodifiableList(new ArrayList<>(escapeCommands));
        mInstructions = instructions;
        mExpectedUid = expectedUid;
    }

    int getTestNo() {
        return mTestNo;
    }

    @NonNull
    String getTitle() {
        return mTitle;
    }

    @NonNull
    String getSubtitle() {
        return mSubtitle;
    }

    @NonNull
    List<String> getEscapeCommands() {
        return mEscapeCommands;
    }

    @NonNull
    String getInstructions() {
        return mInstructions;
    }

    @NonNull
    String getExpectedUid() {
        return mExpectedUid;
    }

    @NonNull
    String formatHeader() {
        return mTitle + "\n===========\n" + mSubtitle + "\n";
    }
}
