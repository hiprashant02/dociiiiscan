package y1;

import android.os.Trace;
/* compiled from: TraceApi29Impl.java */
/* loaded from: classes.dex */
final class e {
    public static boolean a() {
        boolean isEnabled;
        isEnabled = Trace.isEnabled();
        return isEnabled;
    }

    public static void b(String str, int i10) {
        Trace.setCounter(str, i10);
    }
}
