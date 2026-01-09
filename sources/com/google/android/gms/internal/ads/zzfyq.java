package com.google.android.gms.internal.ads;

import java.io.Serializable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfyq extends zzfyh implements Serializable {
    final zzfyh zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfyq(zzfyh zzfyhVar) {
        this.zza = zzfyhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfyh, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.zza.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfyq) {
            return this.zza.equals(((zzfyq) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return -this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString().concat(".reverse()");
    }
}
