package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfie implements zzgaz {
    public final /* synthetic */ zzfif zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzfie(zzfif zzfifVar, int i10, long j10, String str) {
        this.zza = zzfifVar;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzfif.zzc(this.zza, this.zzb, this.zzc, this.zzd, (com.google.android.gms.ads.internal.util.client.zzt) obj);
    }
}
