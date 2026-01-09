package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Predicate;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbmi implements Predicate {
    public final /* synthetic */ zzbjj zza;

    public /* synthetic */ zzbmi(zzbjj zzbjjVar) {
        this.zza = zzbjjVar;
    }

    @Override // com.google.android.gms.common.util.Predicate
    public final boolean apply(Object obj) {
        zzbjj zzbjjVar;
        zzbjj zzbjjVar2 = (zzbjj) obj;
        if (zzbjjVar2 instanceof zzbmo) {
            zzbjj zzbjjVar3 = this.zza;
            zzbjjVar = ((zzbmo) zzbjjVar2).zzb;
            if (zzbjjVar.equals(zzbjjVar3)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
