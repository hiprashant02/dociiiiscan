package com.google.android.gms.internal.ads;

import java.io.Closeable;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzfpo implements Closeable {
    public static zzfqa zza() {
        return new zzfqa();
    }

    public static zzfqa zzb(int i10, zzfpz zzfpzVar) {
        return new zzfqa(new zzfpm(i10), new zzfpn(), zzfpzVar);
    }

    public static zzfqa zzc(zzfuo<Integer> zzfuoVar, zzfuo<Integer> zzfuoVar2, zzfpz zzfpzVar) {
        return new zzfqa(zzfuoVar, zzfuoVar2, zzfpzVar);
    }

    public static /* synthetic */ Integer zze() {
        return -1;
    }
}
