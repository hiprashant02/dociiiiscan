package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeab implements zzffu {
    private final zzdzp zza;
    private final zzdzt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeab(zzdzp zzdzpVar, zzdzt zzdztVar) {
        this.zza = zzdzpVar;
        this.zzb = zzdztVar;
    }

    @Override // com.google.android.gms.internal.ads.zzffu
    public final void zzd(zzffn zzffnVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgi)).booleanValue() && zzffn.RENDERER == zzffnVar) {
            zzdzp zzdzpVar = this.zza;
            if (zzdzpVar.zzc() != 0) {
                zzdzpVar.zzf(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - zzdzpVar.zzc());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzffu
    public final void zzdB(zzffn zzffnVar, String str, Throwable th2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgi)).booleanValue() && zzffn.RENDERER == zzffnVar) {
            zzdzp zzdzpVar = this.zza;
            if (zzdzpVar.zzc() != 0) {
                zzdzpVar.zzf(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - zzdzpVar.zzc());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzffu
    public final void zzdC(zzffn zzffnVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgi)).booleanValue()) {
            if (zzffn.RENDERER == zzffnVar) {
                this.zza.zzg(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
            } else if (zzffn.PRELOADED_LOADER != zzffnVar && zzffn.SERVER_TRANSACTION != zzffnVar) {
            } else {
                zzdzp zzdzpVar = this.zza;
                zzdzpVar.zzh(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
                zzdzt zzdztVar = this.zzb;
                zzdztVar.zza.zza(new zzdzs(zzdztVar, zzdzpVar.zzd()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzffu
    public final void zzdA(zzffn zzffnVar, String str) {
    }
}
