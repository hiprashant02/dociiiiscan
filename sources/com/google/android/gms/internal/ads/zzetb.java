package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzetb implements zzesv {
    private final Context zza;
    private final zzgcd zzb;

    public zzetb(Context context, zzgcd zzgcdVar) {
        this.zza = context;
        this.zzb = zzgcdVar;
    }

    public static /* synthetic */ zzetc zzc(zzetb zzetbVar) {
        Context context = zzetbVar.zza;
        return new zzetc(zzbbs.zzb(context), zzbbs.zza(context));
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 59;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (((Boolean) zzbea.zzb.zze()).booleanValue()) {
            return this.zzb.zzb(new zzeta(this));
        }
        return zzgbs.zzh(new zzetc(-1, -1));
    }
}
