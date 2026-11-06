package com.theta360.pluginlibrary.activity;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build;

import com.theta360.pluginlibrary.values.ThetaModel;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class ThetaInfo {
    //private static final String PROP_A_PATH = "/param/adj/Prop_A.bin";
    private static final String RO_PRODUCT_VERSION = "ro.product.version";
    private static final String RO_SERIALNO = "ro.serialno";

    /**
     * The first THETA Z1 firmware version that applies the configured time zone to Android OS.
     * <p>
     * Older firmware keeps Android OS in UTC and holds the local wall-clock time as if it were UTC.
     * Firmware 3.80.2 and later sets the configured time zone to Android OS, so the system clock
     * represents the actual UTC time.
     */
    public static final String Z1_OS_TIME_ZONE_FIRMWARE_VERSION = "3.80.2";

    /**
     * Checks whether the time zone configured on the camera is applied to Android OS.
     *
     * @param context Context
     * @return true: THETA Z1 firmware 3.80.2 or later
     */
    public static boolean isOsTimeZoneApplied(Context context) {
        ThetaModel model = ThetaModel.getValue(getThetaModelName());
        return isOsTimeZoneApplied(model, getThetaFirmwareVersion(context));
    }

    /**
     * Checks whether the time zone configured on the camera is applied to Android OS.
     *
     * @param model           THETA model
     * @param firmwareVersion THETA firmware version (eg. "3.80.2")
     * @return true: THETA Z1 firmware 3.80.2 or later
     */
    public static boolean isOsTimeZoneApplied(ThetaModel model, String firmwareVersion) {
        return model == ThetaModel.THETA_Z1
                && compareVersion(firmwareVersion, Z1_OS_TIME_ZONE_FIRMWARE_VERSION) >= 0;
    }

    /**
     * Checks whether the version string can be compared (eg. "3.80.2", "3.80.2-debug").
     *
     * @param version version string
     * @return true: valid version string
     */
    public static boolean isValidVersion(String version) {
        return parseVersion(version) != null;
    }

    /**
     * Compares two version strings such as "3.80.2".
     * <p>
     * Non-numeric suffixes (eg. "-debug") are ignored and missing components are treated as 0.
     * A version string that cannot be parsed is treated as older than any valid version.
     *
     * @return negative: version1 &lt; version2, 0: equal, positive: version1 &gt; version2
     */
    public static int compareVersion(String version1, String version2) {
        int[] v1 = parseVersion(version1);
        int[] v2 = parseVersion(version2);
        if (v1 == null || v2 == null) {
            return (v1 == null ? 0 : 1) - (v2 == null ? 0 : 1);
        }
        int length = Math.max(v1.length, v2.length);
        for (int i = 0; i < length; i++) {
            int n1 = i < v1.length ? v1[i] : 0;
            int n2 = i < v2.length ? v2[i] : 0;
            if (n1 != n2) {
                return Integer.compare(n1, n2);
            }
        }
        return 0;
    }

    private static int[] parseVersion(String version) {
        if (version == null) {
            return null;
        }
        String[] components = version.trim().split("\\.");
        if (components.length == 0) {
            return null;
        }
        int[] numbers = new int[components.length];
        for (int i = 0; i < components.length; i++) {
            String component = components[i];
            int end = 0;
            while (end < component.length() && Character.isDigit(component.charAt(end))) {
                end++;
            }
            if (end == 0) {
                // The first component must be numeric. Ignore the rest after a non-numeric one.
                return (i == 0) ? null : Arrays.copyOf(numbers, i);
            }
            try {
                numbers[i] = Integer.parseInt(component.substring(0, end));
            } catch (NumberFormatException e) {
                return null;
            }
            if (end < component.length()) {
                // Ignore a suffix such as "-debug".
                return Arrays.copyOf(numbers, i + 1);
            }
        }
        return numbers;
    }

    /**
     * Get THETA model name
     *
     * @return THETA ModelName (eg. You can get the model name like "RICOH THETA *")
     */
    public static String getThetaModelName() {
        return Build.MODEL;
    }

    /**
     * Get the THETA firmwareversion
     *
     * @return THETA FirmwareVersion
     */
    public static String getThetaFirmwareVersion() {
        String version = getProp(RO_PRODUCT_VERSION);
        return version.substring(0,1)+"."+version.substring(1,3)+"."+version.substring(3,4);
    }
    public static String getThetaFirmwareVersion(Context context) {
        //THETA X
        if(!ThetaModel.isVCameraModel()) {
            return getThetaFirmwareVersion();
        }
        //THETA V/Z1
        try {
            PackageInfo packageInfo = context.getPackageManager()
                    .getPackageInfo(Constants.RECEPTOR, PackageManager.GET_META_DATA);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
        } catch (NameNotFoundException e) {
            e.printStackTrace();
        }

        return ".";
    }

    /**
     * Get the THETA SerialNumber
     *
     * @return THETA SerialNumber
     */
    public static long getThetaSerialNumber() {
        String serialno = getProp(RO_SERIALNO);
        return Long.parseLong(serialno.substring(serialno.length()-8));
        /*
        long serial = 0;
        try {
            File file = new File(PROP_A_PATH);
            if(file != null && file.exists()) {
                // int(符号付き）をlong(正の整数）へ変換する
                // 単純に(long)キャストすると 0x87654321 → 0xFFFFFFFF87654321になってしまう
                serial = readFile4byte(file, "cameraSerialNumber", 4) & 0x00000000FFFFFFFFL;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return serial;
        */
    }

    private static int readFile4byte(File adjFile, String member, int start) throws IOException {
        int result = 0;

        FileInputStream fin = new FileInputStream(adjFile);
        byte[] dates = new byte[120];
        fin.read(dates);
        fin.close();

        byte[] bytes = Arrays.copyOfRange(dates, start, start + 4);
        result = ByteBuffer.wrap(bytes).getInt();

        return result;
    }

    private static String getProp(String prop) {
        String value = ".";
        Process ifc = null;
        try {
            ifc = Runtime.getRuntime().exec(new String[] {"getprop", prop});
            BufferedReader bis = new BufferedReader(new InputStreamReader(ifc.getInputStream()), 1024);
            value = bis.readLine();
        } catch (IOException e) {
        } finally {
            if (ifc != null) {
                ifc.destroy();
            }
        }
        return value;
    }
}