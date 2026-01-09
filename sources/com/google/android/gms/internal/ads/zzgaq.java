package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzgaq implements Runnable {
    public final /* synthetic */ zzgas zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;

    public /* synthetic */ zzgaq(zzgas zzgasVar, int i10, com.google.common.util.concurrent.f fVar) {
        this.zza = zzgasVar;
        this.zzb = i10;
        this.zzc = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgas.zzf(this.zza, this.zzb, this.zzc);
    }
}
