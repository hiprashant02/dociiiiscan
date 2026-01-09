package com.google.android.gms.internal.appset;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-appset@@16.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzh implements Runnable {
    public final /* synthetic */ zzl zza;
    public final /* synthetic */ TaskCompletionSource zzb;

    public /* synthetic */ zzh(zzl zzlVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzlVar;
        this.zzb = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd(this.zzb);
    }
}
