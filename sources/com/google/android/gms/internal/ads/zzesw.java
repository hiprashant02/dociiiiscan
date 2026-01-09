package com.google.android.gms.internal.ads;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzesw implements Runnable {
    public final /* synthetic */ zzesy zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ zzesv zzc;
    public final /* synthetic */ Bundle zzd;

    public /* synthetic */ zzesw(zzesy zzesyVar, long j10, zzesv zzesvVar, Bundle bundle) {
        this.zza = zzesyVar;
        this.zzb = j10;
        this.zzc = zzesvVar;
        this.zzd = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzesy.zzb(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
