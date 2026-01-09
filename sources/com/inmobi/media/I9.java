package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class I9 {

    /* renamed from: a  reason: collision with root package name */
    public static final I9 f21573a;

    /* renamed from: b  reason: collision with root package name */
    public static final I9 f21574b;

    /* renamed from: c  reason: collision with root package name */
    public static final I9 f21575c;

    /* renamed from: d  reason: collision with root package name */
    public static final I9 f21576d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ I9[] f21577e;

    static {
        I9 i92 = new I9("PORTRAIT", 0);
        f21573a = i92;
        I9 i93 = new I9("LANDSCAPE", 1);
        f21574b = i93;
        I9 i94 = new I9("REVERSE_PORTRAIT", 2);
        f21575c = i94;
        I9 i95 = new I9("REVERSE_LANDSCAPE", 3);
        f21576d = i95;
        I9[] i9Arr = {i92, i93, i94, i95};
        f21577e = i9Arr;
        dk.b.a(i9Arr);
    }

    public I9(String str, int i10) {
    }

    public static I9 valueOf(String str) {
        return (I9) Enum.valueOf(I9.class, str);
    }

    public static I9[] values() {
        return (I9[]) f21577e.clone();
    }
}
