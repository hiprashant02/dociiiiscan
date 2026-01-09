package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdun implements Runnable {
    public final /* synthetic */ zzduo zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdun(zzduo zzduoVar, String str) {
        this.zza = zzduoVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzduo.zzh(this.zza, this.zzb);
    }
}
