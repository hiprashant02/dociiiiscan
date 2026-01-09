package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdmt;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzag implements Runnable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ zzdmt[] zzb;

    public /* synthetic */ zzag(zzau zzauVar, zzdmt[] zzdmtVarArr) {
        this.zza = zzauVar;
        this.zzb = zzdmtVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzau.zzH(this.zza, this.zzb);
    }
}
