package androidx.camera.camera2.internal;
/* compiled from: LensFacingUtil.java */
/* loaded from: classes.dex */
public class d4 {
    public static int a(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                return 1;
            }
            if (i10 == 2) {
                return 2;
            }
            throw new IllegalArgumentException("The given lens facing integer: " + i10 + " can not be recognized.");
        }
        return 0;
    }
}
