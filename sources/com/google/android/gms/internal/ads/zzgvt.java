package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgvt {
    private final zzgvs zza;

    private zzgvt(zzgvs zzgvsVar) {
        this.zza = zzgvsVar;
    }

    public static zzgvt zzb(byte[] bArr, zzgdz zzgdzVar) {
        return new zzgvt(zzgvs.zzb(bArr));
    }

    public static zzgvt zzc(int i10) {
        return new zzgvt(zzgvs.zzb(zzgno.zzb(i10)));
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final byte[] zzd(zzgdz zzgdzVar) {
        return this.zza.zzd();
    }
}
