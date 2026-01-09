package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.concurrent.Callable;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdyi implements Callable {
    public final /* synthetic */ zzbuy zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;
    public final /* synthetic */ com.google.common.util.concurrent.f zzd;

    public /* synthetic */ zzdyi(zzbuy zzbuyVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, com.google.common.util.concurrent.f fVar3) {
        this.zza = zzbuyVar;
        this.zzb = fVar;
        this.zzc = fVar2;
        this.zzd = fVar3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && (bundle = this.zza.zzm) != null) {
            bundle.putLong(zzdqm.HTTP_RESPONSE_READY.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        return new zzdyt((zzdyx) this.zzb.get(), (JSONObject) this.zzc.get(), (zzbva) this.zzd.get());
    }
}
