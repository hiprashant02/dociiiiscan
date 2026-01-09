package com.vungle.ads.internal.network;

import androidx.annotation.Keep;
import com.vungle.ads.internal.model.ConfigPayload;
import java.util.Map;
import okhttp3.RequestBody;
/* compiled from: VungleApi.kt */
@Keep
/* loaded from: classes5.dex */
public interface VungleApi {
    a<com.vungle.ads.internal.model.a> ads(String str, String str2, com.vungle.ads.internal.model.e eVar);

    a<ConfigPayload> config(String str, String str2, com.vungle.ads.internal.model.e eVar);

    a<Void> pingTPAT(String str, String str2, HttpMethod httpMethod, Map<String, String> map, RequestBody requestBody);

    a<Void> ri(String str, String str2, com.vungle.ads.internal.model.e eVar);

    a<Void> sendAdMarkup(String str, RequestBody requestBody);

    a<Void> sendErrors(String str, String str2, RequestBody requestBody);

    a<Void> sendMetrics(String str, String str2, RequestBody requestBody);
}
