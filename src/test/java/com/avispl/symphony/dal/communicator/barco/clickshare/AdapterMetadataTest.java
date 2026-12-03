/*
 * Copyright (c) 2026 AVI-SPL Inc. All Rights Reserved.
 */
package com.avispl.symphony.dal.communicator.barco.clickshare;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;

@Tag("unitTest")
class AdapterMetadataTest {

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
}
