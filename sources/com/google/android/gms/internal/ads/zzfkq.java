package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfkq extends zzfkt {
    private static final zzfkq zzb = new zzfkq();

    private zzfkq() {
    }

    public static zzfkq zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfkt
    public final void zzb(boolean z10) {
        for (zzfjz zzfjzVar : zzfkr.zza().zzc()) {
            zzfjzVar.zzg().zzk(z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfkt
    public final boolean zzc() {
        for (zzfjz zzfjzVar : zzfkr.zza().zzb()) {
            View zzf = zzfjzVar.zzf();
            if (zzf != null && zzf.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
