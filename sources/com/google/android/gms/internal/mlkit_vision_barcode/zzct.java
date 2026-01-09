package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractMap;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzct extends zzcd {
    final /* synthetic */ zzcu zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzct(zzcu zzcuVar) {
        this.zza = zzcuVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.zza.zzc;
        zzaq.zza(i10, i11, "index");
        zzcu zzcuVar = this.zza;
        objArr = zzcuVar.zzb;
        int i12 = i10 + i10;
        Object obj = objArr[i12];
        obj.getClass();
        objArr2 = zzcuVar.zzb;
        Object obj2 = objArr2[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.zza.zzc;
        return i10;
    }
}
