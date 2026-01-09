package com.google.firebase.firestore.util;

import com.google.firebase.firestore.util.AsyncQueue;
import java.util.Date;
import xc.j;
/* compiled from: ExponentialBackoff.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a */
    private final AsyncQueue f19319a;

    /* renamed from: b */
    private final AsyncQueue.TimerId f19320b;

    /* renamed from: c */
    private final long f19321c;

    /* renamed from: d */
    private final double f19322d;

    /* renamed from: e */
    private final long f19323e;

    /* renamed from: f */
    private long f19324f;

    /* renamed from: g */
    private long f19325g;

    /* renamed from: h */
    private long f19326h = new Date().getTime();

    /* renamed from: i */
    private AsyncQueue.b f19327i;

    public c(AsyncQueue asyncQueue, AsyncQueue.TimerId timerId, long j10, double d10, long j11) {
        this.f19319a = asyncQueue;
        this.f19320b = timerId;
        this.f19321c = j10;
        this.f19322d = d10;
        this.f19323e = j11;
        this.f19324f = j11;
        f();
    }

    private long d() {
        return (long) ((Math.random() - 0.5d) * this.f19325g);
    }

    public /* synthetic */ void e(Runnable runnable) {
        this.f19326h = new Date().getTime();
        runnable.run();
    }

    public void b(Runnable runnable) {
        c();
        long d10 = this.f19325g + d();
        long max = Math.max(0L, new Date().getTime() - this.f19326h);
        long max2 = Math.max(0L, d10 - max);
        if (this.f19325g > 0) {
            Logger.a(getClass().getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", Long.valueOf(max2), Long.valueOf(this.f19325g), Long.valueOf(d10), Long.valueOf(max));
        }
        this.f19327i = this.f19319a.h(this.f19320b, max2, new j(this, runnable));
        long j10 = (long) (this.f19325g * this.f19322d);
        this.f19325g = j10;
        long j11 = this.f19321c;
        if (j10 < j11) {
            this.f19325g = j11;
        } else {
            long j12 = this.f19324f;
            if (j10 > j12) {
                this.f19325g = j12;
            }
        }
        this.f19324f = this.f19323e;
    }

    public void c() {
        AsyncQueue.b bVar = this.f19327i;
        if (bVar != null) {
            bVar.c();
            this.f19327i = null;
        }
    }

    public void f() {
        this.f19325g = 0L;
    }

    public void g() {
        this.f19325g = this.f19324f;
    }

    public void h(long j10) {
        this.f19324f = j10;
    }
}
