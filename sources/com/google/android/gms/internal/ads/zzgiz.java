package com.google.android.gms.internal.ads;

import android.os.Build;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgiz {
    private static final ThreadLocal zza = new zzgiy();

    public static AlgorithmParameterSpec zza(byte[] bArr, int i10, int i11) {
        Integer valueOf;
        int i12 = zzgnx.zza;
        if (!Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(Build.VERSION.SDK_INT);
        }
        if (valueOf != null) {
            valueOf.intValue();
        }
        return new GCMParameterSpec(128, bArr, i10, 12);
    }

    public static Cipher zzb() {
        return (Cipher) zza.get();
    }

    public static SecretKey zzc(byte[] bArr) {
        zzgvq.zza(bArr.length);
        return new SecretKeySpec(bArr, AES256KeyLoader.AES_ALGORITHM);
    }
}
