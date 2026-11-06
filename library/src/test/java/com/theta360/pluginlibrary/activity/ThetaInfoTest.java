package com.theta360.pluginlibrary.activity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.theta360.pluginlibrary.values.ThetaModel;
import org.junit.Test;

public class ThetaInfoTest {
    @Test
    public void compareVersion() {
        assertEquals(0, ThetaInfo.compareVersion("3.80.2", "3.80.2"));
        assertEquals(0, ThetaInfo.compareVersion("3.80", "3.80.0"));
        assertEquals(0, ThetaInfo.compareVersion("3.80.2-debug", "3.80.2"));
        assertTrue(ThetaInfo.compareVersion("3.80.3", "3.80.2") > 0);
        assertTrue(ThetaInfo.compareVersion("3.100.0", "3.80.2") > 0);
        assertTrue(ThetaInfo.compareVersion("4.0.0", "3.80.2") > 0);
        assertTrue(ThetaInfo.compareVersion("3.80.1", "3.80.2") < 0);
        assertTrue(ThetaInfo.compareVersion("3.70.2", "3.80.2") < 0);
        assertTrue(ThetaInfo.compareVersion("3.8.2", "3.80.2") < 0);
        assertTrue(ThetaInfo.compareVersion(".", "3.80.2") < 0);
        assertTrue(ThetaInfo.compareVersion(null, "3.80.2") < 0);
    }

    @Test
    public void isValidVersion() {
        assertTrue(ThetaInfo.isValidVersion("3.80.2"));
        assertTrue(ThetaInfo.isValidVersion("3.80.2-debug"));
        assertFalse(ThetaInfo.isValidVersion("."));
        assertFalse(ThetaInfo.isValidVersion(""));
        assertFalse(ThetaInfo.isValidVersion(null));
    }

    @Test
    public void isOsTimeZoneApplied() {
        assertTrue(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_Z1, "3.80.2"));
        assertTrue(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_Z1, "3.81.0"));
        assertFalse(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_Z1, "3.80.1"));
        assertFalse(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_Z1, "3.70.2"));
        assertFalse(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_Z1, "."));
        assertFalse(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_V, "3.106.1"));
        assertFalse(ThetaInfo.isOsTimeZoneApplied(ThetaModel.THETA_X, "3.80.2"));
    }
}
