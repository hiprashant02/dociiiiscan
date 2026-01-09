package com.inmobi.media;

import java.io.File;
/* renamed from: com.inmobi.media.j  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0933j {

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ int f22589m = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f22590a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22591b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22592c;

    /* renamed from: d  reason: collision with root package name */
    public int f22593d;

    /* renamed from: e  reason: collision with root package name */
    public long f22594e;

    /* renamed from: f  reason: collision with root package name */
    public final long f22595f;

    /* renamed from: g  reason: collision with root package name */
    public final long f22596g;

    /* renamed from: h  reason: collision with root package name */
    public final long f22597h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22598i;

    /* renamed from: j  reason: collision with root package name */
    public String f22599j;

    /* renamed from: k  reason: collision with root package name */
    public long f22600k;

    /* renamed from: l  reason: collision with root package name */
    public byte f22601l;

    public C0933j(int i10, String url, String str, int i11, long j10, long j11, long j12, long j13) {
        kotlin.jvm.internal.r.g(url, "url");
        this.f22590a = i10;
        this.f22591b = url;
        this.f22592c = str;
        this.f22593d = i11;
        this.f22594e = j10;
        this.f22595f = j11;
        this.f22596g = j12;
        this.f22597h = j13;
    }

    public final void a(byte b10) {
        this.f22601l = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0933j)) {
            return false;
        }
        return kotlin.jvm.internal.r.b(this.f22591b, ((C0933j) obj).f22591b);
    }

    public final int hashCode() {
        return this.f22591b.hashCode();
    }

    public final String toString() {
        return "AdAsset{url='" + this.f22591b + "'}";
    }

    public final boolean a() {
        return AbstractC1152y2.a(this.f22592c) && new File(this.f22592c).exists();
    }
}
