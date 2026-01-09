package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzegr implements zzftl {
    public final /* synthetic */ zzcel zza;
    public final /* synthetic */ zzfau zzb;
    public final /* synthetic */ zzdnj zzc;

    public /* synthetic */ zzegr(zzegx zzegxVar, zzcel zzcelVar, zzfau zzfauVar, zzdnj zzdnjVar) {
        this.zza = zzcelVar;
        this.zzb = zzfauVar;
        this.zzc = zzdnjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        zzcel zzcelVar = this.zza;
        if (this.zzb.zzM) {
            zzcelVar.zzah();
        }
        zzdnj zzdnjVar = this.zzc;
        zzcelVar.zzab();
        zzcelVar.onPause();
        return zzdnjVar.zzi();
    }
}
