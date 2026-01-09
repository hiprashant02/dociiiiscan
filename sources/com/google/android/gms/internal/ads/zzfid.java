package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfid implements Callable {
    public final /* synthetic */ zzfif zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzfid(zzfif zzfifVar, String str) {
        this.zza = zzfifVar;
        this.zzb = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        com.google.android.gms.ads.internal.util.client.zzt zza;
        zza = this.zza.zzb.zza(this.zzb);
        return zza;
    }
}
