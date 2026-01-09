package com.google.android.gms.internal.mlkit_common;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public enum zzla implements zzbm {
    UNKNOWN(0),
    TRANSLATE(1);
    
    private final int zzd;

    zzla(int i10) {
        this.zzd = i10;
    }

    public static zzla zzb(int i10) {
        zzla[] values;
        for (zzla zzlaVar : values()) {
            if (zzlaVar.zzd == i10) {
                return zzlaVar;
            }
        }
        return UNKNOWN;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbm
    public final int zza() {
        return this.zzd;
    }
}
