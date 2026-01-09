package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class V9 {

    /* renamed from: b  reason: collision with root package name */
    public static final V9 f22024b;

    /* renamed from: c  reason: collision with root package name */
    public static final V9 f22025c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ V9[] f22026d;

    /* renamed from: a  reason: collision with root package name */
    public final int f22027a;

    static {
        V9 v92 = new V9(0, 0, "HIGHEST");
        f22024b = v92;
        V9 v93 = new V9(1, 1, "HIGH");
        V9 v94 = new V9(2, 2, "MEDIUM");
        f22025c = v94;
        V9[] v9Arr = {v92, v93, v94, new V9(3, 3, "LOW"), new V9(4, 4, "LOWEST")};
        f22026d = v9Arr;
        dk.b.a(v9Arr);
    }

    public V9(int i10, int i11, String str) {
        this.f22027a = i11;
    }

    public static V9 valueOf(String str) {
        return (V9) Enum.valueOf(V9.class, str);
    }

    public static V9[] values() {
        return (V9[]) f22026d.clone();
    }
}
