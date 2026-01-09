package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzde implements Runnable {
    public final /* synthetic */ zzdf zza;
    public final /* synthetic */ Object zzb;

    public /* synthetic */ zzde(zzdf zzdfVar, Object obj) {
        this.zza = zzdfVar;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdf.zza(this.zza, this.zzb);
    }
}
