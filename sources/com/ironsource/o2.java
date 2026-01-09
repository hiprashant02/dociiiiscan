package com.ironsource;
/* loaded from: classes4.dex */
public class o2 {

    /* renamed from: e  reason: collision with root package name */
    public static final int f26451e = -1;

    /* renamed from: a  reason: collision with root package name */
    private final a f26452a;

    /* renamed from: b  reason: collision with root package name */
    private final long f26453b;

    /* renamed from: c  reason: collision with root package name */
    private final long f26454c;

    /* renamed from: d  reason: collision with root package name */
    private final long f26455d;

    /* loaded from: classes4.dex */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        MANUAL_WITH_LOAD_ON_SHOW,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public o2(a aVar, long j10, long j11, long j12) {
        this.f26452a = aVar;
        this.f26453b = j10;
        this.f26454c = j11;
        this.f26455d = j12;
    }

    public a a() {
        return this.f26452a;
    }

    public long b() {
        return this.f26455d;
    }

    public long c() {
        return this.f26454c;
    }

    public long d() {
        return this.f26453b;
    }

    public boolean e() {
        a aVar = this.f26452a;
        if (aVar != a.AUTOMATIC_LOAD_AFTER_CLOSE && aVar != a.AUTOMATIC_LOAD_WHILE_SHOW) {
            return false;
        }
        return true;
    }

    public boolean f() {
        a aVar = this.f26452a;
        if (aVar != a.MANUAL && aVar != a.MANUAL_WITH_AUTOMATIC_RELOAD && aVar != a.MANUAL_WITH_LOAD_ON_SHOW) {
            return false;
        }
        return true;
    }
}
