package at.grabner.circleprogress;

import android.graphics.Color;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ColorUtils.java */
/* loaded from: classes.dex */
public class c {
    public static int a(int i10, int i11, float f10) {
        int b10 = b(Color.blue(i10), Color.blue(i11), f10);
        int[] iArr = {b(Color.red(i10), Color.red(i11), f10), b(Color.green(i10), Color.green(i11), f10), b10};
        return Color.argb((int) LoaderCallbackInterface.INIT_FAILED, iArr[0], iArr[1], b10);
    }

    private static int b(float f10, float f11, float f12) {
        return Math.round((f10 * f12) + (f11 * (1.0f - f12)));
    }
}
