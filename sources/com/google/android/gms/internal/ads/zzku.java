package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzku {
    public final long zza;
    public final float zzb;
    public final long zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzku(zzks zzksVar, zzkt zzktVar) {
        this.zza = zzks.zzc(zzksVar);
        this.zzb = zzks.zza(zzksVar);
        this.zzc = zzks.zzb(zzksVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzku)) {
            return false;
        }
        zzku zzkuVar = (zzku) obj;
        if (this.zza == zzkuVar.zza && this.zzb == zzkuVar.zzb && this.zzc == zzkuVar.zzc) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc));
    }

    public final zzks zza() {
        return new zzks(this, null);
    }
}
