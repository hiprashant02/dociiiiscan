package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Set;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public abstract class zzbq extends zzbi implements Set {
    private transient zzbn zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzco.zza(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzbi, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zzd */
    public abstract zzcr iterator();

    public final zzbn zzf() {
        zzbn zzbnVar = this.zza;
        if (zzbnVar == null) {
            zzbn zzg = zzg();
            this.zza = zzg;
            return zzg;
        }
        return zzbnVar;
    }

    zzbn zzg() {
        Object[] array = toArray();
        int i10 = zzbn.zzd;
        return zzbn.zzg(array, array.length);
    }
}
