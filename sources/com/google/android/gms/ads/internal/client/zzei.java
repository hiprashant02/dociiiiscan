package com.google.android.gms.ads.internal.client;

import com.google.android.gms.dynamic.IObjectWrapper;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzei implements Runnable {
    public final /* synthetic */ zzek zza;
    public final /* synthetic */ IObjectWrapper zzb;

    public /* synthetic */ zzei(zzek zzekVar, IObjectWrapper iObjectWrapper) {
        this.zza = zzekVar;
        this.zzb = iObjectWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzek.zzk(this.zza, this.zzb);
    }
}
