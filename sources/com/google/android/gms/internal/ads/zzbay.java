package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbay implements Runnable {
    public final /* synthetic */ zzbzp zza;
    public final /* synthetic */ Future zzb;

    public /* synthetic */ zzbay(zzbzp zzbzpVar, Future future) {
        this.zza = zzbzpVar;
        this.zzb = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.isCancelled()) {
            this.zzb.cancel(true);
        }
    }
}
