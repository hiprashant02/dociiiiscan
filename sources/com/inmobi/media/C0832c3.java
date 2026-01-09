package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
/* renamed from: com.inmobi.media.c3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0832c3 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0832c3 f22299a;

    /* renamed from: b  reason: collision with root package name */
    public static LinkedList f22300b;

    /* renamed from: c  reason: collision with root package name */
    public static LinkedList f22301c;

    /* renamed from: d  reason: collision with root package name */
    public static SignalsConfig f22302d;

    /* renamed from: e  reason: collision with root package name */
    public static AdConfig f22303e;

    /* renamed from: f  reason: collision with root package name */
    public static byte[] f22304f;

    /* renamed from: g  reason: collision with root package name */
    public static String f22305g;

    static {
        SignalsConfig signalsConfig;
        AdConfig adConfig;
        List<String> j10;
        String S;
        AdConfig.ContextualDataConfig contextualData;
        C0832c3 c0832c3 = new C0832c3();
        f22299a = c0832c3;
        LinkedList linkedList = new LinkedList();
        f22300b = linkedList;
        Object clone = linkedList.clone();
        kotlin.jvm.internal.r.e(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        f22301c = (LinkedList) clone;
        C0817b3 c0817b3 = new C0817b3();
        C0802a3 c0802a3 = new C0802a3();
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("signals", Kb.b(), c0817b3);
        String str = null;
        if (a10 instanceof SignalsConfig) {
            signalsConfig = (SignalsConfig) a10;
        } else {
            signalsConfig = null;
        }
        f22302d = signalsConfig;
        Config a11 = I2.a("ads", Kb.b(), c0802a3);
        if (a11 instanceof AdConfig) {
            adConfig = (AdConfig) a11;
        } else {
            adConfig = null;
        }
        f22303e = adConfig;
        SignalsConfig signalsConfig2 = f22302d;
        if (signalsConfig2 != null) {
            str = signalsConfig2.getAK();
        }
        f22304f = AbstractC0803a4.a(str);
        AdConfig adConfig2 = f22303e;
        if (adConfig2 == null || (contextualData = adConfig2.getContextualData()) == null || (j10 = contextualData.getSkipFields()) == null) {
            j10 = yj.r.j();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C0847d3.f22362j);
        arrayList.removeAll(j10);
        S = yj.z.S(arrayList, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
        f22305g = S;
        c0832c3.b();
    }

    public static final void a() {
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        kotlin.jvm.internal.r.d("c3");
        long currentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = f22303e;
        int i10 = 0;
        long expiryTime = currentTimeMillis - (((adConfig == null || (contextualData3 = adConfig.getContextualData()) == null) ? 0 : contextualData3.getExpiryTime()) * 1000);
        AdConfig adConfig2 = f22303e;
        a(expiryTime, (adConfig2 == null || (contextualData2 = adConfig2.getContextualData()) == null) ? 0 : contextualData2.getMaxAdRecords());
        Object clone = f22300b.clone();
        kotlin.jvm.internal.r.e(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        f22301c = (LinkedList) clone;
        AdConfig adConfig3 = f22303e;
        if (adConfig3 != null && (contextualData = adConfig3.getContextualData()) != null) {
            i10 = contextualData.getMaxAdRecords();
        }
        kotlin.jvm.internal.r.d("c3");
        Y2 y22 = (Y2) Db.f21417d.getValue();
        y22.getClass();
        y22.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + i10 + ") foo);", null);
    }

    public static String c() {
        int i10;
        CharSequence U0;
        AdConfig.ContextualDataConfig contextualData;
        kotlin.jvm.internal.r.d("c3");
        if (f22305g.length() == 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        long currentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = f22303e;
        if (adConfig != null && (contextualData = adConfig.getContextualData()) != null) {
            i10 = contextualData.getExpiryTime();
        } else {
            i10 = 0;
        }
        long j10 = currentTimeMillis - (i10 * 1000);
        LinkedList linkedList = f22301c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((Z3) obj).f22189b >= j10) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            U0 = kotlin.text.x.U0(((Z3) it2.next()).f22188a);
            jSONArray.put(U0.toString());
        }
        String jSONArray2 = jSONArray.toString();
        kotlin.jvm.internal.r.f(jSONArray2, "toString(...)");
        return jSONArray2;
    }

    public static boolean d() {
        boolean z10;
        int i10;
        AdConfig.ContextualDataConfig contextualData;
        Context d10 = Kb.d();
        boolean z11 = true;
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6 a10 = AbstractC0850d6.a(d10, "c_data_store");
            kotlin.jvm.internal.r.g("isEnabled", b9.h.W);
            z10 = a10.f22432a.getBoolean("isEnabled", true);
        } else {
            z10 = true;
        }
        if (!z10) {
            kotlin.jvm.internal.r.d("c3");
            return false;
        }
        AdConfig adConfig = f22303e;
        if (adConfig != null && (contextualData = adConfig.getContextualData()) != null) {
            i10 = contextualData.getMaxAdRecords();
        } else {
            i10 = 1;
        }
        if (i10 <= 0) {
            z11 = false;
        }
        kotlin.jvm.internal.r.d("c3");
        return z11;
    }

    public final void b() {
        int i10;
        Context d10 = Kb.d();
        if (d10 != null) {
            kotlin.jvm.internal.r.d("c3");
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6 a10 = AbstractC0850d6.a(d10, "c_data_store");
            Context d11 = Kb.d();
            int i11 = 1;
            if (d11 != null) {
                C0865e6 a11 = AbstractC0850d6.a(d11, "c_data_store");
                kotlin.jvm.internal.r.g("akv", b9.h.W);
                i11 = a11.f22432a.getInt("akv", 1);
            }
            SignalsConfig signalsConfig = f22302d;
            if (signalsConfig == null || signalsConfig.getAKV() != i11) {
                kotlin.jvm.internal.r.d("c3");
                SignalsConfig signalsConfig2 = f22302d;
                if (signalsConfig2 != null) {
                    i10 = signalsConfig2.getAKV();
                } else {
                    i10 = i11;
                }
                C0865e6.a(a10, "akv", i10, false, 4, (Object) null);
                e();
            }
        }
    }

    public final void e() {
        synchronized (this) {
            kotlin.jvm.internal.r.d("c3");
            Y2 y22 = (Y2) Db.f21417d.getValue();
            y22.getClass();
            try {
                C1111v3.a(y22.f21921a, null, null);
            } catch (Exception unused) {
            }
            LinkedList linkedList = new LinkedList();
            f22300b = linkedList;
            Object clone = linkedList.clone();
            kotlin.jvm.internal.r.e(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            f22301c = (LinkedList) clone;
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public static void a(long j10, int i10) {
        kotlin.jvm.internal.r.d("c3");
        for (int size = f22300b.size(); size > i10; size--) {
            f22300b.remove();
        }
        kotlin.jvm.internal.r.d("c3");
        Iterator it2 = f22300b.iterator();
        kotlin.jvm.internal.r.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            kotlin.jvm.internal.r.f(next, "next(...)");
            if (((Z3) next).f22189b >= j10) {
                return;
            }
            it2.remove();
        }
    }
}
