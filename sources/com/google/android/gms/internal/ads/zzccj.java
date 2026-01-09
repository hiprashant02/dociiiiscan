package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzccj implements Runnable {
    final /* synthetic */ zzcck zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzccj(zzcck zzcckVar) {
        this.zza = zzcckVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzv.zzz().zzc(this.zza);
    }
}
