package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgha extends zzgen {
    private final String zza;
    private final zzggz zzb;

    private zzgha(String str, zzggz zzggzVar) {
        this.zza = str;
        this.zzb = zzggzVar;
    }

    public static zzgha zzc(String str, zzggz zzggzVar) {
        return new zzgha(str, zzggzVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgha)) {
            return false;
        }
        zzgha zzghaVar = (zzgha) obj;
        if (!zzghaVar.zza.equals(this.zza) || !zzghaVar.zzb.equals(this.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(zzgha.class, this.zza, this.zzb);
    }

    public final String toString() {
        String obj = this.zzb.toString();
        return "LegacyKmsAead Parameters (keyUri: " + this.zza + ", variant: " + obj + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zza() {
        if (this.zzb != zzggz.zzb) {
            return true;
        }
        return false;
    }

    public final zzggz zzb() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zza;
    }
}
