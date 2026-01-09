package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzxs implements zzyh {
    public final /* synthetic */ zzyn zza;
    public final /* synthetic */ zzyb zzb;
    public final /* synthetic */ boolean zzc;
    public final /* synthetic */ int[] zzd;

    public /* synthetic */ zzxs(zzyn zzynVar, zzyb zzybVar, boolean z10, int[] iArr) {
        this.zza = zzynVar;
        this.zzb = zzybVar;
        this.zzc = z10;
        this.zzd = iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final List zza(int i10, zzbm zzbmVar, int[] iArr) {
        zzxs zzxsVar = this;
        zzyn zzynVar = zzxsVar.zza;
        zzyb zzybVar = zzxsVar.zzb;
        zzxu zzxuVar = new zzxu(zzynVar, zzybVar);
        int i11 = zzxsVar.zzd[i10];
        int i12 = zzfww.zzd;
        zzfwt zzfwtVar = new zzfwt();
        int i13 = 0;
        while (i13 < zzbmVar.zza) {
            zzfwtVar.zzf(new zzxx(i10, zzbmVar, i13, zzybVar, iArr[i13], zzxsVar.zzc, zzxuVar, i11));
            i13++;
            zzxsVar = this;
        }
        return zzfwtVar.zzi();
    }
}
