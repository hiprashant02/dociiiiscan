package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class R3 {

    /* renamed from: a  reason: collision with root package name */
    public static final R3 f21922a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ R3[] f21923b;

    static {
        R3 r32 = new R3("URL", 0);
        f21922a = r32;
        R3[] r3Arr = {r32, new R3("HTML", 1)};
        f21923b = r3Arr;
        dk.b.a(r3Arr);
    }

    public R3(String str, int i10) {
    }

    public static R3 valueOf(String str) {
        return (R3) Enum.valueOf(R3.class, str);
    }

    public static R3[] values() {
        return (R3[]) f21923b.clone();
    }
}
