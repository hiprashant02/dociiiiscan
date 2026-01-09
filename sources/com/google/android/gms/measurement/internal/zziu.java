package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final class zziu implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzlc zzc;
    final /* synthetic */ zzjs zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zziu(zzjs zzjsVar, zzq zzqVar, boolean z10, zzlc zzlcVar) {
        this.zzd = zzjsVar;
        this.zza = zzqVar;
        this.zzb = z10;
        this.zzc = zzlcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        zzlc zzlcVar;
        zzjs zzjsVar = this.zzd;
        zzeeVar = zzjsVar.zzb;
        if (zzeeVar == null) {
            zzjsVar.zzs.zzay().zzd().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        zzjs zzjsVar2 = this.zzd;
        if (this.zzb) {
            zzlcVar = null;
        } else {
            zzlcVar = this.zzc;
        }
        zzjsVar2.zzD(zzeeVar, zzlcVar, this.zza);
        this.zzd.zzQ();
    }
}
