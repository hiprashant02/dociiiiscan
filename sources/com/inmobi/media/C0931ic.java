package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.C0931ic;
import com.ironsource.ge;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.ic  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0931ic implements O9, Fa, J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0931ic f22580a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f22581b;

    /* renamed from: c  reason: collision with root package name */
    public static final List f22582c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f22583d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile TelemetryConfig f22584e;

    /* renamed from: f  reason: collision with root package name */
    public static C0893g4 f22585f;

    /* renamed from: g  reason: collision with root package name */
    public static volatile C1106uc f22586g;

    /* renamed from: h  reason: collision with root package name */
    public static final C0916hc f22587h;

    /* renamed from: i  reason: collision with root package name */
    public static C1051qc f22588i;

    static {
        List o10;
        List i02;
        C0931ic c0931ic = new C0931ic();
        f22580a = c0931ic;
        String simpleName = C0931ic.class.getSimpleName();
        kotlin.jvm.internal.r.f(simpleName, "getSimpleName(...)");
        f22581b = simpleName;
        o10 = yj.r.o("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "BillingClientNotCompatible");
        f22582c = o10;
        f22583d = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("telemetry", Kb.b(), c0931ic);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        f22584e = (TelemetryConfig) a10;
        TelemetryConfig telemetryConfig = f22584e;
        C0976lc c0976lc = new C0976lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor());
        i02 = yj.z.i0(o10);
        f22586g = new C1106uc(c0976lc, i02);
        f22587h = C0916hc.f22539a;
    }

    public static final void b(final String eventType, final Map keyValueMap, final EnumC0991mc telemetryEventType) {
        kotlin.jvm.internal.r.g(eventType, "eventType");
        kotlin.jvm.internal.r.g(keyValueMap, "keyValueMap");
        kotlin.jvm.internal.r.g(telemetryEventType, "telemetryEventType");
        Kb.a(new Runnable() { // from class: af.z5
            @Override // java.lang.Runnable
            public final void run() {
                C0931ic.c(eventType, keyValueMap, telemetryEventType);
            }
        });
    }

    public static final void c() {
        if (f22583d.getAndSet(true)) {
            return;
        }
        C0931ic c0931ic = f22580a;
        if (R1.a((R1) Db.e()) > 0) {
            c0931ic.b();
        }
        Kb.f().a(new int[]{2, 1, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 152, 151}, f22587h);
        f22588i = new C1051qc(f22584e);
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        List i02;
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof TelemetryConfig) {
            TelemetryConfig telemetryConfig = (TelemetryConfig) config;
            f22584e = telemetryConfig;
            C0976lc c0976lc = new C0976lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor());
            i02 = yj.z.i0(f22582c);
            f22586g = new C1106uc(c0976lc, i02);
            C1051qc c1051qc = f22588i;
            if (c1051qc != null) {
                kotlin.jvm.internal.r.g(telemetryConfig, "telemetryConfig");
                c1051qc.f22856a = telemetryConfig;
            }
        }
    }

    public final void b() {
        if (f22583d.get()) {
            C0848d4 eventConfig = f22584e.getEventConfig();
            eventConfig.f22382k = f22584e.getTelemetryUrl();
            C0893g4 c0893g4 = f22585f;
            if (c0893g4 == null) {
                f22585f = new C0893g4(Db.e(), this, eventConfig, this);
            } else {
                kotlin.jvm.internal.r.g(eventConfig, "eventConfig");
                c0893g4.f22483i = eventConfig;
            }
            C0893g4 c0893g42 = f22585f;
            if (c0893g42 != null) {
                C0848d4 c0848d4 = c0893g42.f22483i;
                if (c0893g42.f22480f.get() || c0848d4 == null) {
                    return;
                }
                c0893g42.a(c0848d4.f22374c, true);
            }
        }
    }

    public static final void c(String eventType, Map keyValueMap, EnumC0991mc telemetryEventType) {
        int a10;
        String str;
        kotlin.jvm.internal.r.g(eventType, "$eventType");
        kotlin.jvm.internal.r.g(keyValueMap, "$keyValueMap");
        kotlin.jvm.internal.r.g(telemetryEventType, "$telemetryEventType");
        Objects.toString(keyValueMap);
        try {
            if (f22586g == null) {
                return;
            }
            C0931ic c0931ic = f22580a;
            if (a(eventType, keyValueMap, telemetryEventType)) {
                return;
            }
            C1106uc c1106uc = f22586g;
            if (c1106uc == null) {
                kotlin.jvm.internal.r.x("mTelemetryValidator");
                c1106uc = null;
            }
            int a11 = c1106uc.a(telemetryEventType, eventType);
            if (a11 == 0) {
                a10 = lk.c.a((1 - f22584e.getSamplingFactor()) * 100);
                keyValueMap.put("samplingRate", Integer.valueOf(a10));
            } else if (a11 != 1) {
                return;
            } else {
                keyValueMap.put("samplingRate", 100);
            }
            int ordinal = telemetryEventType.ordinal();
            if (ordinal == 0) {
                str = ge.A1;
            } else if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            } else {
                str = "template";
            }
            C1036pc c1036pc = new C1036pc(eventType, null, str);
            keyValueMap.put("eventType", c1036pc.f21953a);
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.r.f(uuid, "toString(...)");
            keyValueMap.put("eventId", uuid);
            keyValueMap.put("isTemplateEvent", Boolean.valueOf(telemetryEventType == EnumC0991mc.f22737b));
            String payload = new JSONObject(keyValueMap).toString();
            kotlin.jvm.internal.r.f(payload, "toString(...)");
            kotlin.jvm.internal.r.g(payload, "payload");
            c1036pc.f21956d = payload;
            int a12 = (R1.a((R1) Db.e()) + 1) - f22584e.getMaxEventsToPersist();
            if (a12 > 0) {
                Db.e().a(a12);
                int a13 = AbstractC1006nc.a() + a12;
                if (a13 != -1) {
                    AbstractC1006nc.f22774b = a13;
                    C0865e6 c0865e6 = AbstractC1006nc.f22773a;
                    if (c0865e6 != null) {
                        C0865e6.a(c0865e6, "count", a13, false, 4, (Object) null);
                    }
                }
            }
            Db.e().a(c1036pc);
            c0931ic.b();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        if (r0.f22692f.contains(r5) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
        if (r7.f21477a.f22688b == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        if (r7.f21477a.f22689c == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
        if (r7.f21477a.f22690d == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.lang.String r5, java.util.Map r6, com.inmobi.media.EnumC0991mc r7) {
        /*
            com.inmobi.media.uc r0 = com.inmobi.media.C0931ic.f22586g
            if (r0 != 0) goto La
            java.lang.String r0 = "mTelemetryValidator"
            kotlin.jvm.internal.r.x(r0)
            r0 = 0
        La:
            r0.getClass()
            java.lang.String r1 = "telemetryEventType"
            kotlin.jvm.internal.r.g(r7, r1)
            java.lang.String r1 = "keyValueMap"
            kotlin.jvm.internal.r.g(r6, r1)
            java.lang.String r2 = "eventType"
            kotlin.jvm.internal.r.g(r5, r2)
            com.inmobi.media.lc r3 = r0.f23037a
            boolean r3 = r3.f22687a
            r4 = 1
            if (r3 != 0) goto L26
            goto L9f
        L26:
            int r7 = r7.ordinal()
            if (r7 == 0) goto L36
            if (r7 != r4) goto L30
            goto La1
        L30:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L36:
            com.inmobi.media.Eb r7 = r0.f23038b
            r7.getClass()
            kotlin.jvm.internal.r.g(r6, r1)
            kotlin.jvm.internal.r.g(r5, r2)
            com.inmobi.media.lc r0 = r7.f21477a
            boolean r1 = r0.f22691e
            if (r1 == 0) goto L50
            java.util.List r0 = r0.f22692f
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L50
            goto L9f
        L50:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto La1
            java.lang.String r0 = "AssetDownloaded"
            boolean r5 = kotlin.jvm.internal.r.b(r5, r0)
            if (r5 == 0) goto La1
            java.lang.String r5 = "assetType"
            boolean r0 = r6.containsKey(r5)
            if (r0 == 0) goto La1
            java.lang.Object r0 = r6.get(r5)
            java.lang.String r1 = "image"
            boolean r0 = kotlin.jvm.internal.r.b(r1, r0)
            if (r0 == 0) goto L79
            com.inmobi.media.lc r0 = r7.f21477a
            boolean r0 = r0.f22688b
            if (r0 != 0) goto L79
            goto L9f
        L79:
            java.lang.Object r0 = r6.get(r5)
            java.lang.String r1 = "gif"
            boolean r0 = kotlin.jvm.internal.r.b(r1, r0)
            if (r0 == 0) goto L8c
            com.inmobi.media.lc r0 = r7.f21477a
            boolean r0 = r0.f22689c
            if (r0 != 0) goto L8c
            goto L9f
        L8c:
            java.lang.Object r5 = r6.get(r5)
            java.lang.String r6 = "video"
            boolean r5 = kotlin.jvm.internal.r.b(r6, r5)
            if (r5 == 0) goto La1
            com.inmobi.media.lc r5 = r7.f21477a
            boolean r5 = r5.f22690d
            if (r5 != 0) goto La1
        L9f:
            r5 = 0
            goto La2
        La1:
            r5 = r4
        La2:
            r5 = r5 ^ r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0931ic.a(java.lang.String, java.util.Map, com.inmobi.media.mc):boolean");
    }

    @Override // com.inmobi.media.O9
    public final C0878f4 a() {
        int a10;
        List<C1036pc> k02;
        Map g10;
        String str;
        Map k10;
        CharSequence U0;
        HashMap i10;
        if (E3.f21428a.p() == 1) {
            a10 = f22584e.getWifiConfig().a();
        } else {
            a10 = f22584e.getMobileConfig().a();
        }
        k02 = yj.z.k0(Db.e().b(a10));
        g10 = yj.m0.g();
        if (!a("DatabaseMaxLimitReachedV2", g10, EnumC0991mc.f22736a) && k02.size() < a10 && AbstractC1006nc.a() > 0) {
            int a11 = AbstractC1006nc.a();
            C1036pc c1036pc = new C1036pc("DatabaseMaxLimitReachedV2", null, ge.A1);
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.r.f(uuid, "toString(...)");
            i10 = yj.m0.i(xj.u.a("eventId", uuid), xj.u.a("eventType", "DatabaseMaxLimitReachedV2"), xj.u.a("samplingRate", 100), xj.u.a("isTemplateEvent", Boolean.FALSE), xj.u.a("eventLostCount", Integer.valueOf(a11)));
            kotlin.jvm.internal.r.e(i10, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String payload = new JSONObject(i10).toString();
            kotlin.jvm.internal.r.f(payload, "toString(...)");
            kotlin.jvm.internal.r.g(payload, "payload");
            c1036pc.f21956d = payload;
            AbstractC1006nc.f22775c = Integer.valueOf(c1036pc.f21955c);
            k02.add(c1036pc);
        }
        if (!k02.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (C1036pc c1036pc2 : k02) {
                arrayList.add(Integer.valueOf(c1036pc2.f21955c));
            }
            try {
                String b10 = Kb.b();
                if (b10 == null) {
                    b10 = "";
                }
                k10 = yj.m0.k(xj.u.a("im-accid", b10), xj.u.a("version", "4.0.0"), xj.u.a("mk-version", Lb.a()), xj.u.a("u-appbid", C0830c1.f22293a), xj.u.a("tp", Lb.d()));
                String f10 = Lb.f();
                if (f10 != null) {
                    k10.put("tp-v", f10);
                }
                kotlin.jvm.internal.r.e(k10, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                JSONObject jSONObject = new JSONObject(k10);
                JSONArray jSONArray = new JSONArray();
                for (C1036pc c1036pc3 : k02) {
                    U0 = kotlin.text.x.U0(c1036pc3.a());
                    if (U0.toString().length() > 0) {
                        jSONArray.put(new JSONObject(c1036pc3.a()));
                    }
                }
                jSONObject.put("payload", jSONArray);
                str = jSONObject.toString();
            } catch (JSONException unused) {
                str = null;
            }
            if (str != null) {
                return new C0878f4(arrayList, str);
            }
        }
        return null;
    }
}
