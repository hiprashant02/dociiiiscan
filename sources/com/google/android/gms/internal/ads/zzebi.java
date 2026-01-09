package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebi implements Runnable {
    public final /* synthetic */ zzfjv zza;
    public final /* synthetic */ View zzb;

    public /* synthetic */ zzebi(zzfjv zzfjvVar, View view) {
        this.zza = zzfjvVar;
        this.zzb = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue() && zzfjt.zzb()) {
            this.zza.zzb(this.zzb, zzfkc.NOT_VISIBLE, "Ad overlay");
        }
    }
}
