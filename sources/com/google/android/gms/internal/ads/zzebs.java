package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebs implements Runnable {
    public final /* synthetic */ zzfjv zza;

    public /* synthetic */ zzebs(zzfjv zzfjvVar) {
        this.zza = zzfjvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue() && zzfjt.zzb()) {
            this.zza.zzc();
        }
    }
}
