package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzglb {
    private final zzgvs zza;
    private final Class zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzglb(zzgvs zzgvsVar, Class cls, zzgla zzglaVar) {
        this.zza = zzgvsVar;
        this.zzb = cls;
    }

    public static zzglb zzb(zzgkz zzgkzVar, zzgvs zzgvsVar, Class cls) {
        return new zzgky(zzgvsVar, cls, zzgkzVar);
    }

    public abstract zzgdh zza(zzgnp zzgnpVar, zzgdz zzgdzVar);

    public final zzgvs zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
