package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzess implements zzesv {
    private final zzgcd zza;
    private final Context zzb;

    public zzess(zzgcd zzgcdVar, Context context) {
        this.zza = zzgcdVar;
        this.zzb = context;
    }

    public static /* synthetic */ zzesr zzc(zzess zzessVar) {
        zzbbz zzbbzVar = zzbci.zzge;
        return new zzesr(com.google.android.gms.ads.internal.util.zzad.zzb(zzessVar.zzb, (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)));
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 37;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzesq(this));
    }
}
