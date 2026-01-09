package com.google.android.gms.internal.ads;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdyf implements zzgaz {
    public final /* synthetic */ zzety zza;
    public final /* synthetic */ zzbuy zzb;

    public /* synthetic */ zzdyf(zzety zzetyVar, zzbuy zzbuyVar) {
        this.zza = zzetyVar;
        this.zzb = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return this.zza.zzb().zza(com.google.android.gms.ads.internal.client.zzbb.zzb().zzj((Bundle) obj), this.zzb.zzm, false);
    }
}
