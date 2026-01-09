package com.ironsource;

import android.app.Activity;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface uh {

    /* loaded from: classes4.dex */
    public interface a {
        void onNativeAdClicked();

        void onNativeAdLoadFailed(String str);

        void onNativeAdLoadSuccess(sh shVar);

        void onNativeAdShown();
    }

    a a();

    void a(Activity activity, JSONObject jSONObject);

    void a(a aVar);

    void a(vh vhVar);

    sh b();

    void destroy();
}
