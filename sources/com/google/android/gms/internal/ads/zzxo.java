package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzxo implements zzyh {
    public final /* synthetic */ zzyb zza;

    public /* synthetic */ zzxo(zzyb zzybVar) {
        this.zza = zzybVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final List zza(int i10, zzbm zzbmVar, int[] iArr) {
        int i11 = zzyn.zzb;
        int i12 = zzfww.zzd;
        zzfwt zzfwtVar = new zzfwt();
        for (int i13 = 0; i13 < zzbmVar.zza; i13++) {
            zzfwtVar.zzf(new zzxy(i10, zzbmVar, i13, this.zza, iArr[i13]));
        }
        return zzfwtVar.zzi();
    }
}
