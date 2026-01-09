package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.concurrent.Callable;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdyh implements Callable {
    public final /* synthetic */ com.google.common.util.concurrent.f zza;
    public final /* synthetic */ zzbuy zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;

    public /* synthetic */ zzdyh(com.google.common.util.concurrent.f fVar, zzbuy zzbuyVar, com.google.common.util.concurrent.f fVar2) {
        this.zza = fVar;
        this.zzb = zzbuyVar;
        this.zzc = fVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        zzbva zzbvaVar = (zzbva) this.zza.get();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && (bundle = this.zzb.zzm) != null) {
            bundle.putLong(zzdqm.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzbvaVar.zzc());
            bundle.putLong(zzdqm.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzbvaVar.zzb());
        }
        return new zzdza((JSONObject) this.zzc.get(), zzbvaVar);
    }
}
