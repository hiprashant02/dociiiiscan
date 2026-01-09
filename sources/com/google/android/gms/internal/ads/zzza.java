package com.google.android.gms.internal.ads;

import android.os.Handler;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzza {
    private final Handler zza;
    private final zzzc zzb;
    private boolean zzc;

    public zzza(Handler handler, zzzc zzzcVar) {
        this.zza = handler;
        this.zzb = zzzcVar;
    }

    public final void zzc() {
        this.zzc = true;
    }
}
