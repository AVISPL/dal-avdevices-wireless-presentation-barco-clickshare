/*
 * Copyright (c) 2026 AVI-SPL Inc. All Rights Reserved.
 */
package com.avispl.symphony.dal.communicator.barco.clickshare;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Adapter metadata (SYM page 4185161742 "Adapter Metadata"). Filled from the adapter's own state, never from the device,
 * and reported in the AdapterMetadata group.
 */
final class AdapterMetadata {
    static final String GROUP = "AdapterMetadata#";
    static final String ADAPTER_VERSION = GROUP + "AdapterVersion";
    static final String ADAPTER_BUILD_DATE = GROUP + "AdapterBuildDate";
    static final String ADAPTER_UPTIME = GROUP + "AdapterUptime";
    static final String ADAPTER_UPTIME_MIN = GROUP + "AdapterUptime(min)";

    private static final String N_A = "N/A";

    private final long startedAt = System.currentTimeMillis();
    private final String version;
    private final String buildDate;

    AdapterMetadata() {
        Properties properties = new Properties();
        try (InputStream in = AdapterMetadata.class.getResourceAsStream("/version.properties")) {
            if (in != null) {
                properties.load(in);
            }
        } catch (Exception ignored) {
            // metadata falls back to N/A
        }
        version = valueOrNA(properties.getProperty("adapter.version"));
        buildDate = valueOrNA(properties.getProperty("adapter.build.date"));
    }

    /**
     * @return the minimal metadata set: version, build date, uptime and uptime in minutes
     */
    Map<String, String> statistics() {
        Map<String, String> stats = new HashMap<>();
        long uptimeMs = System.currentTimeMillis() - startedAt;
        stats.put(ADAPTER_VERSION, version);
        stats.put(ADAPTER_BUILD_DATE, buildDate);
        stats.put(ADAPTER_UPTIME, formatUptime(uptimeMs));
        stats.put(ADAPTER_UPTIME_MIN, String.valueOf(uptimeMs / 60_000));
        return stats;
    }

    /**
     * Uptime text format from the Adapter Metadata page: "48 d 11 hr 5 min 38 sec", zero leading units left out.
     */
    static String formatUptime(long millis) {
        long seconds = millis / 1000;
        long days = seconds / 86_400;
        long hours = seconds % 86_400 / 3_600;
        long minutes = seconds % 3_600 / 60;
        long secs = seconds % 60;
        StringBuilder text = new StringBuilder();
        if (days > 0) {
            text.append(days).append(" d ");
        }
        if (days > 0 || hours > 0) {
            text.append(hours).append(" hr ");
        }
        if (days > 0 || hours > 0 || minutes > 0) {
            text.append(minutes).append(" min ");
        }
        text.append(secs).append(" sec");
        return text.toString();
    }

    /** Unfiltered or empty values (e.g. running from the IDE without a Maven build) become N/A. */
    private static String valueOrNA(String value) {
        return value == null || value.isEmpty() || value.startsWith("${") ? N_A : value;
    }
}
