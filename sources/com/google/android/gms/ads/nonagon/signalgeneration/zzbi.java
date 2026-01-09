package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbuy;
import com.google.android.gms.internal.ads.zzdwi;
import com.google.android.gms.internal.ads.zzgaz;
import com.google.android.gms.internal.ads.zzgbs;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzbi implements zzgaz {
    private final Executor zza;
    private final zzdwi zzb;

    public zzbi(Executor executor, zzdwi zzdwiVar) {
        this.zza = executor;
        this.zzb = zzdwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final /* bridge */ /* synthetic */ f zza(Object obj) {
        zzbuy zzbuyVar = (zzbuy) obj;
        return zzgbs.zzn(this.zzb.zzc(zzbuyVar), new zzbh(zzbuyVar), this.zza);
    }
}
