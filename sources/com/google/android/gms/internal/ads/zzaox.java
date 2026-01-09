package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.demandOnly.e;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaox {
    private int zza = e.b.f25543p;
    private int zzb;

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final void zzc(zzaps zzapsVar) {
        int i10 = this.zzb + 1;
        this.zzb = i10;
        int i11 = this.zza;
        this.zza = i11 + i11;
        if (i10 <= 1) {
            return;
        }
        throw zzapsVar;
    }
}
