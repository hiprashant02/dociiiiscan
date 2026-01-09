package com.inmobi.media;

import com.ironsource.b9;
/* renamed from: com.inmobi.media.n5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0999n5 {

    /* renamed from: a  reason: collision with root package name */
    public static final xj.j f22765a;

    /* renamed from: b  reason: collision with root package name */
    public static String f22766b;

    /* renamed from: c  reason: collision with root package name */
    public static final String f22767c;

    static {
        xj.j a10;
        a10 = xj.l.a(C0984m5.f22709a);
        f22765a = a10;
        String simpleName = AbstractC0999n5.class.getSimpleName();
        f22767c = simpleName;
        kotlin.jvm.internal.r.d(simpleName);
        C0865e6 c0865e6 = (C0865e6) a10.getValue();
        String str = null;
        if (c0865e6 != null) {
            kotlin.jvm.internal.r.g("cip", b9.h.W);
            str = c0865e6.f22432a.getString("cip", null);
        }
        f22766b = str;
    }

    public static void a() {
        f22766b = null;
        C0865e6 c0865e6 = (C0865e6) f22765a.getValue();
        if (c0865e6 != null) {
            c0865e6.a("cip");
        }
        kotlin.jvm.internal.r.d(f22767c);
    }
}
