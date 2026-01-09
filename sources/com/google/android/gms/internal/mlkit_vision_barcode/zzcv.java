package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzcv extends zzcg {
    private final transient zzcf zza;
    private final transient zzcd zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcv(zzcf zzcfVar, zzcd zzcdVar) {
        this.zza = zzcfVar;
        this.zzb = zzcdVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzby, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (this.zza.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcg, com.google.android.gms.internal.mlkit_vision_barcode.zzby, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzby
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcg, com.google.android.gms.internal.mlkit_vision_barcode.zzby
    public final zzdb zzd() {
        return this.zzb.listIterator(0);
    }
}
