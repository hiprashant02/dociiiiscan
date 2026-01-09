package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabm implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzabm(zzabr zzabrVar, Exception exc) {
        this.zza = zzabrVar;
        this.zzb = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zza(this.zza, this.zzb);
    }
}
