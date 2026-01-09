package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final class zzdz {
    private final zznd zza;
    private final Boolean zzc;
    private final zzqv zze;
    private final zzcd zzf;
    private final zzcd zzg;
    private final Boolean zzb = null;
    private final zzmq zzd = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzdz(zzdx zzdxVar, zzdy zzdyVar) {
        this.zza = zzdx.zzi(zzdxVar);
        this.zzc = zzdx.zzk(zzdxVar);
        this.zze = zzdx.zzj(zzdxVar);
        this.zzf = zzdx.zza(zzdxVar);
        this.zzg = zzdx.zzb(zzdxVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdz)) {
            return false;
        }
        zzdz zzdzVar = (zzdz) obj;
        if (Objects.equal(this.zza, zzdzVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzdzVar.zzc) && Objects.equal(null, null) && Objects.equal(this.zze, zzdzVar.zze) && Objects.equal(this.zzf, zzdzVar.zzf) && Objects.equal(this.zzg, zzdzVar.zzg)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, this.zzg);
    }

    @zzdk(zza = 6)
    public final zzcd zza() {
        return this.zzf;
    }

    @zzdk(zza = 7)
    public final zzcd zzb() {
        return this.zzg;
    }

    @zzdk(zza = 1)
    public final zznd zzc() {
        return this.zza;
    }

    @zzdk(zza = 5)
    public final zzqv zzd() {
        return this.zze;
    }

    @zzdk(zza = 3)
    public final Boolean zze() {
        return this.zzc;
    }
}
