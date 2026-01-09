package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabq implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzabq(zzabr zzabrVar, String str) {
        this.zza = zzabrVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzb(this.zza, this.zzb);
    }
}
