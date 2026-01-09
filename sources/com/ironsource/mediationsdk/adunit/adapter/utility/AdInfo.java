package com.ironsource.mediationsdk.adunit.adapter.utility;

import com.ironsource.bm;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class AdInfo {
    private final ImpressionData mImpressionData;
    private final bm mLoadArmData;

    public AdInfo() {
        this.mImpressionData = null;
        this.mLoadArmData = null;
    }

    public String getAb() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getAb() != null) {
            return this.mImpressionData.getAb();
        }
        return "";
    }

    public String getAdNetwork() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getAdNetwork() != null) {
            return this.mImpressionData.getAdNetwork();
        }
        return "";
    }

    public String getAdUnit() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getAdUnit() != null) {
            return this.mImpressionData.getAdUnit();
        }
        return "";
    }

    public String getAuctionId() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getAuctionId() != null) {
            return this.mImpressionData.getAuctionId();
        }
        return "";
    }

    public String getCountry() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getCountry() != null) {
            return this.mImpressionData.getCountry();
        }
        return "";
    }

    public String getEncryptedCPM() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getEncryptedCPM() != null) {
            return this.mImpressionData.getEncryptedCPM();
        }
        return "";
    }

    public String getInstanceId() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getInstanceId() != null) {
            return this.mImpressionData.getInstanceId();
        }
        return "";
    }

    public String getInstanceName() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getInstanceName() != null) {
            return this.mImpressionData.getInstanceName();
        }
        return "";
    }

    public Double getLifetimeRevenue() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getLifetimeRevenue() != null) {
            return this.mImpressionData.getLifetimeRevenue();
        }
        return Double.valueOf(0.0d);
    }

    public String getPrecision() {
        bm bmVar = this.mLoadArmData;
        if (bmVar != null) {
            return bmVar.c();
        }
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getPrecision() != null) {
            return this.mImpressionData.getPrecision();
        }
        return "";
    }

    public Double getRevenue() {
        bm bmVar = this.mLoadArmData;
        if (bmVar != null) {
            return Double.valueOf(bmVar.d());
        }
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getRevenue() != null) {
            return this.mImpressionData.getRevenue();
        }
        return Double.valueOf(0.0d);
    }

    public String getSegmentName() {
        ImpressionData impressionData = this.mImpressionData;
        if (impressionData != null && impressionData.getSegmentName() != null) {
            return this.mImpressionData.getSegmentName();
        }
        return "";
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auctionId", getAuctionId());
            jSONObject.put("adUnit", getAdUnit());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, getCountry());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_ABTEST, getAb());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_SEGMENT_NAME, getSegmentName());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_AD_NETWORK, getAdNetwork());
            jSONObject.put("instanceName", getInstanceName());
            jSONObject.put("instanceId", getInstanceId());
            jSONObject.put("revenue", getRevenue());
            jSONObject.put("precision", getPrecision());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_LIFETIME_REVENUE, getLifetimeRevenue());
            jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_ENCRYPTED_CPM, getEncryptedCPM());
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("error while parsing ad info " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    public AdInfo(ImpressionData impressionData) {
        this.mImpressionData = impressionData;
        this.mLoadArmData = null;
    }

    public AdInfo(ImpressionData impressionData, bm bmVar) {
        this.mImpressionData = impressionData;
        this.mLoadArmData = bmVar;
    }
}
