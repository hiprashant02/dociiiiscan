package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggl extends zzgem {
    private final zzggq zza;
    private final zzgvt zzb;
    private final zzgvs zzc;
    private final Integer zzd;

    private zzggl(zzggq zzggqVar, zzgvt zzgvtVar, zzgvs zzgvsVar, Integer num) {
        this.zza = zzggqVar;
        this.zzb = zzgvtVar;
        this.zzc = zzgvsVar;
        this.zzd = num;
    }

    public static zzggl zzc(zzggp zzggpVar, zzgvt zzgvtVar, Integer num) {
        zzgvs zzb;
        zzggp zzggpVar2 = zzggp.zzc;
        if (zzggpVar != zzggpVar2 && num == null) {
            String obj = zzggpVar.toString();
            throw new GeneralSecurityException("For given Variant " + obj + " the value of idRequirement must be non-null");
        } else if (zzggpVar == zzggpVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        } else {
            if (zzgvtVar.zza() == 32) {
                zzggq zzc = zzggq.zzc(zzggpVar);
                if (zzc.zzb() == zzggpVar2) {
                    zzb = zzgmj.zza;
                } else if (zzc.zzb() == zzggp.zzb) {
                    zzb = zzgmj.zza(num.intValue());
                } else if (zzc.zzb() == zzggp.zza) {
                    zzb = zzgmj.zzb(num.intValue());
                } else {
                    throw new IllegalStateException("Unknown Variant: ".concat(zzc.zzb().toString()));
                }
                return new zzggl(zzc, zzgvtVar, zzb, num);
            }
            int zza = zzgvtVar.zza();
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgem, com.google.android.gms.internal.ads.zzgdh
    public final /* synthetic */ zzgdv zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgem
    public final zzgvs zzb() {
        return this.zzc;
    }

    public final zzggq zzd() {
        return this.zza;
    }

    public final zzgvt zze() {
        return this.zzb;
    }

    public final Integer zzf() {
        return this.zzd;
    }
}
