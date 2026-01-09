package com.inmobi.media;

import android.content.Context;
import android.os.Process;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.ironsource.b9;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Pb {

    /* renamed from: d  reason: collision with root package name */
    public static String f21851d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f21852e;

    /* renamed from: f  reason: collision with root package name */
    public static long f21853f;

    /* renamed from: g  reason: collision with root package name */
    public static final List f21854g;

    /* renamed from: h  reason: collision with root package name */
    public static final SignalsConfig.SessionConfig f21855h;

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicBoolean f21856i;

    /* renamed from: j  reason: collision with root package name */
    public static final C0865e6 f21857j;

    /* renamed from: k  reason: collision with root package name */
    public static final C1109v1 f21858k;

    /* renamed from: l  reason: collision with root package name */
    public static final C1109v1 f21859l;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ pk.j[] f21849b = {kotlin.jvm.internal.g0.g(new kotlin.jvm.internal.b0(Pb.class, "sessionCnt", "getSessionCnt()I", 0)), kotlin.jvm.internal.g0.g(new kotlin.jvm.internal.b0(Pb.class, "userRetention", "getUserRetention()I", 0))};

    /* renamed from: a  reason: collision with root package name */
    public static final Pb f21848a = new Pb();

    /* renamed from: c  reason: collision with root package name */
    public static final String f21850c = Pb.class.getSimpleName();

    static {
        List o10;
        o10 = yj.r.o(0, 0, 0, 0);
        f21854g = o10;
        LinkedHashMap linkedHashMap = K2.f21604a;
        C0865e6 c0865e6 = null;
        f21855h = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getSessionConfig();
        f21856i = new AtomicBoolean(false);
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            c0865e6 = AbstractC0850d6.a(d10, "session_pref_file");
        }
        f21857j = c0865e6;
        f21858k = new C1109v1((Integer) (-1), (jk.a) Nb.f21769a, false, 12);
        f21859l = new C1109v1((Integer) (-1), (jk.a) Ob.f21793a, false, 12);
    }

    public static int a() {
        C0865e6 c0865e6 = f21857j;
        if (c0865e6 == null) {
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.r.g("u-ret", b9.h.W);
        return Integer.min((int) ((currentTimeMillis - c0865e6.f22432a.getLong("u-ret", currentTimeMillis)) / com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS), Integer.MAX_VALUE);
    }

    public static void c() {
        if (f21856i.getAndSet(true)) {
            return;
        }
        LinkedHashMap linkedHashMap = K2.f21604a;
        if (((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getIceConfig().isSessionEnabled()) {
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.r.f(uuid, "toString(...)");
            f21851d = uuid;
            String TAG = f21850c;
            kotlin.jvm.internal.r.f(TAG, "TAG");
        }
        f21853f = System.currentTimeMillis() - Process.getElapsedCpuTime();
        SignalsConfig.SessionConfig sessionConfig = f21855h;
        if (sessionConfig.getSigControlList().contains(5)) {
            C0865e6 c0865e6 = f21857j;
            if (c0865e6 != null) {
                kotlin.jvm.internal.r.g("cnt", b9.h.W);
                C0865e6.a(c0865e6, "cnt", Integer.min(c0865e6.f22432a.getInt("cnt", 0) + 1, Integer.MAX_VALUE), false, 4, (Object) null);
            }
            f21858k.a();
        }
        if (sessionConfig.getSigControlList().contains(6)) {
            C0865e6 c0865e62 = f21857j;
            if (c0865e62 != null) {
                kotlin.jvm.internal.r.g("u-ret", b9.h.W);
                if (!c0865e62.f22432a.contains("u-ret")) {
                    C0865e6.a(c0865e62, "u-ret", System.currentTimeMillis(), false, 4, (Object) null);
                }
            }
            f21859l.a();
        }
    }

    public final JSONObject b() {
        List<Number> k02;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SignalsConfig.SessionConfig sessionConfig = f21855h;
        if (sessionConfig.getSigControlList().contains(0)) {
            linkedHashMap.put("st", Long.valueOf(f21853f));
        }
        if (sessionConfig.getSigControlList().contains(5)) {
            C1109v1 c1109v1 = f21858k;
            pk.j[] jVarArr = f21849b;
            if (((Number) c1109v1.getValue(this, jVarArr[0])).intValue() != -1) {
                linkedHashMap.put("cnt", Integer.valueOf(((Number) c1109v1.getValue(this, jVarArr[0])).intValue()));
            }
        }
        if (sessionConfig.getSigControlList().contains(6)) {
            C1109v1 c1109v12 = f21859l;
            pk.j[] jVarArr2 = f21849b;
            if (((Number) c1109v12.getValue(this, jVarArr2[1])).intValue() != -1) {
                linkedHashMap.put("u-ret", Integer.valueOf(((Number) c1109v12.getValue(this, jVarArr2[1])).intValue()));
            }
        }
        k02 = yj.z.k0(f21854g);
        if (!sessionConfig.getSigControlList().contains(1)) {
            k02.set(0, -1);
        }
        if (!sessionConfig.getSigControlList().contains(2)) {
            k02.set(1, -1);
        }
        if (!sessionConfig.getSigControlList().contains(3)) {
            k02.set(2, -1);
        }
        if (!sessionConfig.getSigControlList().contains(4)) {
            k02.set(3, -1);
        }
        if (!(k02 instanceof Collection) || !k02.isEmpty()) {
            for (Number number : k02) {
                if (number.intValue() != -1) {
                    linkedHashMap.put("dep", k02);
                    break;
                }
            }
        }
        try {
            return new JSONObject(linkedHashMap);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static void a(String adtype, Boolean bool) {
        kotlin.jvm.internal.r.g(adtype, "adtype");
        if (kotlin.jvm.internal.r.b(adtype, "banner") && f21855h.getSigControlList().contains(1)) {
            List list = f21854g;
            list.set(0, Integer.valueOf(Integer.min(((Number) list.get(0)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (kotlin.jvm.internal.r.b(adtype, "int") && !kotlin.jvm.internal.r.b(bool, Boolean.TRUE) && f21855h.getSigControlList().contains(2)) {
            List list2 = f21854g;
            list2.set(1, Integer.valueOf(Integer.min(((Number) list2.get(1)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (kotlin.jvm.internal.r.b(adtype, "native") && f21855h.getSigControlList().contains(4)) {
            List list3 = f21854g;
            list3.set(3, Integer.valueOf(Integer.min(((Number) list3.get(3)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (kotlin.jvm.internal.r.b(bool, Boolean.TRUE) && f21855h.getSigControlList().contains(3)) {
            List list4 = f21854g;
            list4.set(2, Integer.valueOf(Integer.min(((Number) list4.get(2)).intValue() + 1, Integer.MAX_VALUE)));
        }
    }
}
