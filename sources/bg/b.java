package bg;

import android.util.Log;
/* compiled from: DurationHelper.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private long f7673a;

    public b() {
        this.f7673a = 0L;
        this.f7673a = System.currentTimeMillis();
    }

    public long a(String str) {
        long currentTimeMillis = System.currentTimeMillis() - this.f7673a;
        Log.e("DURATION", str + " : " + currentTimeMillis);
        return currentTimeMillis;
    }
}
