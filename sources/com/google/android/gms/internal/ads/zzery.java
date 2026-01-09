package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzery implements zzgay {
    public final /* synthetic */ zzesb zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ List zzc;
    public final /* synthetic */ Bundle zzd;
    public final /* synthetic */ boolean zze;
    public final /* synthetic */ boolean zzf;

    public /* synthetic */ zzery(zzesb zzesbVar, String str, List list, Bundle bundle, boolean z10, boolean z11) {
        this.zza = zzesbVar;
        this.zzb = str;
        this.zzc = list;
        this.zzd = bundle;
        this.zze = z10;
        this.zzf = z11;
    }

    @Override // com.google.android.gms.internal.ads.zzgay
    public final com.google.common.util.concurrent.f zza() {
        return zzesb.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
