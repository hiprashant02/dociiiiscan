package com.android.volley;
/* loaded from: classes.dex */
public class VolleyError extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final t2.d f8682a;

    /* renamed from: b  reason: collision with root package name */
    private long f8683b;

    public VolleyError() {
        this.f8682a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j10) {
        this.f8683b = j10;
    }

    public VolleyError(t2.d dVar) {
        this.f8682a = dVar;
    }

    public VolleyError(Throwable th2) {
        super(th2);
        this.f8682a = null;
    }
}
