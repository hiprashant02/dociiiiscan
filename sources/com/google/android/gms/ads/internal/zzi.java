package com.google.android.gms.ads.internal;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzi implements Runnable {
    public final /* synthetic */ zzk zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzi(zzk zzkVar, boolean z10) {
        this.zza = zzkVar;
        this.zzb = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzk.zzc(this.zza, this.zzb);
    }
}
