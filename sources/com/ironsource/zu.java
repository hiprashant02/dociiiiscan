package com.ironsource;
/* loaded from: classes4.dex */
public class zu {

    /* renamed from: a  reason: collision with root package name */
    protected long f28699a;

    /* renamed from: b  reason: collision with root package name */
    protected long f28700b;

    /* renamed from: c  reason: collision with root package name */
    protected long f28701c;

    public long a() {
        return Math.max(0L, this.f28699a - System.currentTimeMillis());
    }

    public void b() {
        this.f28699a = 0L;
        this.f28700b = 0L;
        this.f28701c = 0L;
    }

    public void c(long j10) {
        this.f28700b = j10;
        this.f28701c = 0L;
    }

    public void a(long j10) {
        this.f28699a = System.currentTimeMillis() + j10;
    }

    public void b(long j10) {
        this.f28701c = j10;
        this.f28699a += j10 - this.f28700b;
    }
}
