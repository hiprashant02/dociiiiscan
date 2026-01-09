package com.apm.insight.j;

import android.os.Handler;
/* compiled from: BaseTask.java */
/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Handler f8992a;

    /* renamed from: b  reason: collision with root package name */
    private final long f8993b = 0;

    /* renamed from: c  reason: collision with root package name */
    private final long f8994c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Handler handler, long j10) {
        this.f8992a = handler;
        this.f8994c = j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f8992a.post(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long b() {
        return this.f8994c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(long j10) {
        if (j10 > 0) {
            this.f8992a.postDelayed(this, j10);
        } else {
            this.f8992a.post(this);
        }
    }
}
