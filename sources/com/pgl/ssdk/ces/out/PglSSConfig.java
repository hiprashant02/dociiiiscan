package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;
/* loaded from: classes3.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final int OVREGION_TYPE_CN = 2;
    public static final int OVREGION_TYPE_SG = 0;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* renamed from: a  reason: collision with root package name */
    private final int f40491a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40492b;

    /* renamed from: c  reason: collision with root package name */
    private String f40493c;

    /* renamed from: d  reason: collision with root package name */
    private String f40494d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, Object> f40495e;

    /* renamed from: f  reason: collision with root package name */
    private String f40496f;

    /* renamed from: g  reason: collision with root package name */
    private String f40497g;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f40498a;

        /* renamed from: b  reason: collision with root package name */
        private int f40499b = -1;

        /* renamed from: c  reason: collision with root package name */
        private int f40500c = 0;

        /* renamed from: d  reason: collision with root package name */
        private String f40501d;

        public PglSSConfig build() {
            if (!TextUtils.isEmpty(this.f40498a)) {
                int i10 = this.f40499b;
                if (i10 == 2 || i10 == 1 || i10 == 0) {
                    int i11 = this.f40500c;
                    if (i11 == 0 || i11 == 1) {
                        return new PglSSConfig(this.f40498a, i10, i11, this.f40501d);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }

        public Builder setAdsdkVersion(String str) {
            this.f40501d = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f40498a = str;
            return this;
        }

        public Builder setCollectMode(int i10) {
            this.f40500c = i10;
            return this;
        }

        public Builder setOVRegionType(int i10) {
            this.f40499b = i10;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAdSdkVersion() {
        return this.f40494d;
    }

    public String getAppId() {
        return this.f40493c;
    }

    public String getCnReportUrl() {
        return this.f40496f;
    }

    public String getCnTokenUrl() {
        return this.f40497g;
    }

    public int getCollectMode() {
        return this.f40492b;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f40495e;
    }

    public int getOVRegionType() {
        return this.f40491a;
    }

    public void setCnReportUrl(String str) {
        this.f40496f = str;
    }

    public void setCnTokenUrl(String str) {
        this.f40497g = str;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.f40495e = map;
    }

    private PglSSConfig(String str, int i10, int i11, String str2) {
        this.f40493c = str;
        this.f40491a = i10;
        this.f40492b = i11;
        this.f40494d = str2;
    }
}
