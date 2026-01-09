package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzld implements Runnable {
    public final /* synthetic */ zzlh zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zzup zzc;
    public final /* synthetic */ zzuu zzd;
    public final /* synthetic */ IOException zze;
    public final /* synthetic */ boolean zzf;

    public /* synthetic */ zzld(zzlh zzlhVar, Pair pair, zzup zzupVar, zzuu zzuuVar, IOException iOException, boolean z10) {
        this.zza = zzlhVar;
        this.zzb = pair;
        this.zzc = zzupVar;
        this.zzd = zzuuVar;
        this.zze = iOException;
        this.zzf = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmg zzmgVar;
        Pair pair = this.zzb;
        zzmgVar = this.zza.zza.zzh;
        zzmgVar.zzaj(((Integer) pair.first).intValue(), (zzuy) pair.second, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
