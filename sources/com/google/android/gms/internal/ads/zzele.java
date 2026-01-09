package com.google.android.gms.internal.ads;

import java.util.concurrent.TimeoutException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzele implements zzgaz {
    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        if (((Throwable) obj) instanceof TimeoutException) {
            return zzgbs.zzh(new zzelg(Integer.toString(17)));
        }
        return zzgbs.zzh(new zzelg(null));
    }
}
