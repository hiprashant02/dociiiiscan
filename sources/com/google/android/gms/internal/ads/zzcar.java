package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzcar implements Runnable {
    final /* synthetic */ zzcau zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcar(zzcau zzcauVar) {
        this.zza = zzcauVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzK("surfaceCreated", new String[0]);
    }
}
