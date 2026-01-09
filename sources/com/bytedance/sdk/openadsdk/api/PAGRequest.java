package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;
/* loaded from: classes.dex */
public class PAGRequest {
    private String Ry;
    private Map<String, Object> tU;
    private Bundle zJ = null;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.zJ == null) {
            this.zJ = new Bundle();
        }
        this.zJ.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.Ry;
    }

    public Map<String, Object> getExtraInfo() {
        return this.tU;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.zJ;
    }

    public void setAdString(String str) {
        this.Ry = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.tU = map;
    }
}
