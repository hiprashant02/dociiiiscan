package com.google.android.gms.internal.ads;

import android.util.Pair;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzlf implements Runnable {
    public final /* synthetic */ zzlh zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zzuu zzc;

    public /* synthetic */ zzlf(zzlh zzlhVar, Pair pair, zzuu zzuuVar) {
        this.zza = zzlhVar;
        this.zzb = pair;
        this.zzc = zzuuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmg zzmgVar;
        Pair pair = this.zzb;
        zzmgVar = this.zza.zza.zzh;
        zzmgVar.zzag(((Integer) pair.first).intValue(), (zzuy) pair.second, this.zzc);
    }
}
