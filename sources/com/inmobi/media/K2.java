package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.K2;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class K2 {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedHashMap f21604a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final xj.j f21605b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicBoolean f21606c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f21607d;

    /* renamed from: e  reason: collision with root package name */
    public static final ConcurrentHashMap f21608e;

    /* renamed from: f  reason: collision with root package name */
    public static final xj.j f21609f;

    static {
        xj.j a10;
        xj.j a11;
        a10 = xj.l.a(H2.f21533a);
        f21605b = a10;
        f21606c = new AtomicBoolean(false);
        f21607d = new AtomicBoolean(true);
        f21608e = new ConcurrentHashMap();
        a11 = xj.l.a(G2.f21511a);
        f21609f = a11;
        Kb.f().a(new int[]{2, 1}, D2.f21375a);
        Kb.a(new Runnable() { // from class: af.w0
            @Override // java.lang.Runnable
            public final void run() {
                K2.a();
            }
        });
    }

    public static final Config a(String str, String str2, J2 j22) {
        return I2.a(str, str2, j22);
    }

    public static final /* synthetic */ String b() {
        return "ConfigBootstrapHandler";
    }

    public static final /* synthetic */ String f() {
        return "K2";
    }

    public static final void g() {
        I2.a();
    }

    public static final void h() {
        if (f21606c.getAndSet(false)) {
            kotlin.jvm.internal.r.f(f(), "access$getTAG$cp(...)");
            ((E2) f21605b.getValue()).sendEmptyMessage(5);
        }
    }

    public static final void a() {
        I2.a();
    }
}
