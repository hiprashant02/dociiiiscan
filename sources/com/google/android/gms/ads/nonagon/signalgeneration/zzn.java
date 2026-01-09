package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.ads.AdRequest;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzn implements Callable {
    public final /* synthetic */ zzo zza;
    public final /* synthetic */ AdRequest zzb;
    public final /* synthetic */ zzp zzc;

    public /* synthetic */ zzn(zzo zzoVar, AdRequest adRequest, zzp zzpVar) {
        this.zza = zzoVar;
        this.zzb = adRequest;
        this.zzc = zzpVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzo.zza(this.zza, this.zzb, this.zzc);
    }
}
