package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgig extends zzgen {
    private final zzgif zza;
    private final int zzb;

    private zzgig(zzgif zzgifVar, int i10) {
        this.zza = zzgifVar;
        this.zzb = i10;
    }

    public static zzgig zzd(zzgif zzgifVar, int i10) {
        if (i10 >= 8 && i10 <= 12) {
            return new zzgig(zzgifVar, i10);
        }
        throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgig)) {
            return false;
        }
        zzgig zzgigVar = (zzgig) obj;
        if (zzgigVar.zza != this.zza || zzgigVar.zzb != this.zzb) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(zzgig.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "X-AES-GCM Parameters (variant: " + obj + "salt_size_bytes: " + this.zzb + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zza() {
        if (this.zza != zzgif.zzb) {
            return true;
        }
        return false;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzgif zzc() {
        return this.zza;
    }
}
