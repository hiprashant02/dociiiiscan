package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzapn;
import com.google.android.gms.internal.ads.zzaps;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzbi implements zzapn {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbk zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbi(zzbo zzboVar, String str, zzbk zzbkVar) {
        this.zza = str;
        this.zzb = zzbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzapn
    public final void zza(zzaps zzapsVar) {
        int i10 = zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load URL: " + this.zza + "\n" + zzapsVar.toString());
        this.zzb.zza((Object) null);
    }
}
