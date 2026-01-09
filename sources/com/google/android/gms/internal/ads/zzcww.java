package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcww extends zzdat implements zzbhz {
    private final Bundle zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcww(Set set) {
        super(set);
        this.zzb = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zza(String str, Bundle bundle) {
        this.zzb.putAll(bundle);
        zzq(new zzcwv());
    }

    public final synchronized Bundle zzb() {
        return new Bundle(this.zzb);
    }
}
