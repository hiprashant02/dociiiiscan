package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcdo implements zzgd {
    public final /* synthetic */ zzgd zza;
    public final /* synthetic */ byte[] zzb;

    public /* synthetic */ zzcdo(zzgd zzgdVar, byte[] bArr) {
        this.zza = zzgdVar;
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final zzge zza() {
        int i10 = zzcdt.zza;
        zzge zza = this.zza.zza();
        byte[] bArr = this.zzb;
        return new zzcdh(new zzfz(bArr), bArr.length, zza);
    }
}
