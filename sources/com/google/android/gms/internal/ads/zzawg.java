package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzawg implements Runnable {
    final /* synthetic */ zzawi zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzawg(zzawi zzawiVar) {
        this.zza = zzawiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf();
    }
}
