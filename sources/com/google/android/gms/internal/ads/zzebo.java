package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebo implements Runnable {
    public final /* synthetic */ zzfkg zza;
    public final /* synthetic */ View zzb;

    public /* synthetic */ zzebo(zzfkg zzfkgVar, View view) {
        this.zza = zzfkgVar;
        this.zzb = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf(this.zzb, zzfkc.NOT_VISIBLE, "Ad overlay");
    }
}
