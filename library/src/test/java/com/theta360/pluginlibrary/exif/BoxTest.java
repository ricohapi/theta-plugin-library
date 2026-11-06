package com.theta360.pluginlibrary.exif;

import static org.junit.Assert.assertNull;

import java.io.File;
import java.io.FileOutputStream;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class BoxTest {
    @Rule
    public TemporaryFolder mFolder = new TemporaryFolder();

    @Test
    public void processBoxReturnsNullWhenFileDoesNotExist() {
        File dir = new File(mFolder.getRoot(), "not_exist");
        assertNull(new Box().processBox(new File(dir, "a.mp4").getPath(),
                new File(dir, "a.wav").getPath()));
    }

    /** A malformed MP4 file must be reported as an error instead of throwing an exception. */
    @Test
    public void processBoxReturnsNullForMalformedMp4() throws Exception {
        CameraSettings.initialize();
        File mp4 = mFolder.newFile("broken.mp4");
        try (FileOutputStream out = new FileOutputStream(mp4)) {
            // Only a "ftyp" box: no moov/trak/tkhd (like a short recording that failed to finalize).
            out.write(new byte[]{0, 0, 0, 16, 'f', 't', 'y', 'p', 'i', 's', 'o', 'm', 0, 0, 0, 0});
        }
        assertNull(new Box().processBox(mp4.getPath(), new File(mFolder.getRoot(), "a.wav").getPath()));
    }
}
