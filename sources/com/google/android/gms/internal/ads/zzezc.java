package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzezc implements zzexy {
    public final /* synthetic */ zzbvk zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzezc(zzbvk zzbvkVar, String str, String str2) {
        this.zza = zzbvkVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzexy
    public final void zza(Object obj) {
        zzbvk zzbvkVar = this.zza;
        ((zzbwl) obj).zze(new zzbwu(zzbvkVar.zzc(), zzbvkVar.zzb()), this.zzb, this.zzc);
    }
}
