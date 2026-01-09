package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgin extends zzgen {
    private final zzgim zza;

    private zzgin(zzgim zzgimVar) {
        this.zza = zzgimVar;
    }

    public static zzgin zzc(zzgim zzgimVar) {
        return new zzgin(zzgimVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgin) || ((zzgin) obj).zza != this.zza) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(zzgin.class, this.zza);
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "XChaCha20Poly1305 Parameters (variant: " + obj + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zza() {
        if (this.zza != zzgim.zzc) {
            return true;
        }
        return false;
    }

    public final zzgim zzb() {
        return this.zza;
    }
}
