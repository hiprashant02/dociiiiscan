package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdrk implements Runnable {
    public final /* synthetic */ zzdrn zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdrk(zzdrn zzdrnVar, String str) {
        this.zza = zzdrnVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.zza(this.zzb);
    }
}
