package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class B6 {

    /* renamed from: a  reason: collision with root package name */
    public static final B6 f21327a;

    /* renamed from: b  reason: collision with root package name */
    public static final B6 f21328b;

    /* renamed from: c  reason: collision with root package name */
    public static final B6 f21329c;

    /* renamed from: d  reason: collision with root package name */
    public static final B6 f21330d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ B6[] f21331e;

    static {
        B6 b62 = new B6("INFO", 0);
        f21327a = b62;
        B6 b63 = new B6("DEBUG", 1);
        f21328b = b63;
        B6 b64 = new B6("ERROR", 2);
        f21329c = b64;
        B6 b65 = new B6("STATE", 3);
        f21330d = b65;
        B6[] b6Arr = {b62, b63, b64, b65};
        f21331e = b6Arr;
        dk.b.a(b6Arr);
    }

    public B6(String str, int i10) {
    }

    public static B6 valueOf(String str) {
        return (B6) Enum.valueOf(B6.class, str);
    }

    public static B6[] values() {
        return (B6[]) f21331e.clone();
    }
}
