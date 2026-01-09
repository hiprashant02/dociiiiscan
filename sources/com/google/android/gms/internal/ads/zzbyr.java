package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbyr {
    public final com.google.common.util.concurrent.f zza(Context context, int i10) {
        zzbzp zzbzpVar = new zzbzp();
        com.google.android.gms.ads.internal.client.zzbb.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzu(context)) {
            zzbzk.zza.execute(new zzbyq(this, context, zzbzpVar));
        }
        return zzbzpVar;
    }
}
