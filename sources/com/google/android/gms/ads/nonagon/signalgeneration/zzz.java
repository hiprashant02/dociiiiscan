package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import com.google.android.gms.internal.ads.zzdqy;
import com.google.android.gms.internal.ads.zzdrj;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzz implements Runnable {
    public final /* synthetic */ zzdrj zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ Pair[] zzc;

    public /* synthetic */ zzz(zzdrj zzdrjVar, zzdqy zzdqyVar, String str, Pair[] pairArr) {
        this.zza = zzdrjVar;
        this.zzb = str;
        this.zzc = pairArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaa.zze(this.zza, null, this.zzb, this.zzc);
    }
}
