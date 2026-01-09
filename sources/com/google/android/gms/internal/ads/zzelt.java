package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzelt {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private zzels zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzels zza() {
        return this.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(zzels zzelsVar) {
        this.zzb = zzelsVar;
    }

    public final void zzc(boolean z10) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
