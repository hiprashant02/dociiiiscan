package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabn implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ zzhy zzb;

    public /* synthetic */ zzabn(zzabr zzabrVar, zzhy zzhyVar) {
        this.zza = zzabrVar;
        this.zzb = zzhyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzi(this.zza, this.zzb);
    }
}
