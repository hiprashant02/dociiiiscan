package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzclv implements Runnable {
    public final /* synthetic */ zzfio zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv zzc;

    public /* synthetic */ zzclv(zzfio zzfioVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.zza = zzfioVar;
        this.zzb = str;
        this.zzc = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd(this.zzb, this.zzc, null, null);
    }
}
