package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Map;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
abstract class zzbg implements zzcq {
    private transient Set zza;
    private transient Map zzb;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzcq)) {
            return false;
        }
        return zzn().equals(((zzcq) obj).zzn());
    }

    public final int hashCode() {
        return zzn().hashCode();
    }

    public final String toString() {
        return zzn().toString();
    }

    abstract Map zzh();

    abstract Set zzi();

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcq
    public boolean zzm(Object obj, Object obj2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcq
    public final Map zzn() {
        Map map = this.zzb;
        if (map == null) {
            Map zzh = zzh();
            this.zzb = zzh;
            return zzh;
        }
        return map;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcq
    public final Set zzo() {
        Set set = this.zza;
        if (set == null) {
            Set zzi = zzi();
            this.zza = zzi;
            return zzi;
        }
        return set;
    }
}
