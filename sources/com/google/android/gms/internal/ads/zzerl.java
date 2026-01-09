package com.google.android.gms.internal.ads;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzerl implements zzesv {
    private final Bundle zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzerl(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 30;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return zzgbs.zzh(new zzerm(this.zza));
    }
}
