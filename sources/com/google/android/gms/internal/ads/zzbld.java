package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbld implements Runnable {
    final /* synthetic */ zzblg zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbld(zzblg zzblgVar) {
        this.zza = zzblgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzblg.zzc(this.zza);
    }
}
