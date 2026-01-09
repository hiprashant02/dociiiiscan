package androidx.core.view;

import android.view.MotionEvent;
/* compiled from: MotionEventCompat.java */
/* loaded from: classes.dex */
public final class u0 {
    @Deprecated
    public static int a(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    public static boolean b(MotionEvent motionEvent, int i10) {
        if ((motionEvent.getSource() & i10) == i10) {
            return true;
        }
        return false;
    }
}
