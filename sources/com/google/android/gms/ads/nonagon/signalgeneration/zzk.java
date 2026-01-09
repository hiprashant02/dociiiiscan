package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzk implements Runnable {
    public final /* synthetic */ zzo zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ Pair zzc;

    public /* synthetic */ zzk(zzo zzoVar, Object obj, Pair pair) {
        this.zza = zzoVar;
        this.zzb = obj;
        this.zzc = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzo.zzb(this.zza, this.zzb, this.zzc);
    }
}
