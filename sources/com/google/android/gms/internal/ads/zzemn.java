package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzemn implements zzesu {
    final String zza;
    final int zzb;

    public zzemn(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzesu
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        int i10;
        Bundle bundle = ((zzcue) obj).zza;
        String str = this.zza;
        if (!TextUtils.isEmpty(str) && (i10 = this.zzb) != -1) {
            Bundle zza = zzfcd.zza(bundle, "pii");
            bundle.putBundle("pii", zza);
            zza.putString("pvid", str);
            zza.putInt("pvid_s", i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzesu
    public final /* synthetic */ void zza(Object obj) {
    }
}
