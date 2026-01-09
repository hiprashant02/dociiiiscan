package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzely implements zzesv {
    private final Context zza;
    private final zzgcd zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzely(zzgcd zzgcdVar, Context context) {
        this.zzb = zzgcdVar;
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 61;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmT)).booleanValue()) {
            return zzgbs.zzh(new zzelz(null, false));
        }
        ContentResolver contentResolver = this.zza.getContentResolver();
        if (contentResolver == null) {
            return zzgbs.zzh(new zzelz(null, false));
        }
        return this.zzb.zzb(new zzelx(contentResolver));
    }
}
