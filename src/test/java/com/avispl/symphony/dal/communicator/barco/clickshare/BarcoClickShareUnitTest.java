/*
 * Copyright (c) 2026 AVI-SPL Inc. All Rights Reserved.
 */
package com.avispl.symphony.dal.communicator.barco.clickshare;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;

/**
 * Unit tests of the Barco ClickShare adapter: no device, no network.
 * Values are checked against the ClickShare API reference R5900056/11 where it applies.
 */
@Tag("unitTest")
class BarcoClickShareUnitTest {

    // ---------- AdapterMetadata ----------

    @Test
    void reportsMinimalMetadataSet() {
        Map<String, String> stats = new AdapterMetadata().statistics();

        Assertions.assertEquals(4, stats.size());
        Assertions.assertTrue(stats.containsKey("AdapterMetadata#AdapterVersion"));
        Assertions.assertTrue(stats.containsKey("AdapterMetadata#AdapterBuildDate"));
        Assertions.assertTrue(stats.containsKey("AdapterMetadata#AdapterUptime"));
        Assertions.assertEquals("0", stats.get("AdapterMetadata#AdapterUptime(min)"));
        stats.values().forEach(value -> Assertions.assertFalse(value == null || value.isEmpty()));
    }

    @Test
    void formatsUptimeWithoutZeroLeadingUnits() {
        Assertions.assertEquals("0 sec", AdapterMetadata.formatUptime(0));
        Assertions.assertEquals("5 min 2 sec", AdapterMetadata.formatUptime((5 * 60 + 2) * 1000L));
        Assertions.assertEquals("48 d 11 hr 5 min 38 sec",
                AdapterMetadata.formatUptime(((48L * 86_400) + 11 * 3_600 + 5 * 60 + 38) * 1000L));
        Assertions.assertEquals("1 d 0 hr 0 min 7 sec", AdapterMetadata.formatUptime((86_400 + 7) * 1000L));
    }

    // ---------- Dropdown options ----------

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
