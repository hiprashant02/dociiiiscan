package com.google.android.gms.internal.ads;

import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfui implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzful zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfui(zzful zzfulVar, CharSequence charSequence) {
        this.zza = charSequence;
        this.zzb = zzfulVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator zzg;
        zzg = this.zzb.zzg(this.zza);
        return zzg;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        zzfto.zzb(sb2, this, ", ");
        sb2.append(']');
        return sb2.toString();
    }
}
