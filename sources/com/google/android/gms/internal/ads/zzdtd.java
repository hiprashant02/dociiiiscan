package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtd implements Runnable {
    public final /* synthetic */ zzdti zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzbll zzc;
    public final /* synthetic */ zzfcn zzd;
    public final /* synthetic */ List zze;

    public /* synthetic */ zzdtd(zzdti zzdtiVar, String str, zzbll zzbllVar, zzfcn zzfcnVar, List list) {
        this.zza = zzdtiVar;
        this.zzb = str;
        this.zzc = zzbllVar;
        this.zzd = zzfcnVar;
        this.zze = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdti.zzm(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
