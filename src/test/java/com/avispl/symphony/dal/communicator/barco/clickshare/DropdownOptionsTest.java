/*
 * Copyright (c) 2026 AVI-SPL Inc. All Rights Reserved.
 */
package com.avispl.symphony.dal.communicator.barco.clickshare;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

/**
 * Dropdown options against the ClickShare API reference R5900056/11.
 */
@Tag("unitTest")
class DropdownOptionsTest {

    @Test
    void timeoutsMatchManual() {
        Assertions.assertEquals(Arrays.asList("Infinite", "1", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55", "60"),
                BarcoClickShareProperties.TIMEOUTS);
    }

    @Test
    void cse800DisplayTimeoutsHaveNoOneMinute() {
        Assertions.assertFalse(BarcoClickShareProperties.CSE800_DISPLAY_TIMEOUTS.contains("1"));
        Assertions.assertEquals(BarcoClickShareProperties.TIMEOUTS.size() - 1, BarcoClickShareProperties.CSE800_DISPLAY_TIMEOUTS.size());
        Assertions.assertTrue(BarcoClickShareProperties.TIMEOUTS.containsAll(BarcoClickShareProperties.CSE800_DISPLAY_TIMEOUTS));
    }

    @Test
    void resolutionOptionsStartWithAuto() {
        Assertions.assertEquals(Arrays.asList("Auto", "1920x1080", "1280x720"),
                BarcoClickShareProperties.resolutionOptions("1920x1080,1280x720"));
    }

    @Test
    void resolutionOptionsDoNotRepeatAuto() {
        Assertions.assertEquals(Arrays.asList("Auto", "1920x1080"),
                BarcoClickShareProperties.resolutionOptions("Auto,1920x1080"));
    }

    @Test
    void resolutionOptionsWithoutSupportedResolutions() {
        Assertions.assertEquals(Arrays.asList("Auto"), BarcoClickShareProperties.resolutionOptions(""));
    }
}
