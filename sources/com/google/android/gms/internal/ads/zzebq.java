package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebq implements Runnable {
    public final /* synthetic */ zzfkg zza;
    public final /* synthetic */ zzcfc zzb;

    public /* synthetic */ zzebq(zzfkg zzfkgVar, zzcfc zzcfcVar) {
        this.zza = zzfkgVar;
        this.zzb = zzcfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg(this.zzb);
    }
}
