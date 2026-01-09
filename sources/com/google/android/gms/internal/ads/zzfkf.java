package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import b2.k;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfkf implements k.b {
    final /* synthetic */ zzfkg zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfkf(zzfkg zzfkgVar) {
        this.zza = zzfkgVar;
    }

    @Override // b2.k.b
    public final void onPostMessage(WebView webView, b2.g gVar, Uri uri, boolean z10, b2.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject(gVar.b());
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (!string.equals("startSession")) {
                if (!string.equals("finishSession")) {
                    zzfjs.zza.booleanValue();
                    return;
                } else {
                    zzfkg.zzc(this.zza, string2);
                    return;
                }
            }
            zzfkg.zze(this.zza, string2);
        } catch (JSONException e10) {
            zzflo.zza("Error parsing JS message in JavaScriptSessionService.", e10);
        }
    }
}
