package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdpc implements zzbbf {
    public final /* synthetic */ zzbbn.zza.EnumC0321zza zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzbbn.zzar zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzdpc(zzbbn.zza.EnumC0321zza enumC0321zza, String str, zzbbn.zzar zzarVar, String str2) {
        this.zza = enumC0321zza;
        this.zzb = str;
        this.zzc = zzarVar;
        this.zzd = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzbbf
    public final void zza(zzbbn.zzt.zza zzaVar) {
        zzbbn.zza.zzb zzbM = zzaVar.zze().zzbM();
        zzbM.zzH(this.zza);
        zzaVar.zzG(zzbM);
        zzbbn.zzm.zza zzbM2 = zzaVar.zzg().zzbM();
        zzbM2.zzm(this.zzb);
        zzbM2.zzw(this.zzc);
        zzaVar.zzK(zzbM2);
        zzaVar.zzO(this.zzd);
    }
}
