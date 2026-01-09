package com.google.android.gms.internal.ads;

import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbmk implements zzcgc {
    public final /* synthetic */ zzbms zza;

    public /* synthetic */ zzbmk(zzbms zzbmsVar) {
        this.zza = zzbmsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgc
    public final void zza() {
        long currentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
        zzbms zzbmsVar = this.zza;
        long j10 = zzbmsVar.zzc;
        ArrayList arrayList = zzbmsVar.zzb;
        arrayList.add(Long.valueOf(currentTimeMillis - j10));
        String valueOf = String.valueOf(arrayList.get(0));
        com.google.android.gms.ads.internal.util.zze.zza("LoadNewJavascriptEngine(onEngLoaded) latency is " + valueOf + " ms.");
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new zzbmt(zzbmsVar.zza, zzbmsVar.zzd, zzbmsVar.zze, arrayList, j10), (long) ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzc)).intValue());
    }
}
