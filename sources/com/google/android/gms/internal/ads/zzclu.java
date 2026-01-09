package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzclu implements Runnable {
    public final /* synthetic */ zzclw zza;
    public final /* synthetic */ Throwable zzb;
    public final /* synthetic */ zzfio zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv zze;

    public /* synthetic */ zzclu(zzclw zzclwVar, Throwable th2, zzfio zzfioVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.zza = zzclwVar;
        this.zzb = th2;
        this.zzc = zzfioVar;
        this.zzd = str;
        this.zze = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkt)).booleanValue();
        zzclw zzclwVar = this.zza;
        Throwable th2 = this.zzb;
        if (booleanValue) {
            zzclx zzclxVar = zzclwVar.zzd;
            context2 = zzclxVar.zzc;
            zzbtx zzc = zzbtv.zzc(context2);
            zzclxVar.zzb = zzc;
            zzc.zzh(th2, "AttributionReporting.registerSourceAndPingClickUrl");
        } else {
            zzclx zzclxVar2 = zzclwVar.zzd;
            context = zzclxVar2.zzc;
            zzbtx zza = zzbtv.zza(context);
            zzclxVar2.zza = zza;
            zza.zzh(th2, "AttributionReportingSampled.registerSourceAndPingClickUrl");
        }
        com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.zze;
        this.zzc.zzd(this.zzd, zzvVar, null, null);
    }
}
