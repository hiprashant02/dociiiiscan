package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeeb implements zzftl {
    public final /* synthetic */ zzcel zza;
    public final /* synthetic */ zzfau zzb;
    public final /* synthetic */ zzdeb zzc;

    public /* synthetic */ zzeeb(zzeed zzeedVar, zzcel zzcelVar, zzfau zzfauVar, zzdeb zzdebVar) {
        this.zza = zzcelVar;
        this.zzb = zzfauVar;
        this.zzc = zzdebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        zzcel zzcelVar = this.zza;
        if (this.zzb.zzM) {
            zzcelVar.zzah();
        }
        zzdeb zzdebVar = this.zzc;
        zzcelVar.zzab();
        zzcelVar.onPause();
        return zzdebVar.zzg();
    }
}
