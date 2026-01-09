package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeqt implements zzesu {
    public final Bundle zza;

    public zzeqt(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzesu
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Bundle bundle = ((zzcue) obj).zza;
        Bundle zza = zzfcd.zza(bundle, b9.h.G);
        zza.putBundle("android_mem_info", this.zza);
        bundle.putBundle(b9.h.G, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzesu
    public final /* synthetic */ void zza(Object obj) {
    }
}
