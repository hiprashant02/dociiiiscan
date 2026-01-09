package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzavb {
    private final com.google.common.util.concurrent.f zza;

    public zzavb(Context context, Executor executor) {
        this.zza = zzgbs.zzj(new zzava(this, context), executor);
    }

    public final com.google.common.util.concurrent.f zza() {
        return this.zza;
    }
}
