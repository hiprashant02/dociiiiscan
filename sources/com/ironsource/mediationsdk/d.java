package com.ironsource.mediationsdk;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.ironsource.b5;
import com.ironsource.bk;
import com.ironsource.br;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.f5;
import com.ironsource.ge;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.nk;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.of;
import com.ironsource.v4;
import com.ironsource.x2;
import com.ironsource.zb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class d {
    public static final boolean A = false;
    private static d B = new d();

    /* renamed from: c  reason: collision with root package name */
    public static final String f25425c = "auctionId";

    /* renamed from: d  reason: collision with root package name */
    public static final String f25426d = "armData";

    /* renamed from: e  reason: collision with root package name */
    public static final String f25427e = "larmData";

    /* renamed from: f  reason: collision with root package name */
    public static final String f25428f = "isAdUnitCapped";

    /* renamed from: g  reason: collision with root package name */
    public static final String f25429g = "settings";

    /* renamed from: h  reason: collision with root package name */
    public static final String f25430h = "waterfall";

    /* renamed from: i  reason: collision with root package name */
    public static final String f25431i = "genericParams";

    /* renamed from: j  reason: collision with root package name */
    public static final String f25432j = "configurations";

    /* renamed from: k  reason: collision with root package name */
    public static final String f25433k = "instances";

    /* renamed from: l  reason: collision with root package name */
    public static final String f25434l = "${AUCTION_LOSS}";

    /* renamed from: m  reason: collision with root package name */
    public static final String f25435m = "${AUCTION_MBR}";

    /* renamed from: n  reason: collision with root package name */
    public static final String f25436n = "${AUCTION_PRICE}";

    /* renamed from: o  reason: collision with root package name */
    public static final String f25437o = "${DYNAMIC_DEMAND_SOURCE}";

    /* renamed from: p  reason: collision with root package name */
    public static final String f25438p = "${INSTANCE}";

    /* renamed from: q  reason: collision with root package name */
    public static final String f25439q = "${INSTANCE_TYPE}";

    /* renamed from: r  reason: collision with root package name */
    public static final String f25440r = "${PLACEMENT_NAME}";

    /* renamed from: s  reason: collision with root package name */
    private static final String f25441s = "adMarkup";

    /* renamed from: t  reason: collision with root package name */
    private static final String f25442t = "dynamicDemandSource";

    /* renamed from: u  reason: collision with root package name */
    private static final String f25443u = "params";

    /* renamed from: v  reason: collision with root package name */
    public static final String f25444v = "dlpl";

    /* renamed from: w  reason: collision with root package name */
    public static final String f25445w = "adUnit";

    /* renamed from: x  reason: collision with root package name */
    public static final String f25446x = "parallelLoad";

    /* renamed from: y  reason: collision with root package name */
    public static final String f25447y = "bidderExclusive";

    /* renamed from: z  reason: collision with root package name */
    public static final String f25448z = "showPriorityEnabled";

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f25449a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final of f25450b = nm.S().f();

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f25451a;

        /* renamed from: b  reason: collision with root package name */
        private List<m5> f25452b;

        /* renamed from: c  reason: collision with root package name */
        private m5 f25453c;

        /* renamed from: d  reason: collision with root package name */
        private JSONObject f25454d;

        /* renamed from: e  reason: collision with root package name */
        private JSONObject f25455e;

        /* renamed from: f  reason: collision with root package name */
        private int f25456f;

        /* renamed from: g  reason: collision with root package name */
        private String f25457g;

        /* renamed from: h  reason: collision with root package name */
        private v4 f25458h;

        public a(String str) {
            this.f25451a = str;
        }

        public JSONObject b() {
            return this.f25455e;
        }

        public int c() {
            return this.f25456f;
        }

        public String d() {
            return this.f25457g;
        }

        public m5 e() {
            return this.f25453c;
        }

        public JSONObject f() {
            return this.f25454d;
        }

        public v4 g() {
            return this.f25458h;
        }

        public List<m5> h() {
            return this.f25452b;
        }

        public com.ironsource.mediationsdk.demandOnly.p a(String str) {
            v4 v4Var = this.f25458h;
            return v4Var != null ? v4Var.a(str) : new p.b();
        }

        public String a() {
            return this.f25451a;
        }
    }

    /* loaded from: classes4.dex */
    static class b implements Runnable {

        /* renamed from: d  reason: collision with root package name */
        private static final int f25459d = 15000;

        /* renamed from: a  reason: collision with root package name */
        private String f25460a;

        /* renamed from: b  reason: collision with root package name */
        private String f25461b;

        /* renamed from: c  reason: collision with root package name */
        private String f25462c;

        public b(String str, String str2, String str3) {
            this.f25460a = str;
            this.f25461b = str2;
            this.f25462c = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r9.f25460a
                r0.append(r1)
                java.lang.String r1 = ";"
                r0.append(r1)
                java.lang.String r2 = r9.f25461b
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r9.f25462c
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L90
                java.lang.String r3 = r9.f25462c     // Catch: java.lang.Exception -> L90
                r2.<init>(r3)     // Catch: java.lang.Exception -> L90
                java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Exception -> L90
                java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Exception -> L90
                java.lang.String r3 = "GET"
                r2.setRequestMethod(r3)     // Catch: java.lang.Exception -> L90
                r3 = 15000(0x3a98, float:2.102E-41)
                r2.setReadTimeout(r3)     // Catch: java.lang.Exception -> L90
                r2.setConnectTimeout(r3)     // Catch: java.lang.Exception -> L90
                r2.connect()     // Catch: java.lang.Exception -> L90
                int r3 = r2.getResponseCode()     // Catch: java.lang.Exception -> L90
                java.lang.String r4 = r2.getResponseMessage()     // Catch: java.lang.Exception -> L90
                r2.disconnect()     // Catch: java.lang.Exception -> L90
                r2 = 200(0xc8, float:2.8E-43)
                r5 = 1
                if (r3 == r2) goto L54
                r2 = 204(0xcc, float:2.86E-43)
                if (r3 != r2) goto L52
                goto L54
            L52:
                r2 = 0
                goto L55
            L54:
                r2 = r5
            L55:
                org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L90
                r6.<init>()     // Catch: java.lang.Exception -> L90
                java.lang.String r7 = "provider"
                java.lang.String r8 = "Mediation"
                org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Exception -> L90
                java.lang.String r7 = "programmatic"
                org.json.JSONObject r5 = r6.put(r7, r5)     // Catch: java.lang.Exception -> L90
                java.lang.String r6 = "ext1"
                org.json.JSONObject r5 = r5.put(r6, r0)     // Catch: java.lang.Exception -> L90
                java.lang.String r6 = "errorCode"
                org.json.JSONObject r3 = r5.put(r6, r3)     // Catch: java.lang.Exception -> L90
                java.lang.String r5 = "reason"
                org.json.JSONObject r3 = r3.put(r5, r4)     // Catch: java.lang.Exception -> L90
                if (r2 == 0) goto L80
                r2 = 81325(0x13dad, float:1.1396E-40)
                goto L83
            L80:
                r2 = 81320(0x13da8, float:1.13954E-40)
            L83:
                com.ironsource.zb r4 = new com.ironsource.zb     // Catch: java.lang.Exception -> L90
                r4.<init>(r2, r3)     // Catch: java.lang.Exception -> L90
                com.ironsource.br r2 = com.ironsource.br.i()     // Catch: java.lang.Exception -> L90
                r2.a(r4)     // Catch: java.lang.Exception -> L90
                goto Lb8
            L90:
                r2 = move-exception
                com.ironsource.o9 r3 = com.ironsource.o9.d()
                r3.a(r2)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Send auction url failed with params - "
                r3.append(r4)
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = r2.getMessage()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                r1.error(r0)
            Lb8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.d.b.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum c {
        NOT_SECURE,
        SECURE
    }

    public static d b() {
        return B;
    }

    public a a(JSONObject jSONObject) {
        String optString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(optString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(optString);
        if (jSONObject.has("settings")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
            aVar.f25453c = new m5(jSONObject2);
            r3 = jSONObject2.has(f25426d) ? jSONObject2.optJSONObject(f25426d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f25454d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has("configurations")) {
                aVar.f25455e = jSONObject2.optJSONObject("configurations");
            }
            if (jSONObject2.has(f25433k)) {
                aVar.f25458h = new v4.a(jSONObject2.optJSONObject(f25433k));
            }
        }
        aVar.f25452b = new ArrayList();
        if (jSONObject.has(f25430h)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f25430h);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                m5 m5Var = new m5(jSONArray.getJSONObject(i10), i10, r3);
                if (!m5Var.m()) {
                    aVar.f25456f = 1002;
                    aVar.f25457g = "waterfall " + i10;
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("AuctionResponseItem " + i10 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f25452b.add(m5Var);
            }
        }
        return aVar;
    }

    public String c(String str) {
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str) || !nk.a(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject2);
            if (!jSONObject2.has("dynamicDemandSource")) {
                return "";
            }
            str2 = jSONObject2.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + str2);
            return str2;
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("exception " + e10.getMessage());
            return str2;
        }
    }

    private c a() {
        c cVar = c.SECURE;
        if (Build.VERSION.SDK_INT < 28) {
            if (!((ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & 134217728) != 0)) {
                return cVar;
            }
        } else if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
            return cVar;
        }
        return c.NOT_SECURE;
    }

    public Map<String, String> b(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        hashMap.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception " + e10.getMessage());
        }
        return hashMap;
    }

    public String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception " + e10.getMessage());
            return str;
        }
    }

    public String a(String str, int i10, m5 m5Var, String str2, String str3, String str4) {
        String i11 = m5Var.i();
        return a(str, m5Var.c(), i10, b().c(m5Var.k()), i11, b().a(i11, str2), str3, str4);
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double parseDouble = Double.parseDouble(str);
        double parseDouble2 = Double.parseDouble(str2);
        return parseDouble2 == 0.0d ? "" : String.valueOf(Math.round((parseDouble / parseDouble2) * 1000.0d) / 1000.0d);
    }

    public String a(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f25436n, str4).replace(f25434l, str6).replace(f25435m, str5).replace(f25438p, str2).replace(f25439q, Integer.toString(i10)).replace(f25437o, str3).replace(f25440r, str7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject a(i iVar) {
        boolean z10;
        boolean z11;
        ISBannerSize iSBannerSize;
        IronSource.AD_UNIT c10 = iVar.c();
        boolean s10 = iVar.s();
        Map<String, Object> g10 = iVar.g();
        List<String> k10 = iVar.k();
        h e10 = iVar.e();
        int n10 = iVar.n();
        ISBannerSize f10 = iVar.f();
        IronSourceSegment m10 = iVar.m();
        boolean o10 = iVar.o();
        boolean p10 = iVar.p();
        ArrayList<f5> j10 = iVar.j();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it2 = g10.keySet().iterator();
        while (true) {
            z10 = o10;
            z11 = s10;
            String str = "";
            iSBannerSize = f10;
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            Iterator<String> it3 = it2;
            JSONObject jSONObject3 = new JSONObject();
            IronSourceSegment ironSourceSegment = m10;
            jSONObject3.put(ge.f24563v0, 2);
            jSONObject3.put(ge.f24536m0, new JSONObject((Map) g10.get(next)));
            if (e10 != null) {
                str = e10.a(next);
            }
            jSONObject3.put(ge.f24572y0, str);
            jSONObject3.put("ts", p10 ? 1 : 0);
            jSONObject2.put(next, jSONObject3);
            o10 = z10;
            s10 = z11;
            f10 = iSBannerSize;
            it2 = it3;
            m10 = ironSourceSegment;
        }
        IronSourceSegment ironSourceSegment2 = m10;
        int i10 = 2;
        for (String str2 : k10) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(ge.f24563v0, 1);
            jSONObject4.put(ge.f24572y0, e10 != null ? e10.a(str2) : "");
            jSONObject2.put(str2, jSONObject4);
        }
        Iterator<f5> it4 = j10.iterator();
        while (it4.hasNext()) {
            f5 next2 = it4.next();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(ge.f24563v0, next2.e() ? i10 : 1);
            Map<String, Object> f11 = next2.f();
            if (!f11.isEmpty()) {
                jSONObject5.put(ge.f24536m0, new JSONObject(f11));
            }
            jSONObject5.put(ge.f24572y0, e10 != null ? e10.a(next2.g()) : "");
            jSONObject5.put("ts", p10 ? 1 : 0);
            if (!next2.h().isEmpty()) {
                jSONObject5.put(f25444v, next2.h());
            }
            jSONObject2.put(next2.g(), jSONObject5);
            i10 = 2;
        }
        jSONObject.put(ge.f24560u0, jSONObject2);
        if (iVar.u()) {
            jSONObject.put(ge.f24561u1, 1);
        }
        if (iVar.r()) {
            jSONObject.put(ge.f24558t1, 1);
        }
        new bk().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject a10 = new b5(x2.a(c10)).a();
        a(a10, false);
        a10.put(ge.f24566w0, n10);
        a10.put(ge.f24569x0, a().ordinal());
        if (ironSourceSegment2 != null) {
            a10.put(ge.f24519g1, ironSourceSegment2.toJson());
        }
        jSONObject.put(ge.f24551r0, a10);
        if (iSBannerSize != null) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(ge.f24542o0, iSBannerSize.getDescription());
            jSONObject6.put(ge.f24548q0, iSBannerSize.getWidth());
            jSONObject6.put(ge.f24545p0, iSBannerSize.getHeight());
            jSONObject.put(ge.f24539n0, jSONObject6);
        }
        jSONObject.put(ge.f24524i0, c10.toString());
        if (iVar.b() != null) {
            jSONObject.put("adf", iVar.b());
        }
        if (iVar.d() != null) {
            jSONObject.put("mediationAdUnitId", iVar.d());
        }
        if (iVar.t() != null) {
            jSONObject.put(ge.f24533l0, iVar.t());
        }
        jSONObject.put(ge.f24554s0, !z11);
        Object remove = a10.remove(ge.f24549q1);
        if (remove != null) {
            jSONObject.put(ge.f24549q1, remove);
        }
        if (z10) {
            jSONObject.put(ge.f24543o1, 1);
        }
        return jSONObject;
    }

    public void a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    public void a(JSONObject jSONObject, boolean z10) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(ge.f24525i1)) || !this.f25449a.compareAndSet(false, true)) {
            return;
        }
        br.i().a(new zb(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.getMediationAdditionalData(z10, true, -1)));
    }
}
