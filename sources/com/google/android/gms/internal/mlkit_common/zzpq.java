package com.google.android.gms.internal.mlkit_common;

import rd.b;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpq implements Runnable {
    public final /* synthetic */ zzpr zza;
    public final /* synthetic */ zzpi zzb;
    public final /* synthetic */ zzpt zzc;
    public final /* synthetic */ b zzd;

    public /* synthetic */ zzpq(zzpr zzprVar, zzpi zzpiVar, zzpt zzptVar, b bVar) {
        this.zza = zzprVar;
        this.zzb = zzpiVar;
        this.zzc = zzptVar;
        this.zzd = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
