package com.google.android.gms.measurement.internal;

import android.content.Intent;
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzjw implements Runnable {
    public final /* synthetic */ zzjz zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzeo zzc;
    public final /* synthetic */ Intent zzd;

    public /* synthetic */ zzjw(zzjz zzjzVar, int i10, zzeo zzeoVar, Intent intent) {
        this.zza = zzjzVar;
        this.zzb = i10;
        this.zzc = zzeoVar;
        this.zzd = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
