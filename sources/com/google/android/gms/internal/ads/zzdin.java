package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdin implements Runnable {
    public final /* synthetic */ zzdiq zza;
    public final /* synthetic */ ViewGroup zzb;

    public /* synthetic */ zzdin(zzdiq zzdiqVar, ViewGroup viewGroup) {
        this.zza = zzdiqVar;
        this.zzb = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdiq.zza(this.zza, this.zzb);
    }
}
