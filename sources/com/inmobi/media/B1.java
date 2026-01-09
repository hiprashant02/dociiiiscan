package com.inmobi.media;

import android.util.SparseArray;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class B1 {

    /* renamed from: b  reason: collision with root package name */
    public static final A1 f21315b;

    /* renamed from: c  reason: collision with root package name */
    public static final SparseArray f21316c;

    /* renamed from: d  reason: collision with root package name */
    public static final B1 f21317d;

    /* renamed from: e  reason: collision with root package name */
    public static final B1 f21318e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ B1[] f21319f;

    /* renamed from: a  reason: collision with root package name */
    public final int f21320a;

    static {
        B1[] values;
        B1 b12 = new B1(0, 0, "UNKNOWN");
        f21317d = b12;
        B1 b13 = new B1(1, 1, "PLAYING");
        f21318e = b13;
        B1[] b1Arr = {b12, b13, new B1(2, 2, "PAUSED"), new B1(3, 3, "COMPLETED")};
        f21319f = b1Arr;
        dk.b.a(b1Arr);
        f21315b = new A1();
        f21316c = new SparseArray();
        for (B1 b14 : values()) {
            f21316c.put(b14.f21320a, b14);
        }
    }

    public B1(int i10, int i11, String str) {
        this.f21320a = i11;
    }

    public static B1 valueOf(String str) {
        return (B1) Enum.valueOf(B1.class, str);
    }

    public static B1[] values() {
        return (B1[]) f21319f.clone();
    }
}
