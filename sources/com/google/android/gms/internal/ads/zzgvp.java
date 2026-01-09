package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgvp implements zzgdu {
    private static final byte[] zza = {0};
    private final zzgqc zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    private zzgvp(zzgoa zzgoaVar) {
        this.zzb = new zzgvm(zzgoaVar.zze().zzd(zzgdg.zza()));
        this.zzc = zzgoaVar.zzc().zzb();
        this.zzd = zzgoaVar.zzd().zzd();
        if (zzgoaVar.zzc().zzf().equals(zzgog.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public static zzgdu zza(zzgoa zzgoaVar) {
        return new zzgvp(zzgoaVar);
    }

    public static zzgdu zzb(zzgop zzgopVar) {
        return new zzgvp(zzgopVar);
    }

    public final byte[] zzc(byte[] bArr) {
        byte[] bArr2 = this.zze;
        if (bArr2.length > 0) {
            return zzgus.zzb(this.zzd, this.zzb.zza(zzgus.zzb(bArr, bArr2), this.zzc));
        }
        return zzgus.zzb(this.zzd, this.zzb.zza(bArr, this.zzc));
    }

    private zzgvp(zzgop zzgopVar) {
        String valueOf = String.valueOf(zzgopVar.zzc().zzf());
        this.zzb = new zzgvo("HMAC".concat(valueOf), new SecretKeySpec(zzgopVar.zze().zzd(zzgdg.zza()), "HMAC"));
        this.zzc = zzgopVar.zzc().zzb();
        this.zzd = zzgopVar.zzd().zzd();
        if (zzgopVar.zzc().zzg().equals(zzgox.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public zzgvp(zzgqc zzgqcVar, int i10) {
        this.zzb = zzgqcVar;
        this.zzc = i10;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        zzgqcVar.zza(new byte[0], i10);
    }
}
