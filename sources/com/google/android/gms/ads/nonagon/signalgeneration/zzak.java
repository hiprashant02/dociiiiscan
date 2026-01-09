package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbym;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzak implements Callable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ zzbym zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ Bundle zzd;

    public /* synthetic */ zzak(zzau zzauVar, zzbym zzbymVar, int i10, Bundle bundle) {
        this.zza = zzauVar;
        this.zzb = zzbymVar;
        this.zzc = i10;
        this.zzd = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzac zzR;
        zzR = r0.zzR(this.zza.zzg, r1.zza, r1.zzb, r1.zzc, r1.zzd, this.zzc, r1.zzf, this.zzd, this.zzb);
        return zzR;
    }
}
