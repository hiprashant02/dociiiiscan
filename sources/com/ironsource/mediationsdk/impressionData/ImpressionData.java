package com.ironsource.mediationsdk.impressionData;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ImpressionData {
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    public static final String IMPRESSION_DATA_KEY_AD_FORMAT = "adFormat";
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    public static final String IMPRESSION_DATA_KEY_AD_UNIT = "adUnit";
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    public static final String IMPRESSION_DATA_KEY_CREATIVE_ID = "creativeId";
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    public static final String IMPRESSION_DATA_KEY_LIFETIME_REVENUE = "lifetimeRevenue";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID = "mediationAdUnitId";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME = "mediationAdUnitName";
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f25712a;

    /* renamed from: b  reason: collision with root package name */
    private String f25713b;

    /* renamed from: c  reason: collision with root package name */
    private String f25714c;

    /* renamed from: d  reason: collision with root package name */
    private String f25715d;

    /* renamed from: e  reason: collision with root package name */
    private String f25716e;

    /* renamed from: f  reason: collision with root package name */
    private String f25717f;

    /* renamed from: g  reason: collision with root package name */
    private String f25718g;

    /* renamed from: h  reason: collision with root package name */
    private String f25719h;

    /* renamed from: i  reason: collision with root package name */
    private String f25720i;

    /* renamed from: j  reason: collision with root package name */
    private String f25721j;

    /* renamed from: k  reason: collision with root package name */
    private String f25722k;

    /* renamed from: l  reason: collision with root package name */
    private String f25723l;

    /* renamed from: m  reason: collision with root package name */
    private String f25724m;

    /* renamed from: n  reason: collision with root package name */
    private Double f25725n;

    /* renamed from: o  reason: collision with root package name */
    private String f25726o;

    /* renamed from: p  reason: collision with root package name */
    private Double f25727p;

    /* renamed from: q  reason: collision with root package name */
    private String f25728q;

    /* renamed from: r  reason: collision with root package name */
    private String f25729r;

    /* renamed from: s  reason: collision with root package name */
    private DecimalFormat f25730s = new DecimalFormat("#.#####");

    public ImpressionData(ImpressionData impressionData) {
        this.f25713b = null;
        this.f25714c = null;
        this.f25715d = null;
        this.f25716e = null;
        this.f25717f = null;
        this.f25718g = null;
        this.f25719h = null;
        this.f25720i = null;
        this.f25721j = null;
        this.f25722k = null;
        this.f25723l = null;
        this.f25724m = null;
        this.f25725n = null;
        this.f25726o = null;
        this.f25727p = null;
        this.f25728q = null;
        this.f25729r = null;
        this.f25712a = impressionData.f25712a;
        this.f25713b = impressionData.f25713b;
        this.f25714c = impressionData.f25714c;
        this.f25715d = impressionData.f25715d;
        this.f25716e = impressionData.f25716e;
        this.f25717f = impressionData.f25717f;
        this.f25718g = impressionData.f25718g;
        this.f25719h = impressionData.f25719h;
        this.f25720i = impressionData.f25720i;
        this.f25721j = impressionData.f25721j;
        this.f25722k = impressionData.f25722k;
        this.f25723l = impressionData.f25723l;
        this.f25724m = impressionData.f25724m;
        this.f25726o = impressionData.f25726o;
        this.f25728q = impressionData.f25728q;
        this.f25727p = impressionData.f25727p;
        this.f25725n = impressionData.f25725n;
        this.f25729r = impressionData.f25729r;
    }

    public String getAb() {
        return this.f25719h;
    }

    public String getAdFormat() {
        return this.f25717f;
    }

    public String getAdNetwork() {
        return this.f25722k;
    }

    @Deprecated
    public String getAdUnit() {
        return this.f25714c;
    }

    public JSONObject getAllData() {
        return this.f25712a;
    }

    public String getAuctionId() {
        return this.f25713b;
    }

    public String getCountry() {
        return this.f25718g;
    }

    public String getCreativeId() {
        return this.f25729r;
    }

    public String getEncryptedCPM() {
        return this.f25728q;
    }

    public String getInstanceId() {
        return this.f25724m;
    }

    public String getInstanceName() {
        return this.f25723l;
    }

    @Deprecated
    public Double getLifetimeRevenue() {
        return this.f25727p;
    }

    public String getMediationAdUnitId() {
        return this.f25716e;
    }

    public String getMediationAdUnitName() {
        return this.f25715d;
    }

    public String getPlacement() {
        return this.f25721j;
    }

    public String getPrecision() {
        return this.f25726o;
    }

    public Double getRevenue() {
        return this.f25725n;
    }

    public String getSegmentName() {
        return this.f25720i;
    }

    public void replaceMacroForPlacementWithValue(String str, String str2) {
        String str3 = this.f25721j;
        if (str3 != null) {
            String replace = str3.replace(str, str2);
            this.f25721j = replace;
            JSONObject jSONObject = this.f25712a;
            if (jSONObject != null) {
                try {
                    jSONObject.put("placement", replace);
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }
    }

    public String toString() {
        String format;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("auctionId: '");
        sb2.append(this.f25713b);
        sb2.append('\'');
        sb2.append(", adUnit: '");
        sb2.append(this.f25714c);
        sb2.append('\'');
        sb2.append(", mediationAdUnitName: '");
        sb2.append(this.f25715d);
        sb2.append('\'');
        sb2.append(", mediationAdUnitId: '");
        sb2.append(this.f25716e);
        sb2.append('\'');
        sb2.append(", adFormat: '");
        sb2.append(this.f25717f);
        sb2.append('\'');
        sb2.append(", country: '");
        sb2.append(this.f25718g);
        sb2.append('\'');
        sb2.append(", ab: '");
        sb2.append(this.f25719h);
        sb2.append('\'');
        sb2.append(", segmentName: '");
        sb2.append(this.f25720i);
        sb2.append('\'');
        sb2.append(", placement: '");
        sb2.append(this.f25721j);
        sb2.append('\'');
        sb2.append(", adNetwork: '");
        sb2.append(this.f25722k);
        sb2.append('\'');
        sb2.append(", instanceName: '");
        sb2.append(this.f25723l);
        sb2.append('\'');
        sb2.append(", instanceId: '");
        sb2.append(this.f25724m);
        sb2.append('\'');
        sb2.append(", revenue: ");
        Double d10 = this.f25725n;
        String str = null;
        if (d10 == null) {
            format = null;
        } else {
            format = this.f25730s.format(d10);
        }
        sb2.append(format);
        sb2.append(", precision: '");
        sb2.append(this.f25726o);
        sb2.append('\'');
        sb2.append(", lifetimeRevenue: ");
        Double d11 = this.f25727p;
        if (d11 != null) {
            str = this.f25730s.format(d11);
        }
        sb2.append(str);
        sb2.append(", encryptedCPM: '");
        sb2.append(this.f25728q);
        sb2.append('\'');
        sb2.append(", creativeId: '");
        sb2.append(this.f25729r);
        sb2.append('\'');
        return sb2.toString();
    }

    public ImpressionData(JSONObject jSONObject) {
        Double d10 = null;
        this.f25713b = null;
        this.f25714c = null;
        this.f25715d = null;
        this.f25716e = null;
        this.f25717f = null;
        this.f25718g = null;
        this.f25719h = null;
        this.f25720i = null;
        this.f25721j = null;
        this.f25722k = null;
        this.f25723l = null;
        this.f25724m = null;
        this.f25725n = null;
        this.f25726o = null;
        this.f25727p = null;
        this.f25728q = null;
        this.f25729r = null;
        if (jSONObject != null) {
            try {
                this.f25712a = jSONObject;
                this.f25713b = jSONObject.optString("auctionId", null);
                this.f25714c = jSONObject.optString("adUnit", null);
                this.f25715d = jSONObject.optString(IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME, null);
                this.f25716e = jSONObject.optString("mediationAdUnitId", null);
                this.f25717f = jSONObject.optString(IMPRESSION_DATA_KEY_AD_FORMAT, null);
                this.f25718g = jSONObject.optString(IMPRESSION_DATA_KEY_COUNTRY, null);
                this.f25719h = jSONObject.optString(IMPRESSION_DATA_KEY_ABTEST, null);
                this.f25720i = jSONObject.optString(IMPRESSION_DATA_KEY_SEGMENT_NAME, null);
                this.f25721j = jSONObject.optString("placement", null);
                this.f25722k = jSONObject.optString(IMPRESSION_DATA_KEY_AD_NETWORK, null);
                this.f25723l = jSONObject.optString("instanceName", null);
                this.f25724m = jSONObject.optString("instanceId", null);
                this.f25726o = jSONObject.optString("precision", null);
                this.f25728q = jSONObject.optString(IMPRESSION_DATA_KEY_ENCRYPTED_CPM, null);
                this.f25729r = jSONObject.optString(IMPRESSION_DATA_KEY_CREATIVE_ID, null);
                double optDouble = jSONObject.optDouble(IMPRESSION_DATA_KEY_LIFETIME_REVENUE);
                this.f25727p = Double.isNaN(optDouble) ? null : Double.valueOf(optDouble);
                double optDouble2 = jSONObject.optDouble("revenue");
                if (!Double.isNaN(optDouble2)) {
                    d10 = Double.valueOf(optDouble2);
                }
                this.f25725n = d10;
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("error parsing impression " + e10.getMessage());
            }
        }
    }
}
