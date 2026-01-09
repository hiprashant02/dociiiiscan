package com.google.android.gms.ads;

import com.google.android.gms.ads.internal.client.zzeh;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ AdLoader zza;
    public final /* synthetic */ zzeh zzb;

    public /* synthetic */ zza(AdLoader adLoader, zzeh zzehVar) {
        this.zza = adLoader;
        this.zzb = zzehVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdLoader.zza(this.zza, this.zzb);
    }
}
