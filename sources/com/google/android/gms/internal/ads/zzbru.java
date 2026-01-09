package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbru implements Runnable {
    public final /* synthetic */ zzbrw zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzbru(zzbrw zzbrwVar, boolean z10) {
        this.zza = zzbrwVar;
        this.zzb = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrw.zza(this.zza, this.zzb);
    }
}
