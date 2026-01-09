package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.common.internal.Objects;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzep {
    private final zzmv zza;
    private final Boolean zzc;
    private final zzpk zze;
    private final Boolean zzb = null;
    private final zzmi zzd = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzep(zzen zzenVar, zzeo zzeoVar) {
        this.zza = zzen.zze(zzenVar);
        this.zzc = zzen.zzg(zzenVar);
        this.zze = zzen.zzf(zzenVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzep)) {
            return false;
        }
        zzep zzepVar = (zzep) obj;
        if (Objects.equal(this.zza, zzepVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzepVar.zzc) && Objects.equal(null, null) && Objects.equal(this.zze, zzepVar.zze)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze);
    }

    @zzda(zza = 1)
    public final zzmv zza() {
        return this.zza;
    }

    @zzda(zza = 5)
    public final zzpk zzb() {
        return this.zze;
    }

    @zzda(zza = 3)
    public final Boolean zzc() {
        return this.zzc;
    }
}
