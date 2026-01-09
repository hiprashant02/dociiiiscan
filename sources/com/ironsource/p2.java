package com.ironsource;
/* loaded from: classes4.dex */
public class p2 {

    /* renamed from: e  reason: collision with root package name */
    public static final int f26583e = -1;

    /* renamed from: a  reason: collision with root package name */
    private final a f26584a;

    /* renamed from: b  reason: collision with root package name */
    private final long f26585b;

    /* renamed from: c  reason: collision with root package name */
    private final long f26586c;

    /* renamed from: d  reason: collision with root package name */
    private final long f26587d;

    /* loaded from: classes4.dex */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public p2(a aVar, long j10, long j11, long j12) {
        this.f26584a = aVar;
        this.f26585b = j10;
        this.f26586c = j11;
        this.f26587d = j12;
    }

    public a a() {
        return this.f26584a;
    }

    public long b() {
        return this.f26587d;
    }

    public long c() {
        return this.f26586c;
    }

    public long d() {
        return this.f26585b;
    }

    public boolean e() {
        a aVar = this.f26584a;
        if (aVar != a.AUTOMATIC_LOAD_AFTER_CLOSE && aVar != a.AUTOMATIC_LOAD_WHILE_SHOW) {
            return false;
        }
        return true;
    }

    public boolean f() {
        a aVar = this.f26584a;
        if (aVar != a.MANUAL && aVar != a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            return false;
        }
        return true;
    }
}
