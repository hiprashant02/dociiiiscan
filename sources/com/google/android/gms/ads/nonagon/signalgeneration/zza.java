package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbym;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ zzb zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzau zzc;
    public final /* synthetic */ zzbym zzd;

    public /* synthetic */ zza(zzb zzbVar, String str, zzau zzauVar, zzbym zzbymVar) {
        this.zza = zzbVar;
        this.zzb = str;
        this.zzc = zzauVar;
        this.zzd = zzbymVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzb.zzc(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
