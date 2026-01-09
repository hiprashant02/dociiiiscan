package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgcz {
    private final InputStream zza;

    private zzgcz(InputStream inputStream) {
        this.zza = inputStream;
    }

    public static zzgcz zzb(byte[] bArr) {
        return new zzgcz(new ByteArrayInputStream(bArr));
    }

    public final zzgtb zza() {
        try {
            return zzgtb.zzg(this.zza, zzgxf.zza());
        } finally {
            this.zza.close();
        }
    }
}
