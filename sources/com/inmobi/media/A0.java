package com.inmobi.media;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class A0 {

    /* renamed from: a  reason: collision with root package name */
    public final Q0 f21291a;

    /* renamed from: b  reason: collision with root package name */
    public final Q0 f21292b;

    /* renamed from: c  reason: collision with root package name */
    public final Y f21293c;

    /* renamed from: d  reason: collision with root package name */
    public final String f21294d;

    /* renamed from: e  reason: collision with root package name */
    public long f21295e;

    /* renamed from: f  reason: collision with root package name */
    public InterfaceC0879f5 f21296f;

    /* renamed from: g  reason: collision with root package name */
    public final C1164z0 f21297g;

    /* renamed from: h  reason: collision with root package name */
    public final C1150y0 f21298h;

    public A0(Q0 mAdStoreListener, Q0 mTelemetryListener, Y mAdPlacement) {
        kotlin.jvm.internal.r.g(mAdStoreListener, "mAdStoreListener");
        kotlin.jvm.internal.r.g(mTelemetryListener, "mTelemetryListener");
        kotlin.jvm.internal.r.g(mAdPlacement, "mAdPlacement");
        this.f21291a = mAdStoreListener;
        this.f21292b = mTelemetryListener;
        this.f21293c = mAdPlacement;
        this.f21294d = A0.class.getSimpleName();
        this.f21297g = new C1164z0(this);
        this.f21298h = new C1150y0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.inmobi.media.C1136x0 a(com.inmobi.media.S r6, java.lang.Integer r7) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A0.a(com.inmobi.media.S, java.lang.Integer):com.inmobi.media.x0");
    }

    public static String a() {
        String b10 = Kb.b();
        if (b10 != null) {
            JSONObject jSONObject = new JSONObject();
            LinkedHashMap linkedHashMap = K2.f21604a;
            jSONObject.put("root", I2.a("root", b10, null).getLastUpdateTimeStamp());
            jSONObject.put("ads", I2.a("ads", b10, null).getLastUpdateTimeStamp());
            jSONObject.put("telemetry", I2.a("telemetry", b10, null).getLastUpdateTimeStamp());
            jSONObject.put("crashReporting", I2.a("crashReporting", b10, null).getLastUpdateTimeStamp());
            jSONObject.put("signals", I2.a("signals", b10, null).getLastUpdateTimeStamp());
            return jSONObject.toString();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(4:2|3|(1:5)|6)|(1:8)(44:95|96|(1:98)|99|(1:101)|102|(1:104)|105|(1:107)|108|(1:110)|111|(1:113)|114|(1:116)|117|(1:119)|120|(1:122)|123|124|(1:126)|127|(1:129)|130|(1:132)|133|(1:135)|136|(1:138)|139|(1:141)|142|(1:144)|145|(1:147)|148|(1:150)|151|(1:155)|156|157|158|(4:160|(4:162|(2:167|(1:169)(7:170|(1:172)|173|174|(1:176)|177|(1:179)))|180|(0)(0))|181|(1:183))(16:184|185|(4:187|(2:192|(1:194)(15:195|(3:197|198|199)(1:203)|200|(1:202)|10|11|12|(1:14)(4:81|(1:83)|84|(1:86))|15|16|17|(1:19)|20|21|(5:23|(1:25)|26|(1:28)(1:63)|(2:30|(4:32|(1:34)|35|36)(3:38|(2:40|(4:42|(1:44)|45|46)(4:47|(1:49)|50|(1:52)))(1:54)|53))(6:55|(1:57)|58|59|60|61))(8:64|(1:66)|67|(1:69)|70|(1:72)|73|74)))|204|(0)(0))|205|(1:207)|10|11|12|(0)(0)|15|16|17|(0)|20|21|(0)(0)))|9|10|11|12|(0)(0)|15|16|17|(0)|20|21|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:1|2|3|(1:5)|6|(1:8)(44:95|96|(1:98)|99|(1:101)|102|(1:104)|105|(1:107)|108|(1:110)|111|(1:113)|114|(1:116)|117|(1:119)|120|(1:122)|123|124|(1:126)|127|(1:129)|130|(1:132)|133|(1:135)|136|(1:138)|139|(1:141)|142|(1:144)|145|(1:147)|148|(1:150)|151|(1:155)|156|157|158|(4:160|(4:162|(2:167|(1:169)(7:170|(1:172)|173|174|(1:176)|177|(1:179)))|180|(0)(0))|181|(1:183))(16:184|185|(4:187|(2:192|(1:194)(15:195|(3:197|198|199)(1:203)|200|(1:202)|10|11|12|(1:14)(4:81|(1:83)|84|(1:86))|15|16|17|(1:19)|20|21|(5:23|(1:25)|26|(1:28)(1:63)|(2:30|(4:32|(1:34)|35|36)(3:38|(2:40|(4:42|(1:44)|45|46)(4:47|(1:49)|50|(1:52)))(1:54)|53))(6:55|(1:57)|58|59|60|61))(8:64|(1:66)|67|(1:69)|70|(1:72)|73|74)))|204|(0)(0))|205|(1:207)|10|11|12|(0)(0)|15|16|17|(0)|20|21|(0)(0)))|9|10|11|12|(0)(0)|15|16|17|(0)|20|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x031a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x031b, code lost:
        r3 = r27.f21296f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x031d, code lost:
        if (r3 != null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x031f, code lost:
        r4 = r27.f21294d;
        kotlin.jvm.internal.r.f(r4, "TAG");
        ((com.inmobi.media.C0894g5) r3).a(r4, "error while setting server-side logging lever", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x032b, code lost:
        r0 = r27.f21296f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x032d, code lost:
        if (r0 != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x032f, code lost:
        ((com.inmobi.media.C0894g5) r0).a(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0458, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x045a, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x045b, code lost:
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x045d, code lost:
        r5 = r27.f21296f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x045f, code lost:
        if (r5 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0461, code lost:
        r6 = r27.f21294d;
        kotlin.jvm.internal.r.f(r6, "TAG");
        ((com.inmobi.media.C0894g5) r5).a(r6, "Error while parsing ad response.", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027d A[Catch: JSONException -> 0x0261, TryCatch #0 {JSONException -> 0x0261, blocks: (B:74:0x01c4, B:76:0x01d4, B:78:0x01da, B:85:0x01e9, B:87:0x01f4, B:88:0x0211, B:90:0x0215, B:91:0x0230, B:93:0x0234, B:94:0x0251, B:96:0x0255, B:99:0x0264, B:101:0x026a, B:103:0x0270, B:110:0x027d, B:112:0x0281), top: B:212:0x01c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e9 A[Catch: JSONException -> 0x031a, TryCatch #5 {JSONException -> 0x031a, blocks: (B:132:0x02e2, B:135:0x02e9, B:137:0x02fa, B:138:0x0310, B:140:0x0314), top: B:219:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x033c A[Catch: JSONException -> 0x045a, TryCatch #4 {JSONException -> 0x045a, blocks: (B:150:0x0338, B:152:0x033c, B:153:0x0348, B:155:0x0356, B:157:0x035a, B:158:0x0366, B:160:0x036e, B:164:0x039b, B:166:0x039f, B:167:0x03ab), top: B:217:0x0338 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0356 A[Catch: JSONException -> 0x045a, TryCatch #4 {JSONException -> 0x045a, blocks: (B:150:0x0338, B:152:0x033c, B:153:0x0348, B:155:0x0356, B:157:0x035a, B:158:0x0366, B:160:0x036e, B:164:0x039b, B:166:0x039f, B:167:0x03ab), top: B:217:0x0338 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d2 A[Catch: JSONException -> 0x0458, TryCatch #2 {JSONException -> 0x0458, blocks: (B:169:0x03b3, B:170:0x03d1, B:171:0x03d2, B:173:0x03d8, B:174:0x03ee, B:176:0x0431, B:177:0x0436, B:179:0x043e, B:180:0x0443, B:181:0x0457), top: B:214:0x0354 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e9 A[Catch: JSONException -> 0x0261, TryCatch #0 {JSONException -> 0x0261, blocks: (B:74:0x01c4, B:76:0x01d4, B:78:0x01da, B:85:0x01e9, B:87:0x01f4, B:88:0x0211, B:90:0x0215, B:91:0x0230, B:93:0x0234, B:94:0x0251, B:96:0x0255, B:99:0x0264, B:101:0x026a, B:103:0x0270, B:110:0x027d, B:112:0x0281), top: B:212:0x01c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.inmobi.media.C1136x0 a(org.json.JSONObject r28) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A0.a(org.json.JSONObject):com.inmobi.media.x0");
    }

    public final void a(Boolean bool) {
        Map<String, Object> k10;
        k10 = yj.m0.k(xj.u.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.f21295e)), xj.u.a("networkType", E3.q()), xj.u.a("plId", Long.valueOf(this.f21293c.l())));
        String m10 = this.f21293c.m();
        if (m10 != null) {
            k10.put("plType", m10);
        }
        if (bool != null) {
            k10.put("isRewarded", bool);
        }
        String b10 = this.f21293c.b();
        if (b10 != null) {
            k10.put("adType", b10);
        }
        this.f21292b.b("ServerFill", k10);
    }

    public final void a(Map payload) {
        kotlin.jvm.internal.r.g(payload, "payload");
        payload.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.f21295e));
        String b10 = this.f21293c.b();
        if (b10 != null) {
            payload.put("adType", b10);
        }
        payload.put("networkType", E3.q());
        payload.put("plId", Long.valueOf(this.f21293c.l()));
        String m10 = this.f21293c.m();
        if (m10 != null) {
            payload.put("plType", m10);
        }
        this.f21292b.b("ServerError", payload);
    }
}
