package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzaav implements zzca {
    private final zzby zza;

    public zzaav(zzby zzbyVar) {
        this.zza = zzbyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzca
    public final zzcc zza(Context context, zzk zzkVar, zzn zznVar, zzcb zzcbVar, Executor executor, zzbv zzbvVar, List list, long j10, boolean z10) {
        Constructor<?> constructor;
        Object[] objArr;
        try {
            constructor = Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(zzby.class);
            objArr = new Object[1];
        } catch (Exception e10) {
            e = e10;
        }
        try {
            objArr[0] = this.zza;
            return ((zzca) constructor.newInstance(objArr)).zza(context, zzkVar, zznVar, zzcbVar, executor, zzbvVar, list, 0L, false);
        } catch (Exception e11) {
            e = e11;
            throw new IllegalStateException(e);
        }
    }
}
