package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.inmobi.media.Jc;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class Jc {

    /* renamed from: a  reason: collision with root package name */
    public static final Jc f21599a = new Jc();

    /* renamed from: b  reason: collision with root package name */
    public static T0 f21600b;

    public static void e() {
        boolean z10;
        boolean booleanValue;
        T0 t02;
        try {
            Context d10 = Kb.d();
            if (d10 != null) {
                T0 t03 = new T0();
                try {
                    kotlin.jvm.internal.g0.b(AdvertisingIdClient.class).e();
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(d10);
                        kotlin.jvm.internal.r.f(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                        t03.a(advertisingIdInfo.getId());
                        t03.a(advertisingIdInfo.isLimitAdTrackingEnabled());
                        f21600b = t03;
                        Boolean bool = AbstractC0839ca.f22338b;
                        if (bool != null) {
                            booleanValue = bool.booleanValue();
                        } else {
                            Context d11 = Kb.d();
                            z10 = false;
                            if (d11 != null) {
                                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                                C0865e6 a10 = AbstractC0850d6.a(d11, "user_info_store");
                                kotlin.jvm.internal.r.g("user_age_restricted", b9.h.W);
                                AbstractC0839ca.f22338b = Boolean.valueOf(a10.f22432a.getBoolean("user_age_restricted", false));
                            }
                            Boolean bool2 = AbstractC0839ca.f22338b;
                            if (bool2 != null) {
                                booleanValue = bool2.booleanValue();
                            }
                            if (z10 && (t02 = f21600b) != null) {
                                t02.a((String) null);
                            }
                            return;
                        }
                        z10 = booleanValue;
                        if (z10) {
                            t02.a((String) null);
                        }
                    } catch (Exception unused) {
                        kotlin.jvm.internal.r.f("Jc", "TAG");
                    }
                } catch (NoClassDefFoundError unused2) {
                }
            }
        } catch (Exception unused3) {
            kotlin.jvm.internal.r.f("Jc", "TAG");
        }
    }

    public static final void f() {
        e();
    }

    public final void a() {
        try {
            e();
            d();
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Jc", "TAG");
        }
    }

    public final T0 b() {
        return f21600b;
    }

    public final Boolean c() {
        T0 t02 = f21600b;
        if (t02 != null) {
            return t02.c();
        }
        return null;
    }

    public final void d() {
        String a10;
        try {
            T0 t02 = f21600b;
            if (t02 != null && (a10 = t02.a()) != null) {
                kotlin.jvm.internal.r.f("Jc", "TAG");
                I6.a((byte) 2, "Jc", "Publisher device Id is ".concat(a10));
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Jc", "TAG");
        }
    }

    public final void a(boolean z10) {
        T0 t02 = f21600b;
        if (t02 == null) {
            return;
        }
        if (z10) {
            t02.a((String) null);
        } else if (t02.a() == null) {
            Kb.a(new Runnable() { // from class: af.p0
                @Override // java.lang.Runnable
                public final void run() {
                    Jc.f();
                }
            });
        }
    }
}
