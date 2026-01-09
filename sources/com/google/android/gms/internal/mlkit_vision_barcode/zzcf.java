package com.google.android.gms.internal.mlkit_vision_barcode;

import com.ironsource.cc;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public abstract class zzcf implements Map, Serializable {
    private transient zzcg zza;
    private transient zzcg zzb;
    private transient zzby zzc;

    public static zzcf zzc(Object obj, Object obj2) {
        zzbj.zzb("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return zzcx.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzcz.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzcg zzcgVar = this.zzb;
        if (zzcgVar == null) {
            zzcg zze = zze();
            this.zzb = zze;
            return zze;
        }
        return zzcgVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzbj.zza(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append(cc.T);
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    abstract zzby zza();

    @Override // java.util.Map
    /* renamed from: zzb */
    public final zzby values() {
        zzby zzbyVar = this.zzc;
        if (zzbyVar == null) {
            zzby zza = zza();
            this.zzc = zza;
            return zza;
        }
        return zzbyVar;
    }

    abstract zzcg zzd();

    abstract zzcg zze();

    @Override // java.util.Map
    /* renamed from: zzf */
    public final zzcg entrySet() {
        zzcg zzcgVar = this.zza;
        if (zzcgVar == null) {
            zzcg zzd = zzd();
            this.zza = zzd;
            return zzd;
        }
        return zzcgVar;
    }
}
