package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzavy implements Runnable {
    final /* synthetic */ zzawb zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzavy(zzawb zzawbVar) {
        this.zza = zzawbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzt();
    }
}
