package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.cg;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.s8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ms {
    protected static final boolean A = false;
    protected static final String A0 = "sharedManagersThread";
    protected static final String A1 = "spId";
    protected static final int B = 60;
    protected static final String B0 = "parallelLoad";
    protected static final String B1 = "mpis";
    protected static final int C = 10000;
    protected static final String C0 = "bidderExclusive";
    protected static final String C1 = "auction";
    protected static final int D = 10000;
    protected static final String D0 = "adapterTimeOutInSeconds";
    protected static final String D1 = "auctionData";
    protected static final int E = -1;
    protected static final String E0 = "atim";
    protected static final String E1 = "auctioneerURL";
    protected static final int F = 5000;
    protected static final String F0 = "bannerInterval";
    protected static final String F1 = "extAuctioneerURL";
    protected static final int G = 3;
    protected static final String G0 = "isOneFlow";
    protected static final String G1 = "objectPerWaterfall";
    protected static final int H = 3;
    protected static final String H0 = "expiredDurationInMinutes";
    protected static final String H1 = "minTimeBeforeFirstAuction";
    protected static final int I = 3;
    protected static final String I0 = "server";
    protected static final String I1 = "timeToWaitBeforeAuction";
    protected static final int J = 0;
    protected static final String J0 = "publisher";
    protected static final String J1 = "timeToWaitBeforeLoad";
    protected static final int K = 2;
    protected static final String K0 = "console";
    protected static final String K1 = "auctionRetryInterval";
    protected static final int L = 15;
    protected static final String L0 = "sendUltraEvents";
    protected static final String L1 = "isLoadWhileShow";
    protected static final long M = 10000;
    protected static final String M0 = "sendEventsToggle";
    protected static final String M1 = "auctionTrials";
    protected static final long N = 3000;
    protected static final String N0 = "eventsCompression";
    protected static final String N1 = "auctionTimeout";
    protected static final boolean O = false;
    protected static final String O0 = "eventsCompressionLevel";
    protected static final String O1 = "auctionSavedHistory";
    protected static final boolean P = false;
    protected static final String P0 = "serverEventsURL";
    protected static final String P1 = "disableLoadWhileShowSupportFor";
    protected static final int Q = 30000;
    protected static final String Q0 = "serverEventsType";
    protected static final String Q1 = "tokenPerAdapter";
    protected static final int R = -1;
    protected static final String R0 = "backupThreshold";
    protected static final String R1 = "timeToDeleteOldWaterfallAfterAuction";
    protected static final int S = 5000;
    protected static final String S0 = "maxNumberOfEvents";
    protected static final String S1 = "compressAuctionRequest";
    protected static final int T = 1;
    protected static final String T0 = "maxEventsPerBatch";
    protected static final String T1 = "compressAuctionResponse";
    protected static final boolean U = false;
    protected static final String U0 = "optOut";
    protected static final String U1 = "encryptionVersion";
    protected static final int V = 15000;
    protected static final String V0 = "optIn";
    protected static final String V1 = "shouldSendBannerBURLFromImpression";
    protected static final int W = 15000;
    protected static final String W0 = "triggerEvents";
    protected static final String W1 = "impressionTimeout";
    protected static final String X = "providerOrder";
    protected static final String X0 = "nonConnectivityEvents";
    protected static final String X1 = "optInKeys";
    protected static final String Y = "providerSettings";
    protected static final String Y0 = "shouldSendPublisherLogsOnUIThread";
    protected static final String Y1 = "tokenGenericParams";
    protected static final String Z = "configurations";
    protected static final String Z0 = "pixel";
    protected static final String Z1 = "compressToken";

    /* renamed from: a0  reason: collision with root package name */
    protected static final String f26146a0 = "genericParams";

    /* renamed from: a1  reason: collision with root package name */
    protected static final String f26147a1 = "pixelEventsUrl";

    /* renamed from: a2  reason: collision with root package name */
    protected static final String f26148a2 = "compressExternalToken";

    /* renamed from: b0  reason: collision with root package name */
    protected static final String f26149b0 = "adUnits";

    /* renamed from: b1  reason: collision with root package name */
    protected static final String f26150b1 = "pixelEventsEnabled";

    /* renamed from: b2  reason: collision with root package name */
    protected static final String f26151b2 = "instanceType";

    /* renamed from: c0  reason: collision with root package name */
    protected static final String f26152c0 = "providerLoadName";

    /* renamed from: c1  reason: collision with root package name */
    protected static final String f26153c1 = "placements";

    /* renamed from: c2  reason: collision with root package name */
    protected static final String f26154c2 = "maxAdsPerSession";

    /* renamed from: d0  reason: collision with root package name */
    protected static final String f26155d0 = "application";

    /* renamed from: d1  reason: collision with root package name */
    protected static final String f26156d1 = "placementId";

    /* renamed from: d2  reason: collision with root package name */
    protected static final String f26157d2 = "reward";

    /* renamed from: e0  reason: collision with root package name */
    protected static final String f26158e0 = "rewardedVideo";

    /* renamed from: e1  reason: collision with root package name */
    protected static final String f26159e1 = "placementName";

    /* renamed from: e2  reason: collision with root package name */
    protected static final String f26160e2 = "name";

    /* renamed from: f0  reason: collision with root package name */
    protected static final String f26161f0 = "interstitial";

    /* renamed from: f1  reason: collision with root package name */
    protected static final String f26162f1 = "delivery";

    /* renamed from: f2  reason: collision with root package name */
    protected static final String f26163f2 = "amount";

    /* renamed from: g0  reason: collision with root package name */
    protected static final String f26164g0 = "banner";

    /* renamed from: g1  reason: collision with root package name */
    protected static final String f26165g1 = "isDefault";

    /* renamed from: g2  reason: collision with root package name */
    protected static final String f26166g2 = "bannerRefreshRate";

    /* renamed from: h0  reason: collision with root package name */
    protected static final String f26167h0 = "nativeAd";

    /* renamed from: h1  reason: collision with root package name */
    protected static final String f26168h1 = "capping";

    /* renamed from: h2  reason: collision with root package name */
    protected static final String f26169h2 = "protocolVersion";

    /* renamed from: i0  reason: collision with root package name */
    protected static final String f26170i0 = "integration";

    /* renamed from: i1  reason: collision with root package name */
    protected static final String f26171i1 = "pacing";

    /* renamed from: i2  reason: collision with root package name */
    protected static final String f26172i2 = "adFormats";

    /* renamed from: j0  reason: collision with root package name */
    protected static final String f26173j0 = "loggers";

    /* renamed from: j1  reason: collision with root package name */
    protected static final String f26174j1 = "enabled";

    /* renamed from: j2  reason: collision with root package name */
    protected static final String f26175j2 = "adUnits";

    /* renamed from: k0  reason: collision with root package name */
    protected static final String f26176k0 = "segment";

    /* renamed from: k1  reason: collision with root package name */
    protected static final String f26177k1 = "maxImpressions";

    /* renamed from: k2  reason: collision with root package name */
    protected static final String f26178k2 = "rewarded";

    /* renamed from: l  reason: collision with root package name */
    public static final String f26179l = "appKey";

    /* renamed from: l0  reason: collision with root package name */
    protected static final String f26180l0 = "events";

    /* renamed from: l1  reason: collision with root package name */
    protected static final String f26181l1 = "numOfSeconds";

    /* renamed from: m  reason: collision with root package name */
    public static final String f26182m = "userId";

    /* renamed from: m0  reason: collision with root package name */
    protected static final String f26183m0 = "crashReporter";

    /* renamed from: m1  reason: collision with root package name */
    protected static final String f26184m1 = "unit";

    /* renamed from: n  reason: collision with root package name */
    public static final String f26185n = "response";

    /* renamed from: n0  reason: collision with root package name */
    protected static final String f26186n0 = "token";

    /* renamed from: n1  reason: collision with root package name */
    protected static final String f26187n1 = "virtualItemName";

    /* renamed from: o  reason: collision with root package name */
    protected static final String f26188o = "error";

    /* renamed from: o0  reason: collision with root package name */
    protected static final String f26189o0 = "external";

    /* renamed from: o1  reason: collision with root package name */
    protected static final String f26190o1 = "virtualItemCount";

    /* renamed from: p  reason: collision with root package name */
    protected static final int f26191p = 3;

    /* renamed from: p0  reason: collision with root package name */
    protected static final String f26192p0 = "mediationTypes";

    /* renamed from: p1  reason: collision with root package name */
    protected static final String f26193p1 = "uuidEnabled";

    /* renamed from: q  reason: collision with root package name */
    protected static final boolean f26194q = false;

    /* renamed from: q0  reason: collision with root package name */
    protected static final String f26195q0 = "providerDefaultInstance";

    /* renamed from: q1  reason: collision with root package name */
    protected static final String f26196q1 = "abt";

    /* renamed from: r  reason: collision with root package name */
    protected static final boolean f26197r = true;

    /* renamed from: r0  reason: collision with root package name */
    protected static final String f26198r0 = "testSuite";

    /* renamed from: r1  reason: collision with root package name */
    protected static final String f26199r1 = "delayLoadFailure";

    /* renamed from: s  reason: collision with root package name */
    protected static final boolean f26200s = true;

    /* renamed from: s0  reason: collision with root package name */
    protected static final String f26201s0 = "controllerUrl";

    /* renamed from: s1  reason: collision with root package name */
    protected static final String f26202s1 = "keysToInclude";

    /* renamed from: t  reason: collision with root package name */
    protected static final int f26203t = 2;

    /* renamed from: t0  reason: collision with root package name */
    protected static final String f26204t0 = "AdQuality";

    /* renamed from: t1  reason: collision with root package name */
    protected static final String f26205t1 = "reporterURL";

    /* renamed from: u  reason: collision with root package name */
    protected static final int f26206u = 2;

    /* renamed from: u0  reason: collision with root package name */
    protected static final String f26207u0 = "initSDK";

    /* renamed from: u1  reason: collision with root package name */
    protected static final String f26208u1 = "reporterKeyword";

    /* renamed from: v  reason: collision with root package name */
    protected static final int f26209v = 1;

    /* renamed from: v0  reason: collision with root package name */
    protected static final String f26210v0 = "settings";

    /* renamed from: v1  reason: collision with root package name */
    protected static final String f26211v1 = "includeANR";

    /* renamed from: w  reason: collision with root package name */
    protected static final int f26212w = 1;

    /* renamed from: w0  reason: collision with root package name */
    protected static final String f26213w0 = "collectBiddingDataTimeout";

    /* renamed from: w1  reason: collision with root package name */
    protected static final String f26214w1 = "timeout";

    /* renamed from: x  reason: collision with root package name */
    protected static final boolean f26215x = true;

    /* renamed from: x0  reason: collision with root package name */
    protected static final String f26216x0 = "providers";

    /* renamed from: x1  reason: collision with root package name */
    protected static final String f26217x1 = "setIgnoreDebugger";

    /* renamed from: y  reason: collision with root package name */
    protected static final boolean f26218y = false;

    /* renamed from: y0  reason: collision with root package name */
    protected static final String f26219y0 = "parallelInit";

    /* renamed from: y1  reason: collision with root package name */
    protected static final String f26220y1 = "adSourceName";

    /* renamed from: z  reason: collision with root package name */
    protected static final boolean f26221z = false;

    /* renamed from: z0  reason: collision with root package name */
    protected static final String f26222z0 = "waitUntilAllProvidersFinishInit";

    /* renamed from: z1  reason: collision with root package name */
    protected static final String f26223z1 = "providerNetworkKey";

    /* renamed from: a  reason: collision with root package name */
    private bq f26224a;

    /* renamed from: b  reason: collision with root package name */
    private dq f26225b;

    /* renamed from: c  reason: collision with root package name */
    private s8 f26226c;

    /* renamed from: d  reason: collision with root package name */
    private String f26227d;

    /* renamed from: e  reason: collision with root package name */
    private String f26228e;

    /* renamed from: f  reason: collision with root package name */
    private JSONObject f26229f;

    /* renamed from: g  reason: collision with root package name */
    private Context f26230g;

    /* renamed from: h  reason: collision with root package name */
    private a f26231h;

    /* renamed from: i  reason: collision with root package name */
    private cg.a f26232i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f26233j;

    /* renamed from: k  reason: collision with root package name */
    private mc f26234k;

    /* loaded from: classes4.dex */
    public enum a {
        NOT_SET("0"),
        CACHE("1"),
        SERVER("2");
        

        /* renamed from: a  reason: collision with root package name */
        private final String f26239a;

        a(String str) {
            this.f26239a = str;
        }

        public String a() {
            return this.f26239a;
        }
    }

    public ms(Context context, String str, String str2, String str3) {
        this.f26231h = a.NOT_SET;
        this.f26233j = false;
        this.f26230g = context;
        this.f26232i = nm.M().m();
        try {
            this.f26229f = TextUtils.isEmpty(str3) ? new JSONObject() : new JSONObject(str3);
            this.f26233j = n();
            s();
            q();
            r();
            this.f26227d = TextUtils.isEmpty(str) ? "" : str;
            this.f26228e = TextUtils.isEmpty(str2) ? "" : str2;
            b(this.f26229f);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            a();
        }
    }

    private int a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i10) {
        int i11 = 0;
        if (jSONObject.has(str)) {
            i11 = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            i11 = jSONObject2.optInt(str, 0);
        }
        return i11 == 0 ? i10 : i11;
    }

    public static ev b(ms msVar) {
        return (msVar == null || !msVar.p()) ? ev.a() : msVar.c().b().j();
    }

    private g1 c(JSONObject jSONObject) {
        g1 g1Var = new g1();
        JSONObject c10 = c(jSONObject, "AdQuality");
        if (c10 != null) {
            g1Var.a(c10.optBoolean(f26207u0));
        }
        return g1Var;
    }

    private Context d() {
        return this.f26230g;
    }

    private dn f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(f26165g1, false);
            mp a10 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                dn dnVar = new dn(optInt, optString, optBoolean, a10);
                if (a10 != null) {
                    this.f26232i.c(this.f26230g, dnVar, IronSource.AD_UNIT.NATIVE_AD);
                    return dnVar;
                }
                return dnVar;
            }
        }
        return null;
    }

    private Placement g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(f26165g1, false);
            String optString2 = jSONObject.optString("virtualItemName", "");
            int optInt2 = jSONObject.optInt("virtualItemCount", -1);
            mp a10 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && optInt2 > 0) {
                Placement placement = new Placement(optInt, optString, optBoolean, optString2, optInt2, a10);
                if (a10 != null) {
                    this.f26232i.c(this.f26230g, placement, IronSource.AD_UNIT.REWARDED_VIDEO);
                    return placement;
                }
                return placement;
            }
        }
        return null;
    }

    private String l() {
        if (this.f26233j) {
            return "rewarded";
        }
        return "rewardedVideo";
    }

    private boolean m() {
        JSONObject c10;
        JSONArray optJSONArray;
        JSONObject c11 = c(this.f26229f, "providerOrder");
        JSONArray names = c11.names();
        if (names == null) {
            return true;
        }
        JSONObject c12 = c(c(this.f26229f, "configurations"), b());
        for (int i10 = 0; i10 < names.length(); i10++) {
            String optString = names.optString(i10);
            JSONArray optJSONArray2 = c11.optJSONArray(optString);
            if (optJSONArray2 != null && optJSONArray2.length() != 0 && (c10 = c(c12, optString)) != null && ((optJSONArray = c10.optJSONArray("placements")) == null || optJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    private boolean n() {
        int i10;
        try {
            i10 = this.f26229f.optInt(f26169h2, 0);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            i10 = 0;
        }
        if (i10 != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x051e A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x078a A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e1 A[Catch: Exception -> 0x0b68, TRY_ENTER, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x097b A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x09ba A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x09d8 A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0a20 A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0a7c A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aa1 A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ab3 A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0ad2 A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0b55 A[Catch: Exception -> 0x0b68, TRY_LEAVE, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x032e A[Catch: Exception -> 0x0b68, TryCatch #0 {Exception -> 0x0b68, blocks: (B:3:0x0004, B:5:0x0072, B:9:0x008e, B:11:0x009a, B:16:0x00e1, B:18:0x017f, B:19:0x018c, B:21:0x0192, B:24:0x01a6, B:26:0x01ae, B:27:0x01b7, B:29:0x01bd, B:32:0x01cd, B:34:0x01d6, B:35:0x01dd, B:37:0x01e3, B:40:0x01f1, B:42:0x01f9, B:43:0x0200, B:45:0x0206, B:48:0x0214, B:50:0x021d, B:53:0x02d3, B:55:0x02d9, B:57:0x02f2, B:60:0x02fe, B:62:0x0304, B:64:0x030e, B:65:0x0311, B:69:0x032e, B:71:0x03cd, B:72:0x03da, B:74:0x03e0, B:77:0x03f4, B:79:0x03fc, B:80:0x0405, B:82:0x040b, B:85:0x041b, B:87:0x0424, B:88:0x042b, B:90:0x0431, B:93:0x043f, B:95:0x0447, B:96:0x044e, B:98:0x0454, B:101:0x0462, B:103:0x046d, B:105:0x04ec, B:108:0x04f6, B:110:0x04fc, B:112:0x0506, B:113:0x0509, B:117:0x051e, B:119:0x05e6, B:120:0x05f1, B:122:0x05f7, B:125:0x0609, B:127:0x0611, B:128:0x061a, B:130:0x0620, B:133:0x0630, B:135:0x0639, B:136:0x0640, B:138:0x0646, B:141:0x0654, B:143:0x065c, B:144:0x0663, B:146:0x0669, B:149:0x0677, B:151:0x0682, B:153:0x068c, B:157:0x073c, B:160:0x074a, B:162:0x0750, B:164:0x075c, B:165:0x075f, B:169:0x078a, B:171:0x0826, B:172:0x082d, B:174:0x0833, B:177:0x0841, B:179:0x0849, B:180:0x0850, B:182:0x0856, B:185:0x0864, B:187:0x086d, B:188:0x0874, B:190:0x087a, B:193:0x0888, B:195:0x0890, B:196:0x0897, B:198:0x089d, B:201:0x08ab, B:203:0x08b8, B:205:0x08c0, B:209:0x0938, B:212:0x0948, B:214:0x094e, B:216:0x0958, B:217:0x095b, B:219:0x0974, B:221:0x097b, B:224:0x0988, B:226:0x098e, B:227:0x0998, B:229:0x09a1, B:230:0x09a4, B:232:0x09b1, B:234:0x09ba, B:236:0x09d3, B:238:0x09d8, B:239:0x09f6, B:241:0x0a20, B:244:0x0a68, B:246:0x0a6e, B:249:0x0a7c, B:251:0x0a9a, B:255:0x0aa7, B:257:0x0ab3, B:259:0x0ac0, B:260:0x0ac4, B:261:0x0ac9, B:263:0x0ad2, B:264:0x0adb, B:266:0x0b36, B:268:0x0b3e, B:270:0x0b55, B:254:0x0aa1, B:206:0x0927, B:207:0x092f, B:154:0x0721, B:155:0x072f, B:104:0x04e1, B:56:0x02e3), top: B:275:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q() {
        /*
            Method dump skipped, instructions count: 2939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ms.q():void");
    }

    private void r() {
        try {
            JSONObject c10 = c(this.f26229f, "providerOrder");
            JSONArray b10 = b(c10, l());
            JSONArray b11 = b(c10, "interstitial");
            JSONArray b12 = b(c10, "banner");
            JSONArray b13 = b(c10, "nativeAd");
            this.f26224a = new bq();
            if (b10 != null && c() != null && c().f() != null) {
                for (int i10 = 0; i10 < b10.length(); i10++) {
                    String optString = b10.optString(i10);
                    this.f26224a.d(optString);
                    NetworkSettings b14 = dq.c().b(optString);
                    if (b14 != null) {
                        b14.setRewardedVideoPriority(i10);
                    }
                }
            }
            if (b11 != null && c() != null && c().d() != null) {
                for (int i11 = 0; i11 < b11.length(); i11++) {
                    String optString2 = b11.optString(i11);
                    this.f26224a.b(optString2);
                    NetworkSettings b15 = dq.c().b(optString2);
                    if (b15 != null) {
                        b15.setInterstitialPriority(i11);
                    }
                }
            }
            if (b12 != null) {
                for (int i12 = 0; i12 < b12.length(); i12++) {
                    String optString3 = b12.optString(i12);
                    this.f26224a.a(optString3);
                    NetworkSettings b16 = dq.c().b(optString3);
                    if (b16 != null) {
                        b16.setBannerPriority(i12);
                    }
                }
            }
            if (b13 != null) {
                for (int i13 = 0; i13 < b13.length(); i13++) {
                    String optString4 = b13.optString(i13);
                    this.f26224a.c(optString4);
                    NetworkSettings b17 = dq.c().b(optString4);
                    if (b17 != null) {
                        b17.setNativeAdPriority(i13);
                    }
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private void s() {
        JSONObject jSONObject;
        Iterator<String> it2;
        ms msVar;
        NetworkSettings networkSettings;
        ms msVar2 = this;
        try {
            msVar2.f26225b = dq.c();
            JSONObject c10 = msVar2.c(msVar2.f26229f, "providerSettings");
            Iterator<String> keys = c10.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = c10.optJSONObject(next);
                if (optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("mpis", false);
                    String optString = optJSONObject.optString("spId", "0");
                    String optString2 = optJSONObject.optString("adSourceName", null);
                    String optString3 = optJSONObject.optString("providerNetworkKey", null);
                    String optString4 = optJSONObject.optString("providerLoadName", next);
                    String optString5 = optJSONObject.optString("providerDefaultInstance", optString4);
                    JSONObject c11 = msVar2.c(optJSONObject, b());
                    JSONObject c12 = msVar2.c(optJSONObject, "application");
                    JSONObject c13 = msVar2.c(c11, l());
                    JSONObject c14 = msVar2.c(c11, "interstitial");
                    JSONObject c15 = msVar2.c(c11, "banner");
                    JSONObject c16 = msVar2.c(c11, "nativeAd");
                    JSONObject mergeJsons = IronSourceUtils.mergeJsons(c13, c12);
                    JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(c14, c12);
                    JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(c15, c12);
                    JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(c16, c12);
                    if (msVar2.f26225b.a(next)) {
                        br.i().a(new zb(IronSourceConstants.TROUBLESHOOTING_MERGE_LOCAL_SETTINGS, null));
                        NetworkSettings b10 = msVar2.f26225b.b(next);
                        JSONObject rewardedVideoSettings = b10.getRewardedVideoSettings();
                        JSONObject interstitialSettings = b10.getInterstitialSettings();
                        JSONObject bannerSettings = b10.getBannerSettings();
                        JSONObject nativeAdSettings = b10.getNativeAdSettings();
                        b10.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, mergeJsons));
                        b10.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, mergeJsons2));
                        b10.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, mergeJsons3));
                        b10.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, mergeJsons4));
                        b10.setIsMultipleInstances(optBoolean);
                        b10.setSubProviderId(optString);
                        b10.setAdSourceNameForEvents(optString2);
                        b10.setProviderNetworkKey(optString3);
                    } else {
                        if (msVar2.b(optString4)) {
                            jSONObject = c10;
                            NetworkSettings b11 = msVar2.f26225b.b("Mediation");
                            JSONObject rewardedVideoSettings2 = b11.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = b11.getInterstitialSettings();
                            JSONObject bannerSettings2 = b11.getBannerSettings();
                            JSONObject nativeAdSettings2 = b11.getNativeAdSettings();
                            it2 = keys;
                            JSONObject jSONObject2 = new JSONObject(rewardedVideoSettings2.toString());
                            JSONObject jSONObject3 = new JSONObject(interstitialSettings2.toString());
                            try {
                                networkSettings = new NetworkSettings(next, optString4, optString5, optString3, c12, IronSourceUtils.mergeJsons(jSONObject2, mergeJsons), IronSourceUtils.mergeJsons(jSONObject3, mergeJsons2), IronSourceUtils.mergeJsons(new JSONObject(bannerSettings2.toString()), mergeJsons3), IronSourceUtils.mergeJsons(new JSONObject(nativeAdSettings2.toString()), mergeJsons4));
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                                msVar = this;
                            } catch (Exception e10) {
                                e = e10;
                                o9.d().a(e);
                                IronLog.INTERNAL.error(e.toString());
                                return;
                            }
                        } else {
                            try {
                                jSONObject = c10;
                                it2 = keys;
                                msVar = msVar2;
                                networkSettings = new NetworkSettings(next, optString4, optString5, optString3, c12, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4);
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(optString2);
                            } catch (Exception e11) {
                                e = e11;
                                o9.d().a(e);
                                IronLog.INTERNAL.error(e.toString());
                                return;
                            }
                        }
                        msVar.f26225b.a(networkSettings);
                        msVar2 = msVar;
                        c10 = jSONObject;
                        keys = it2;
                    }
                }
            }
            msVar2.f26225b.b();
        } catch (Exception e12) {
            e = e12;
        }
    }

    public mc e() {
        return this.f26234k;
    }

    public a h() {
        return this.f26231h;
    }

    public JSONObject i() {
        return this.f26229f;
    }

    public bq j() {
        return this.f26224a;
    }

    public dq k() {
        return this.f26225b;
    }

    public boolean o() {
        return !TextUtils.isEmpty(c().g().b());
    }

    public boolean p() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        JSONObject jSONObject = this.f26229f;
        if (jSONObject != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !jSONObject.has("error")) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && this.f26224a != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 && this.f26225b != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13 && this.f26226c != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 && m()) {
            return true;
        }
        return false;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", this.f26227d);
            jSONObject.put("userId", this.f26228e);
            jSONObject.put(f26185n, this.f26229f);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject.toString();
    }

    public ms(ms msVar) {
        this.f26231h = a.NOT_SET;
        this.f26233j = false;
        try {
            this.f26230g = msVar.d();
            this.f26229f = new JSONObject(msVar.f26229f.toString());
            this.f26227d = msVar.f26227d;
            this.f26228e = msVar.f26228e;
            this.f26233j = msVar.f26233j;
            this.f26224a = msVar.j();
            this.f26225b = msVar.k();
            this.f26226c = msVar.c();
            this.f26231h = msVar.h();
            this.f26232i = nm.M().m();
            b(this.f26229f);
        } catch (Exception e10) {
            o9.d().a(e10);
            a();
        }
    }

    private long a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j10) {
        long optLong = jSONObject.has(str) ? jSONObject.optLong(str, 0L) : jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        return optLong == 0 ? j10 : optLong;
    }

    private String b() {
        return this.f26233j ? "adFormats" : y2.f28453c;
    }

    private h7 d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(f26165g1, false);
            mp a10 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                h7 h7Var = new h7(optInt, optString, optBoolean, a10);
                if (a10 != null) {
                    this.f26232i.c(this.f26230g, h7Var, IronSource.AD_UNIT.BANNER);
                    return h7Var;
                }
                return h7Var;
            }
        }
        return null;
    }

    private InterstitialPlacement e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(f26165g1, false);
            mp a10 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(optInt, optString, optBoolean, a10);
                if (a10 != null) {
                    this.f26232i.c(this.f26230g, interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
                    return interstitialPlacement;
                }
                return interstitialPlacement;
            }
        }
        return null;
    }

    private qu h(JSONObject jSONObject) {
        qu quVar = new qu();
        JSONObject c10 = c(jSONObject, "testSuite");
        if (c10 != null) {
            quVar.b(c10.optString("controllerUrl"));
        }
        return quVar;
    }

    public s8 c() {
        return this.f26226c;
    }

    public mi f() {
        return new mi(this.f26227d, this.f26228e);
    }

    public List<IronSource.AD_UNIT> g() {
        bq bqVar;
        bq bqVar2;
        bq bqVar3;
        bq bqVar4;
        if (this.f26229f == null || this.f26226c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f26226c.f() != null && (bqVar4 = this.f26224a) != null && !bqVar4.d().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (this.f26226c.d() != null && (bqVar3 = this.f26224a) != null && !bqVar3.b().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (this.f26226c.c() != null && (bqVar2 = this.f26224a) != null && !bqVar2.a().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (this.f26226c.e() != null && (bqVar = this.f26224a) != null && !bqVar.c().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r7.toString().equals(r6) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mp a(org.json.JSONObject r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            com.ironsource.mp$b r1 = new com.ironsource.mp$b
            r1.<init>()
            java.lang.String r2 = "delivery"
            r3 = 1
            boolean r2 = r10.optBoolean(r2, r3)
            r1.a(r2)
            java.lang.String r2 = "capping"
            org.json.JSONObject r2 = r10.optJSONObject(r2)
            java.lang.String r4 = "enabled"
            r5 = 0
            if (r2 == 0) goto L5a
            java.lang.String r6 = "unit"
            java.lang.String r6 = r2.optString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L46
            com.ironsource.qp r7 = com.ironsource.qp.PER_DAY
            java.lang.String r8 = r7.toString()
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L39
        L37:
            r0 = r7
            goto L46
        L39:
            com.ironsource.qp r7 = com.ironsource.qp.PER_HOUR
            java.lang.String r8 = r7.toString()
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L46
            goto L37
        L46:
            java.lang.String r6 = "maxImpressions"
            int r6 = r2.optInt(r6, r5)
            boolean r2 = r2.optBoolean(r4, r5)
            if (r2 == 0) goto L56
            if (r6 <= 0) goto L56
            r2 = r3
            goto L57
        L56:
            r2 = r5
        L57:
            r1.a(r2, r0, r6)
        L5a:
            java.lang.String r0 = "pacing"
            org.json.JSONObject r10 = r10.optJSONObject(r0)
            if (r10 == 0) goto L75
            java.lang.String r0 = "numOfSeconds"
            int r0 = r10.optInt(r0, r5)
            boolean r10 = r10.optBoolean(r4, r5)
            if (r10 == 0) goto L71
            if (r0 <= 0) goto L71
            goto L72
        L71:
            r3 = r5
        L72:
            r1.a(r3, r0)
        L75:
            com.ironsource.mp r10 = r1.a()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ms.a(org.json.JSONObject):com.ironsource.mp");
    }

    private JSONArray b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        if (this.f26233j) {
            JSONObject c10 = c(jSONObject, str);
            String a10 = a(str);
            if (c10 == null || a10 == null) {
                return null;
            }
            return c10.optJSONArray(a10);
        }
        return jSONObject.optJSONArray(str);
    }

    private JSONObject c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    private JSONObject d(JSONObject jSONObject, String str) {
        JSONObject c10 = c(jSONObject, str);
        return c10 != null ? c10 : new JSONObject();
    }

    public static a a(ms msVar) {
        return msVar != null ? msVar.h() : a.NOT_SET;
    }

    private void b(JSONObject jSONObject) {
        this.f26234k = new mc(jSONObject.optJSONObject(ur.f27975d));
    }

    private String a(String str) {
        try {
            JSONObject c10 = c(c(c(c(this.f26229f, "configurations"), "adFormats"), str), y2.f28453c);
            if (c10 != null) {
                Iterator<String> keys = c10.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject c11 = c(c10, next);
                    if (c11 != null && c11.optBoolean(f26165g1)) {
                        return next;
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return null;
        }
    }

    private boolean b(String str) {
        return this.f26225b.a("Mediation") && StringUtils.toLowerCase("IronSource").equals(StringUtils.toLowerCase(str));
    }

    private void a() {
        this.f26229f = new JSONObject();
        this.f26227d = "";
        this.f26228e = "";
        this.f26224a = new bq();
        this.f26225b = dq.c();
        this.f26226c = new s8.a().a();
        this.f26232i = nm.M().m();
        b(this.f26229f);
    }

    public void a(a aVar) {
        this.f26231h = aVar;
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z10) {
        return jSONObject.has(str) ? jSONObject.optBoolean(str, z10) : jSONObject2.has(str) ? jSONObject2.optBoolean(str, z10) : z10;
    }

    private int[] a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            int[] iArr = new int[optJSONArray.length()];
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                iArr[i10] = optJSONArray.optInt(i10);
            }
            return iArr;
        }
        return null;
    }
}
