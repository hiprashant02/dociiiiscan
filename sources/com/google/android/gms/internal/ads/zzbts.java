package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbts implements Runnable {
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbts(com.google.android.gms.ads.internal.util.client.zzu zzuVar, String str) {
        this.zza = zzuVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zzb);
    }
}
