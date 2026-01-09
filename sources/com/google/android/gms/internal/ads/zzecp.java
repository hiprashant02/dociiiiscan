package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzecp implements zzftl {
    public final /* synthetic */ zzcel zza;
    public final /* synthetic */ zzfau zzb;
    public final /* synthetic */ zzcnk zzc;

    public /* synthetic */ zzecp(zzecq zzecqVar, zzcel zzcelVar, zzfau zzfauVar, zzcnk zzcnkVar) {
        this.zza = zzcelVar;
        this.zzb = zzfauVar;
        this.zzc = zzcnkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        zzcel zzcelVar = this.zza;
        if (this.zzb.zzM) {
            zzcelVar.zzah();
        }
        zzcnk zzcnkVar = this.zzc;
        zzcelVar.zzab();
        zzcelVar.onPause();
        return zzcnkVar.zza();
    }
}
