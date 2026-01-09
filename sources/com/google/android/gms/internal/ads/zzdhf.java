package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdhf implements Runnable {
    public final /* synthetic */ zzdhl zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ boolean zzc;
    public final /* synthetic */ int zzd;

    public /* synthetic */ zzdhf(zzdhl zzdhlVar, View view, boolean z10, int i10) {
        this.zza = zzdhlVar;
        this.zzb = view;
        this.zzc = z10;
        this.zzd = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdhl.zzu(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
