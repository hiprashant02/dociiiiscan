package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.spectrum.image.ImageSize;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbig implements zzbjj {
    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        String str;
        zzcfs zzcfsVar = (zzcfs) obj;
        zzbjj zzbjjVar = zzbji.zza;
        String str2 = (String) map.get("urls");
        if (TextUtils.isEmpty(str2)) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URLs missing in canOpenURLs GMSG.");
            return;
        }
        String[] split = str2.split(SchemaConstants.SEPARATOR_COMMA);
        HashMap hashMap = new HashMap();
        PackageManager packageManager = zzcfsVar.getContext().getPackageManager();
        for (String str3 : split) {
            String[] split2 = str3.split(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER, 2);
            String trim = split2[0].trim();
            boolean z10 = true;
            if (split2.length > 1) {
                str = split2[1].trim();
            } else {
                str = "android.intent.action.VIEW";
            }
            if (packageManager.resolveActivity(new Intent(str, Uri.parse(trim)), ImageSize.MAX_IMAGE_SIDE_DIMENSION) == null) {
                z10 = false;
            }
            Boolean valueOf = Boolean.valueOf(z10);
            hashMap.put(str3, valueOf);
            com.google.android.gms.ads.internal.util.zze.zza("/canOpenURLs;" + str3 + AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER + valueOf);
        }
        ((zzbme) zzcfsVar).zzd("openableURLs", hashMap);
    }
}
