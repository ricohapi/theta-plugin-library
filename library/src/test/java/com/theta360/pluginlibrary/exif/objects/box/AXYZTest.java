package com.theta360.pluginlibrary.exif.objects.box;

import static org.junit.Assert.assertEquals;

import com.theta360.pluginlibrary.exif.CameraSettings;
import com.theta360.pluginlibrary.exif.GpsInfo;
import java.util.Locale;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class AXYZTest {
    private Locale mDefaultLocale;

    @Before
    public void setUp() {
        mDefaultLocale = Locale.getDefault();
    }

    @After
    public void tearDown() {
        Locale.setDefault(mDefaultLocale);
        CameraSettings.setGpsInfo(new GpsInfo());
    }

    private static String getAxyz(double lat, double lng, double altitude) {
        GpsInfo gpsInfo = new GpsInfo();
        gpsInfo.setLat(lat);
        gpsInfo.setLng(lng);
        gpsInfo.setAltitude(altitude);
        gpsInfo.setDatum(GpsInfo.DATUM);
        CameraSettings.setGpsInfo(gpsInfo);
        return new String(new AXYZ().getData());
    }

    /** The decimal separator must be "." regardless of the default locale. */
    @Test
    public void decimalSeparatorIsIndependentOfLocale() {
        for (Locale locale : new Locale[]{Locale.US, Locale.JAPAN, Locale.GERMANY, Locale.FRANCE}) {
            Locale.setDefault(locale);
            assertEquals(locale.toString(), "+35.6812+139.7671+40CRSWGS_84/",
                    getAxyz(35.6812, 139.7671, 40));
            assertEquals(locale.toString(), "-33.8568-070.6483-5CRSWGS_84/",
                    getAxyz(-33.8568, -70.6483, -5));
        }
    }
}
