package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggk extends zzgen {
    private final int zza;
    private final zzggi zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzggk(int i10, zzggi zzggiVar, zzggj zzggjVar) {
        this.zza = i10;
        this.zzb = zzggiVar;
    }

    public static zzggh zzc() {
        return new zzggh(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzggk)) {
            return false;
        }
        zzggk zzggkVar = (zzggk) obj;
        if (zzggkVar.zza != this.zza || zzggkVar.zzb != this.zzb) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(zzggk.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        return "AesGcmSiv Parameters (variant: " + valueOf + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zza() {
        if (this.zzb != zzggi.zzc) {
            return true;
        }
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzggi zzd() {
        return this.zzb;
    }
}
