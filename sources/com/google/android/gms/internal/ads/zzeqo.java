package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeqo implements zzesv {
    private final zzgcd zza;
    private final zzdud zzb;

    public zzeqo(zzgcd zzgcdVar, zzdud zzdudVar) {
        this.zza = zzgcdVar;
        this.zzb = zzdudVar;
    }

    public static /* synthetic */ zzeqp zzc(zzeqo zzeqoVar) {
        zzdud zzdudVar = zzeqoVar.zzb;
        return new zzeqp(zzdudVar.zzc(), zzdudVar.zzr(), com.google.android.gms.ads.internal.zzv.zzt().zzl(), zzdudVar.zzp(), zzdudVar.zzs());
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 23;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzeqn(this));
    }
}
