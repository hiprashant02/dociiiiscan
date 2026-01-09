package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzegz implements Runnable {
    public final /* synthetic */ zzeha zza;
    public final /* synthetic */ zzfbg zzb;
    public final /* synthetic */ zzfau zzc;
    public final /* synthetic */ zzeci zzd;

    public /* synthetic */ zzegz(zzeha zzehaVar, zzfbg zzfbgVar, zzfau zzfauVar, zzeci zzeciVar) {
        this.zza = zzehaVar;
        this.zzb = zzfbgVar;
        this.zzc = zzfauVar;
        this.zzd = zzeciVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzehd zzehdVar = this.zza.zzd;
        zzehd.zze(this.zzb, this.zzc, this.zzd);
    }
}
