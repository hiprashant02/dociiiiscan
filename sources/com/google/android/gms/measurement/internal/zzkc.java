package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzkc implements Runnable {
    public final /* synthetic */ zzkd zza;

    public /* synthetic */ zzkc(zzkd zzkdVar) {
        this.zza = zzkdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkd zzkdVar = this.zza;
        zzke zzkeVar = zzkdVar.zzc;
        long j10 = zzkdVar.zza;
        long j11 = zzkdVar.zzb;
        zzkeVar.zza.zzg();
        zzkeVar.zza.zzs.zzay().zzc().zza("Application going to the background");
        zzkeVar.zza.zzs.zzm().zzl.zza(true);
        Bundle bundle = new Bundle();
        if (!zzkeVar.zza.zzs.zzf().zzu()) {
            zzkeVar.zza.zzb.zzb(j11);
            zzkeVar.zza.zzb.zzd(false, false, j11);
        }
        zzkeVar.zza.zzs.zzq().zzH("auto", "_ab", j10, bundle);
    }
}
