package t3;

import android.os.SystemClock;
/* compiled from: LogTime.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final double f52815a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j10) {
        return (b() - j10) * f52815a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
