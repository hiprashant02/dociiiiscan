package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzoz {
    public final String zza;
    private final zzoy zzb;
    private final Object zzc;

    static {
        new zzoz("");
    }

    public zzoz(String str) {
        zzoy zzoyVar;
        this.zza = str;
        if (zzeu.zza >= 31) {
            zzoyVar = new zzoy();
        } else {
            zzoyVar = null;
        }
        this.zzb = zzoyVar;
        this.zzc = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzoz)) {
            return false;
        }
        zzoz zzozVar = (zzoz) obj;
        if (Objects.equals(this.zza, zzozVar.zza) && Objects.equals(this.zzb, zzozVar.zzb) && Objects.equals(this.zzc, zzozVar.zzc)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }

    public final synchronized LogSessionId zza() {
        zzoy zzoyVar;
        zzoyVar = this.zzb;
        zzoyVar.getClass();
        return zzoyVar.zza;
    }

    public final synchronized void zzb(LogSessionId logSessionId) {
        LogSessionId logSessionId2;
        boolean equals;
        zzoy zzoyVar = this.zzb;
        zzoyVar.getClass();
        LogSessionId logSessionId3 = zzoyVar.zza;
        logSessionId2 = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId3.equals(logSessionId2);
        zzdc.zzf(equals);
        zzoyVar.zza = logSessionId;
    }
}
