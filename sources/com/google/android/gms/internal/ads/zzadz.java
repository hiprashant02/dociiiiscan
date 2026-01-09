package com.google.android.gms.internal.ads;

import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzadz {
    public final zzaec zza;
    public final zzaec zzb;

    public zzadz(zzaec zzaecVar, zzaec zzaecVar2) {
        this.zza = zzaecVar;
        this.zzb = zzaecVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzadz.class == obj.getClass()) {
            zzadz zzadzVar = (zzadz) obj;
            if (this.zza.equals(zzadzVar.zza) && this.zzb.equals(zzadzVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String concat;
        zzaec zzaecVar = this.zza;
        zzaec zzaecVar2 = this.zzb;
        String obj = zzaecVar.toString();
        if (zzaecVar.equals(zzaecVar2)) {
            concat = "";
        } else {
            concat = ", ".concat(zzaecVar2.toString());
        }
        return b9.i.f23666d + obj + concat + b9.i.f23668e;
    }
}
