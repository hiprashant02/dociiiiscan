package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbuy;
import com.google.android.gms.internal.ads.zzdxr;
import com.google.android.gms.internal.ads.zzgaz;
import com.google.android.gms.internal.ads.zzgbs;
import com.google.common.util.concurrent.f;
import java.io.InputStreamReader;
import org.json.JSONException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzbh implements zzgaz {
    public final /* synthetic */ zzbuy zza;

    public /* synthetic */ zzbh(zzbuy zzbuyVar) {
        this.zza = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final f zza(Object obj) {
        zzdxr zzdxrVar = (zzdxr) obj;
        zzbk zzbkVar = new zzbk(new JsonReader(new InputStreamReader(zzdxrVar.zzb())), zzdxrVar.zza());
        zzbuy zzbuyVar = this.zza;
        try {
            zzbkVar.zzb = com.google.android.gms.ads.internal.client.zzbb.zzb().zzj(zzbuyVar.zza).toString();
        } catch (JSONException unused) {
            zzbkVar.zzb = "{}";
        }
        Bundle bundle = zzbuyVar.zzn;
        if (!bundle.isEmpty()) {
            try {
                zzbkVar.zzc = com.google.android.gms.ads.internal.client.zzbb.zzb().zzj(bundle).toString();
            } catch (JSONException unused2) {
            }
        }
        return zzgbs.zzh(zzbkVar);
    }
}
