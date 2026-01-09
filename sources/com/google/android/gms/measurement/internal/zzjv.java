package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzjv implements Runnable {
    public final /* synthetic */ zzjz zza;
    public final /* synthetic */ zzeo zzb;
    public final /* synthetic */ JobParameters zzc;

    public /* synthetic */ zzjv(zzjz zzjzVar, zzeo zzeoVar, JobParameters jobParameters) {
        this.zza = zzjzVar;
        this.zzb = zzeoVar;
        this.zzc = jobParameters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd(this.zzb, this.zzc);
    }
}
