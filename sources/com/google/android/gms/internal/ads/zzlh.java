package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzlh implements zzvj, zzru {
    final /* synthetic */ zzll zza;
    private final zzlj zzb;

    public zzlh(zzll zzllVar, zzlj zzljVar) {
        this.zza = zzllVar;
        this.zzb = zzljVar;
    }

    private final Pair zzf(int i10, zzuy zzuyVar) {
        zzuy zzuyVar2;
        zzuy zzuyVar3 = null;
        if (zzuyVar != null) {
            zzlj zzljVar = this.zzb;
            int i11 = 0;
            while (true) {
                List list = zzljVar.zzc;
                if (i11 < list.size()) {
                    if (((zzuy) list.get(i11)).zzd == zzuyVar.zzd) {
                        Object obj = zzuyVar.zza;
                        Object obj2 = zzljVar.zzb;
                        int i12 = zzls.zzb;
                        zzuyVar2 = zzuyVar.zza(Pair.create(obj2, obj));
                        break;
                    }
                    i11++;
                } else {
                    zzuyVar2 = null;
                    break;
                }
            }
            if (zzuyVar2 == null) {
                return null;
            }
            zzuyVar3 = zzuyVar2;
        }
        return Pair.create(Integer.valueOf(this.zzb.zzd), zzuyVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzag(int i10, zzuy zzuyVar, zzuu zzuuVar) {
        zzdq zzdqVar;
        Pair zzf = zzf(0, zzuyVar);
        if (zzf != null) {
            zzdqVar = this.zza.zzi;
            zzdqVar.zzi(new zzlf(this, zzf, zzuuVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzah(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar) {
        zzdq zzdqVar;
        Pair zzf = zzf(0, zzuyVar);
        if (zzf != null) {
            zzdqVar = this.zza.zzi;
            zzdqVar.zzi(new zzle(this, zzf, zzupVar, zzuuVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzai(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar) {
        zzdq zzdqVar;
        Pair zzf = zzf(0, zzuyVar);
        if (zzf != null) {
            zzdqVar = this.zza.zzi;
            zzdqVar.zzi(new zzlg(this, zzf, zzupVar, zzuuVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzaj(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar, IOException iOException, boolean z10) {
        zzdq zzdqVar;
        Pair zzf = zzf(0, zzuyVar);
        if (zzf != null) {
            zzdqVar = this.zza.zzi;
            zzdqVar.zzi(new zzld(this, zzf, zzupVar, zzuuVar, iOException, z10));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzak(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar, int i11) {
        zzdq zzdqVar;
        Pair zzf = zzf(0, zzuyVar);
        if (zzf != null) {
            zzdqVar = this.zza.zzi;
            zzdqVar.zzi(new zzlc(this, zzf, zzupVar, zzuuVar, i11));
        }
    }
}
