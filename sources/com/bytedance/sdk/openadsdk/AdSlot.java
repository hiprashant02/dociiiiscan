package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import w3.b;
/* loaded from: classes.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private int AC;
    private String ACI;
    private String BOt;
    private String FtF;
    private Bundle Gn;
    private boolean ISU;
    private int KN;
    private float LbE;
    private int QM;
    private float QlQ;
    private String Ry;
    private boolean VgX;

    /* renamed from: bi  reason: collision with root package name */
    private Map<String, Object> f10743bi;
    private int eJ;
    private boolean fzd;
    private String jC;
    private String jOT;

    /* renamed from: kj  reason: collision with root package name */
    private String f10744kj;

    /* renamed from: kp  reason: collision with root package name */
    private int f10745kp;
    private int pIU;
    private String pjf;
    private JSONArray qv;

    /* renamed from: ri  reason: collision with root package name */
    private int f10746ri;
    private int tU;
    private String utO;
    private String vv;
    private boolean yN;
    private int zJ;

    public static int getPosition(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3 && i10 != 4 && i10 != 7 && i10 != 8) {
            return 3;
        }
        return 5;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int optInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int optInt2 = jSONObject.optInt("mImgAcceptedHeight", Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE);
            double optDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double optDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(optInt, optInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(optDouble).floatValue(), Double.valueOf(optDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
        } catch (Exception unused) {
        }
        AdSlot build = builder.build();
        build.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return build;
    }

    public int getAdCount() {
        return this.KN;
    }

    public String getAdId() {
        return this.pjf;
    }

    public String getBidAdm() {
        return this.f10744kj;
    }

    public JSONArray getBiddingTokens() {
        return this.qv;
    }

    public String getCodeId() {
        return this.Ry;
    }

    public String getCreativeId() {
        return this.FtF;
    }

    public int getDurationSlotType() {
        return this.pIU;
    }

    public float getExpressViewAcceptedHeight() {
        return this.QlQ;
    }

    public float getExpressViewAcceptedWidth() {
        return this.LbE;
    }

    public String getExt() {
        return this.ACI;
    }

    public int getImgAcceptedHeight() {
        return this.zJ;
    }

    public int getImgAcceptedWidth() {
        return this.tU;
    }

    public int getIsRotateBanner() {
        return this.f10746ri;
    }

    public String getLinkId() {
        return this.utO;
    }

    public String getMediaExtra() {
        return this.BOt;
    }

    public int getNativeAdType() {
        return this.AC;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.Gn;
    }

    public Map<String, Object> getRequestExtraMap() {
        return this.f10743bi;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.QM;
    }

    @Deprecated
    public String getRewardName() {
        return this.jC;
    }

    public int getRotateOrder() {
        return this.f10745kp;
    }

    public int getRotateTime() {
        return this.eJ;
    }

    public String getUserData() {
        return this.vv;
    }

    public String getUserID() {
        return this.jOT;
    }

    public boolean isAutoPlay() {
        return this.yN;
    }

    public boolean isExpressAd() {
        return this.fzd;
    }

    public boolean isPreload() {
        return this.VgX;
    }

    public boolean isSupportDeepLink() {
        return this.ISU;
    }

    public void setAdCount(int i10) {
        this.KN = i10;
    }

    public void setBiddingTokens(JSONArray jSONArray) {
        this.qv = jSONArray;
    }

    public void setDurationSlotType(int i10) {
        this.pIU = i10;
    }

    public void setIsRotateBanner(int i10) {
        this.f10746ri = i10;
    }

    public void setNativeAdType(int i10) {
        this.AC = i10;
    }

    public void setPreload(boolean z10) {
        this.VgX = z10;
    }

    public void setRotateOrder(int i10) {
        this.f10745kp = i10;
    }

    public void setRotateTime(int i10) {
        this.eJ = i10;
    }

    public void setUserData(String str) {
        this.vv = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.Ry);
            jSONObject.put("mAdCount", this.KN);
            jSONObject.put("mIsAutoPlay", this.yN);
            jSONObject.put("mImgAcceptedWidth", this.tU);
            jSONObject.put("mImgAcceptedHeight", this.zJ);
            jSONObject.put("mExpressViewAcceptedWidth", this.LbE);
            jSONObject.put("mExpressViewAcceptedHeight", this.QlQ);
            jSONObject.put("mSupportDeepLink", this.ISU);
            jSONObject.put("mRewardName", this.jC);
            jSONObject.put("mRewardAmount", this.QM);
            jSONObject.put("mMediaExtra", this.BOt);
            jSONObject.put("mUserID", this.jOT);
            jSONObject.put("mNativeAdType", this.AC);
            jSONObject.put("mIsExpressAd", this.fzd);
            jSONObject.put("mAdId", this.pjf);
            jSONObject.put("mCreativeId", this.FtF);
            jSONObject.put("mExt", this.ACI);
            jSONObject.put("mBidAdm", this.f10744kj);
            jSONObject.put("mUserData", this.vv);
            jSONObject.put("mDurationSlotType", this.pIU);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private AdSlot() {
        this.yN = true;
        this.fzd = false;
        this.f10746ri = 0;
        this.eJ = 0;
        this.f10745kp = 0;
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private float AC;
        private String ACI;
        private int BOt;
        private String FtF;
        private String Ry;
        private Bundle eJ;
        private String fzd;
        private String jC;
        private float jOT;

        /* renamed from: kj  reason: collision with root package name */
        private String f10747kj;

        /* renamed from: kp  reason: collision with root package name */
        private String f10748kp;
        private int pIU;
        private String pjf;
        private boolean yN;
        private int tU = 640;
        private int zJ = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private final boolean LbE = true;
        private int QlQ = 1;
        private final String KN = "";
        private final int ISU = 0;
        private String QM = "defaultUser";
        private boolean vv = true;

        /* renamed from: ri  reason: collision with root package name */
        private Map<String, Object> f10749ri = null;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.Ry = this.Ry;
            adSlot.KN = this.QlQ;
            adSlot.ISU = true;
            adSlot.tU = this.tU;
            adSlot.zJ = this.zJ;
            float f10 = this.jOT;
            if (f10 <= 0.0f) {
                adSlot.LbE = this.tU;
                adSlot.QlQ = this.zJ;
            } else {
                adSlot.LbE = f10;
                adSlot.QlQ = this.AC;
            }
            adSlot.jC = "";
            adSlot.QM = 0;
            adSlot.BOt = this.jC;
            adSlot.jOT = this.QM;
            adSlot.AC = this.BOt;
            adSlot.yN = this.vv;
            adSlot.fzd = this.yN;
            adSlot.f10744kj = this.fzd;
            adSlot.pjf = this.f10747kj;
            adSlot.FtF = this.pjf;
            adSlot.ACI = this.FtF;
            adSlot.vv = this.ACI;
            adSlot.f10743bi = this.f10749ri;
            adSlot.utO = this.f10748kp;
            adSlot.pIU = this.pIU;
            return adSlot;
        }

        public Builder isExpressAd(boolean z10) {
            this.yN = z10;
            return this;
        }

        public Builder setAdCount(int i10) {
            if (i10 <= 0) {
                i10 = 1;
            }
            if (i10 > 20) {
                i10 = 20;
            }
            this.QlQ = i10;
            return this;
        }

        public Builder setAdId(String str) {
            this.f10747kj = str;
            return this;
        }

        public Builder setCodeId(String str) {
            this.Ry = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.pjf = str;
            return this;
        }

        public Builder setDurationSlotType(int i10) {
            this.pIU = i10;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f10, float f11) {
            this.jOT = f10;
            this.AC = f11;
            return this;
        }

        public Builder setExt(String str) {
            this.FtF = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i10, int i11) {
            this.tU = i10;
            this.zJ = i11;
            return this;
        }

        public Builder setIsAutoPlay(boolean z10) {
            this.vv = z10;
            return this;
        }

        public Builder setLinkId(String str) {
            this.f10748kp = str;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.jC = str;
            return this;
        }

        public Builder setNativeAdType(int i10) {
            this.BOt = i10;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle bundle) {
            this.eJ = bundle;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.f10749ri = map;
            return this;
        }

        public Builder setUserData(String str) {
            this.ACI = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.QM = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (AC.LbE()) {
                b.a(str);
            }
            this.fzd = str;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i10) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean z10) {
            return this;
        }
    }
}
