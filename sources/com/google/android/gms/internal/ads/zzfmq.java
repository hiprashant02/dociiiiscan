package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfmq implements Runnable {
    public final /* synthetic */ TaskCompletionSource zza;

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = zzfmr.zza;
        this.zza.setResult(zzfor.zzc());
    }
}
