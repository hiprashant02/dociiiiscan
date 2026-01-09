package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcem implements Runnable {
    public final /* synthetic */ zzcet zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ zzbxi zzc;
    public final /* synthetic */ int zzd;

    public /* synthetic */ zzcem(zzcet zzcetVar, View view, zzbxi zzbxiVar, int i10) {
        this.zza = zzcetVar;
        this.zzb = view;
        this.zzc = zzbxiVar;
        this.zzd = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzaa(this.zzb, this.zzc, this.zzd - 1);
    }
}
