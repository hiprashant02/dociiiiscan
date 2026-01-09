package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdsy implements Runnable {
    public final /* synthetic */ zzdti zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ zzbzp zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ long zze;
    public final /* synthetic */ zzfgc zzf;

    public /* synthetic */ zzdsy(zzdti zzdtiVar, Object obj, zzbzp zzbzpVar, String str, long j10, zzfgc zzfgcVar) {
        this.zza = zzdtiVar;
        this.zzb = obj;
        this.zzc = zzbzpVar;
        this.zzd = str;
        this.zze = j10;
        this.zzf = zzfgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdti.zzi(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
