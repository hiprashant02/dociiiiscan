package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdqy;
import java.util.ArrayDeque;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzs implements Runnable {
    public final /* synthetic */ zzv zza;
    public final /* synthetic */ zzdqy zzb;
    public final /* synthetic */ ArrayDeque zzc;
    public final /* synthetic */ ArrayDeque zzd;

    public /* synthetic */ zzs(zzv zzvVar, zzdqy zzdqyVar, ArrayDeque arrayDeque, ArrayDeque arrayDeque2) {
        this.zza = zzvVar;
        this.zzb = zzdqyVar;
        this.zzc = arrayDeque;
        this.zzd = arrayDeque2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzv.zzd(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
