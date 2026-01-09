package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzekp implements zzesv {
    private final Context zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzekp(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        boolean z10;
        if (androidx.core.content.b.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return zzgbs.zzh(new zzekq(z10));
    }
}
