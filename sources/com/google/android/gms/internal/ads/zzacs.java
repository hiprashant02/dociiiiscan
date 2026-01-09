package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzacs implements zzacu {
    @Override // com.google.android.gms.internal.ads.zzacu
    public final Constructor zza() {
        int i10 = zzacw.zza;
        if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return null;
        }
        return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzadc.class).getConstructor(Integer.TYPE);
    }
}
