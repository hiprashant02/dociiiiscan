package com.lowagie.text.pdf;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import uj.e;
/* compiled from: LayoutProcessor.java */
/* loaded from: classes4.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<c, Object> f30127a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f30128b = false;

    /* renamed from: c  reason: collision with root package name */
    private static int f30129c = -1;

    public static boolean a() {
        return false;
    }

    public static boolean b(int i10) {
        int i11 = f30129c;
        if (i11 != -1 && (i11 & i10) == i10) {
            return true;
        }
        return false;
    }

    public static uj.e d(w0 w0Var, c cVar, float f10, String str) {
        return new e.a(0.0d, 0.0d);
    }

    public static boolean e(c cVar) {
        if (f30128b && f30127a.get(cVar) != null) {
            return true;
        }
        return false;
    }

    public static void c(c cVar, String str) {
    }
}
