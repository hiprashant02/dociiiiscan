package com.google.android.gms.internal.ads;

import android.util.Pair;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzlg implements Runnable {
    public final /* synthetic */ zzlh zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zzup zzc;
    public final /* synthetic */ zzuu zzd;

    public /* synthetic */ zzlg(zzlh zzlhVar, Pair pair, zzup zzupVar, zzuu zzuuVar) {
        this.zza = zzlhVar;
        this.zzb = pair;
        this.zzc = zzupVar;
        this.zzd = zzuuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmg zzmgVar;
        Pair pair = this.zzb;
        zzmgVar = this.zza.zza.zzh;
        zzmgVar.zzai(((Integer) pair.first).intValue(), (zzuy) pair.second, this.zzc, this.zzd);
    }
}
