package jl;

import android.hardware.Camera;
import java.util.List;
/* compiled from: CameraUtils.java */
/* loaded from: classes5.dex */
public class d {
    public static Camera a(int i10) {
        Camera open;
        try {
            if (i10 == -1) {
                open = Camera.open();
            } else {
                open = Camera.open(i10);
            }
            return open;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(Camera camera) {
        List<String> supportedFlashModes;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getFlashMode() != null && (supportedFlashModes = parameters.getSupportedFlashModes()) != null && !supportedFlashModes.isEmpty() && (supportedFlashModes.size() != 1 || !supportedFlashModes.get(0).equals("off"))) {
                return true;
            }
        }
        return false;
    }
}
