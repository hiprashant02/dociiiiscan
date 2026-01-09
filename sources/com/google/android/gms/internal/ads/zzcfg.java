package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfg implements zzbbf {
    public final /* synthetic */ boolean zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzcfg(boolean z10, int i10) {
        this.zza = z10;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzbbf
    public final void zza(zzbbn.zzt.zza zzaVar) {
        int i10 = zzcfk.zza;
        zzbbn.zzbl.zza zzb = zzbbn.zzbl.zzb();
        boolean zzf = zzb.zzf();
        boolean z10 = this.zza;
        if (zzf != z10) {
            zzb.zzd(z10);
        }
        zzb.zze(this.zzb);
        zzaVar.zzab(zzb.zzbr());
    }
}
