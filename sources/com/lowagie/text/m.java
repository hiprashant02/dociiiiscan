package com.lowagie.text;
/* compiled from: FontFactory.java */
/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static n f28956a = new n();

    /* renamed from: b  reason: collision with root package name */
    public static String f28957b = "Cp1252";

    /* renamed from: c  reason: collision with root package name */
    public static boolean f28958c = false;

    public static l a(String str, float f10, int i10, sj.a aVar) {
        return d(str, f28957b, f28958c, f10, i10, aVar);
    }

    public static l b(String str, String str2) {
        return d(str, str2, f28958c, -1.0f, -1, null);
    }

    public static l c(String str, String str2, boolean z10, float f10, int i10) {
        return d(str, str2, z10, f10, i10, null);
    }

    public static l d(String str, String str2, boolean z10, float f10, int i10, sj.a aVar) {
        return f28956a.a(str, str2, z10, f10, i10, aVar);
    }

    public static n e() {
        return f28956a;
    }

    public static boolean f(String str) {
        return f28956a.d(str);
    }

    public static void g(String str, String str2) {
        f28956a.f(str, str2);
    }
}
