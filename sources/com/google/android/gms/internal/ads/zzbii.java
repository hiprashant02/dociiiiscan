package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbii implements zzbjj {
    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        boolean z10;
        zzcfs zzcfsVar = (zzcfs) obj;
        zzbjj zzbjjVar = zzbji.zza;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzio)).booleanValue()) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("canOpenAppGmsgHandler disabled.");
            return;
        }
        String str = (String) map.get(b9.h.V);
        if (TextUtils.isEmpty(str)) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Package name missing in canOpenApp GMSG.");
            return;
        }
        HashMap hashMap = new HashMap();
        if (zzcfsVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        hashMap.put(str, valueOf);
        com.google.android.gms.ads.internal.util.zze.zza("/canOpenApp;" + str + AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER + valueOf);
        ((zzbme) zzcfsVar).zzd("openableApp", hashMap);
    }
}
