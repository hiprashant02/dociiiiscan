package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfqo extends zzfqm {
    private static zzfqo zzd;

    private zzfqo(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzfqo zzi(Context context) {
        zzfqo zzfqoVar;
        synchronized (zzfqo.class) {
            if (zzd == null) {
                zzd = new zzfqo(context);
            }
            zzfqoVar = zzd;
        }
        return zzfqoVar;
    }

    public final zzfqj zzh(long j10, boolean z10) {
        synchronized (zzfqo.class) {
            if (!this.zzc.zzd()) {
                return new zzfqj();
            }
            return zzb(null, null, j10, z10);
        }
    }

    public final void zzj() {
        synchronized (zzfqo.class) {
            if (zzg(false)) {
                zzf(false);
            }
        }
    }
}
