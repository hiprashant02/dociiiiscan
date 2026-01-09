package com.bytedance.adsdk.tU.LbE;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.net.HttpURLConnection;
import java.net.URL;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class tU implements KN {
    @Override // com.bytedance.adsdk.tU.LbE.KN
    public LbE Ry(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new Ry(httpURLConnection);
    }
}
