package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzqo implements Runnable {
    public final /* synthetic */ zzqc zza;
    public final /* synthetic */ zzpz zzb;

    public /* synthetic */ zzqo(zzqc zzqcVar, zzpz zzpzVar) {
        this.zza = zzqcVar;
        this.zzb = zzpzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx zzpxVar;
        zzpxVar = ((zzrj) this.zza).zza.zzc;
        zzpxVar.zzp(this.zzb);
    }
}
