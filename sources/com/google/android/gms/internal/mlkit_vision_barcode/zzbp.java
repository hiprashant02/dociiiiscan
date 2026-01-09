package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
abstract class zzbp implements Iterator {
    int zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzbt zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzbp(zzbt zzbtVar, zzbo zzboVar) {
        int i10;
        this.zze = zzbtVar;
        i10 = zzbtVar.zzf;
        this.zzb = i10;
        this.zzc = zzbtVar.zze();
        this.zzd = -1;
    }

    private final void zzb() {
        int i10;
        i10 = this.zze.zzf;
        if (i10 == this.zzb) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzc >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (hasNext()) {
            int i10 = this.zzc;
            this.zzd = i10;
            Object zza = zza(i10);
            this.zzc = this.zze.zzf(this.zzc);
            return zza;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z10;
        zzb();
        if (this.zzd >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzaq.zzd(z10, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        zzbt zzbtVar = this.zze;
        int i10 = this.zzd;
        Object[] objArr = zzbtVar.zzb;
        objArr.getClass();
        zzbtVar.remove(objArr[i10]);
        this.zzc--;
        this.zzd = -1;
    }

    abstract Object zza(int i10);
}
