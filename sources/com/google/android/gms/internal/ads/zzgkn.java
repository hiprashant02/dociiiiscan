package com.google.android.gms.internal.ads;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgkn implements zzgcy {
    private static final byte[] zza = zzgvj.zza("7a806c");
    private static final byte[] zzb = zzgvj.zza("46bb91c3c5");
    private static final byte[] zzc = zzgvj.zza("36864200e0eaf5284d884a0e77d31646");
    private static final byte[] zzd = zzgvj.zza("bae8e37fc83441b16034566b");
    private static final byte[] zze = zzgvj.zza("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    private static final ThreadLocal zzf = new zzgkm();
    private final SecretKey zzg;
    private final byte[] zzh;

    private zzgkn(byte[] bArr, byte[] bArr2) {
        this.zzh = bArr2;
        zzgvq.zza(bArr.length);
        this.zzg = new SecretKeySpec(bArr, AES256KeyLoader.AES_ALGORITHM);
    }

    public static zzgcy zzb(zzggc zzggcVar) {
        return new zzgkn(zzggcVar.zze().zzd(zzgdg.zza()), zzggcVar.zzb().zzd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzd(Cipher cipher) {
        try {
            byte[] bArr = zzd;
            cipher.init(2, new SecretKeySpec(zzc, AES256KeyLoader.AES_ALGORITHM), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(zzb);
            byte[] bArr2 = zze;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), zza);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    private final byte[] zze(byte[] bArr, byte[] bArr2) {
        Cipher cipher = (Cipher) zzf.get();
        if (cipher != null) {
            int length = bArr.length;
            if (length >= 28) {
                cipher.init(2, this.zzg, new GCMParameterSpec(128, bArr, 0, 12));
                if (bArr2 != null && bArr2.length != 0) {
                    cipher.updateAAD(bArr2);
                }
                return cipher.doFinal(bArr, 12, length - 12);
            }
            throw new GeneralSecurityException("ciphertext too short");
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    public final byte[] zza(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.zzh;
        int length = bArr3.length;
        if (length == 0) {
            return zze(bArr, bArr2);
        }
        if (zzgnx.zzc(bArr3, bArr)) {
            return zze(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
