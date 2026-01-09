package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzxv implements zzyh {
    public final /* synthetic */ zzyb zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzxv(zzyb zzybVar, String str, String str2) {
        this.zza = zzybVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final List zza(int i10, zzbm zzbmVar, int[] iArr) {
        int i11 = zzyn.zzb;
        int i12 = zzfww.zzd;
        zzfwt zzfwtVar = new zzfwt();
        for (int i13 = 0; i13 < zzbmVar.zza; i13++) {
            String str = this.zzc;
            int i14 = i13;
            zzfwtVar.zzf(new zzyg(i10, zzbmVar, i14, this.zza, iArr[i13], this.zzb, str));
        }
        return zzfwtVar.zzi();
    }
}
