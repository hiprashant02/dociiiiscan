package com.google.android.gms.internal.ads;

import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbmt implements Runnable {
    public final /* synthetic */ zzbnm zza;
    public final /* synthetic */ zzbnl zzb;
    public final /* synthetic */ zzbmh zzc;
    public final /* synthetic */ ArrayList zzd;
    public final /* synthetic */ long zze;

    public /* synthetic */ zzbmt(zzbnm zzbnmVar, zzbnl zzbnlVar, zzbmh zzbmhVar, ArrayList arrayList, long j10) {
        this.zza = zzbnmVar;
        this.zzb = zzbnlVar;
        this.zzc = zzbmhVar;
        this.zzd = arrayList;
        this.zze = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbnm.zzi(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
