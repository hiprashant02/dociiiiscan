package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzhi {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec.CryptoInfo.Pattern zzb = new MediaCodec.CryptoInfo.Pattern(0, 0);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zza(zzhi zzhiVar, int i10, int i11) {
        MediaCodec.CryptoInfo.Pattern pattern = zzhiVar.zzb;
        pattern.set(i10, i11);
        zzhiVar.zza.setPattern(pattern);
    }
}
