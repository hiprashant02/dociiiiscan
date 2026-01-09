package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeim implements Runnable {
    public final /* synthetic */ zzein zza;

    public /* synthetic */ zzeim(zzein zzeinVar) {
        this.zza = zzeinVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.zzf.execute(new zzeil(this.zza));
    }
}
