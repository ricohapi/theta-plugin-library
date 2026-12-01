package com.theta360.pluginlibrary.exif.utils;

import static org.junit.Assert.assertEquals;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.junit.Test;

public class DateTimeFormatsTest {
    private static void assertUtc(String input, String expectedDate, int hour, int minute, int second) {
        DateTime utc = DateTimeFormats.getUtcDateTime(input);
        assertEquals(input, DateTimeZone.UTC, utc.getZone());
        assertEquals(input, expectedDate, DateTimeFormats.getDate(utc));
        assertEquals(input, hour, utc.getHourOfDay());
        assertEquals(input, minute, utc.getMinuteOfHour());
        assertEquals(input, second, utc.getSecondOfMinute());
    }

    @Test
    public void getUtcDateTime() {
        assertUtc("2026:11:06 12:34:56+09:00", "2026:11:06", 3, 34, 56);
        assertUtc("2026:11:06 12:34:56+00:00", "2026:11:06", 12, 34, 56);
        // Date changes across midnight.
        assertUtc("2026:11:06 01:30:00+09:00", "2026:11:05", 16, 30, 0);
        assertUtc("2026:11:06 22:00:00-05:00", "2026:11:07", 3, 0, 0);
        assertUtc("2027:01:01 00:10:00+14:00", "2026:12:31", 10, 10, 0);
        // Fractional offsets.
        assertUtc("2026:11:06 12:00:00+05:45", "2026:11:06", 6, 15, 0);
        assertUtc("2026:11:06 12:00:00-09:30", "2026:11:06", 21, 30, 0);
    }
}
