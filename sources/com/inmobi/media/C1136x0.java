package com.inmobi.media;

import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.x0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1136x0 {
    public static final String BUYER_PRICE = "buyerPrice";
    public static final String CTX_HASH_KEY = "ctxHash";
    public static final C1122w0 Companion = new C1122w0();
    private static final long INVALID_AD_EXPIRY = -1;
    private static final String KEY_ADS = "ads";
    private static final String KEY_AD_SET_EXPIRY = "expiry";
    private static final String KEY_IMPRESSION_ID = "impressionId";
    private static final String KEY_IM_EXT = "imExts";
    private static final String KEY_MACROS = "macros";
    public static final String KEY_REQUEST_ID = "requestId";
    private static final String KEY_TRACKERS = "trackers";
    private static final String KEY_TRACKING_INFO = "trackingInfo";
    private static final String KEY_URL = "url";
    private static final String MACRO_ADV_PRICE = "${advPrice}";
    public static final String MACRO_CTX_HASH = "${ctxhash}";
    private static final String TAG = "x0";
    private final String adSetAuctionMeta;
    private String adType;
    private final boolean isPod;
    private Boolean isRewarded;
    private boolean logEnabled;
    private JSONObject macros;
    private long placementId;
    private final String adSetId = "";
    private String requestId = "";
    private boolean isAuctionClosed = true;
    private String transactionID = "";
    private final LinkedList<C0903h> ads = new LinkedList<>();

    public final String c() {
        return this.adSetId;
    }

    public final String d() {
        return this.adType;
    }

    public final LinkedList<C0903h> f() {
        return this.ads;
    }

    public final boolean g() {
        return this.logEnabled;
    }

    public final JSONObject h() {
        return this.macros;
    }

    public final C0903h i() {
        try {
            if (!this.ads.isEmpty()) {
                yj.w.A(this.ads);
            }
        } catch (Exception unused) {
        }
        return p();
    }

    public final long j() {
        return this.placementId;
    }

    public final String k() {
        return this.requestId;
    }

    public final String l() {
        return this.transactionID;
    }

    public final boolean m() {
        return this.isAuctionClosed;
    }

    public final boolean n() {
        return this.isPod;
    }

    public final Boolean o() {
        return this.isRewarded;
    }

    public final C0903h p() {
        if (!this.ads.isEmpty()) {
            return this.ads.getFirst();
        }
        return null;
    }

    public final String b() {
        return this.adSetAuctionMeta;
    }

    public final void a(Boolean bool) {
        this.isRewarded = bool;
    }

    public final void a(JSONObject responseJson, AdConfig adConfig, InterfaceC0879f5 interfaceC0879f5) {
        C0903h c0903h;
        kotlin.jvm.internal.r.g(responseJson, "responseJson");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        if (!this.isAuctionClosed) {
            String string = responseJson.getString(KEY_REQUEST_ID);
            JSONArray jSONArray = responseJson.getJSONArray(KEY_ADS);
            if (kotlin.jvm.internal.r.b(this.requestId, string)) {
                int length = jSONArray.length();
                if (length != 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        String string2 = jSONObject.getString(KEY_IMPRESSION_ID);
                        this.macros = jSONObject.optJSONObject(KEY_MACROS);
                        kotlin.jvm.internal.r.d(string2);
                        Iterator<T> it2 = this.ads.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                c0903h = null;
                                break;
                            }
                            c0903h = (C0903h) it2.next();
                            if (kotlin.jvm.internal.r.b(string2, c0903h.s())) {
                                break;
                            }
                        }
                        if (c0903h != null) {
                            c0903h.a(this.macros);
                            try {
                                c0903h = J.a(c0903h, adConfig, interfaceC0879f5);
                            } catch (VastException unused) {
                            }
                            if (c0903h != null) {
                                JSONObject jSONObject2 = this.macros;
                                if (jSONObject2 != null) {
                                    if (jSONObject2.has(MACRO_ADV_PRICE)) {
                                        String string3 = jSONObject2.getString(MACRO_ADV_PRICE);
                                        kotlin.jvm.internal.r.f(string3, "getString(...)");
                                        c0903h.a(string3);
                                    }
                                    if (jSONObject2.has(MACRO_CTX_HASH)) {
                                        c0903h.b(jSONObject2.getString(MACRO_CTX_HASH));
                                    }
                                }
                                linkedList.add(c0903h);
                            }
                        }
                    }
                    this.ads.clear();
                    this.ads.addAll(linkedList);
                    if (!this.ads.isEmpty()) {
                        this.isAuctionClosed = true;
                        return;
                    }
                    throw new IllegalArgumentException("No matching ads to render");
                }
                throw new IllegalArgumentException("UAS response supplied doesn't have any ads");
            }
            throw new IllegalArgumentException("UAS response supplied was of a different requestId");
        }
        throw new IllegalStateException("Auction was already closed. Can't process UAS response");
    }

    public static /* synthetic */ void e() {
    }

    public final void a(AdConfig adConfig, InterfaceC0932id interfaceC0932id, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        C0903h p10 = p();
        if (p10 != null) {
            C0917hd.a(p10, adConfig, interfaceC0932id, interfaceC0879f5);
        }
    }

    public final void a(C0903h ad2) {
        kotlin.jvm.internal.r.g(ad2, "ad");
        try {
            if (p() != null) {
                yj.w.A(this.ads);
            }
        } catch (Exception unused) {
        }
        this.ads.add(0, ad2);
    }
}
