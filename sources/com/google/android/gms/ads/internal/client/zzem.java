package com.google.android.gms.ads.internal.client;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzem implements Runnable {
    public final /* synthetic */ zzet zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzem(zzet zzetVar, Context context, String str) {
        this.zza = zzetVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzet.zzm(this.zza, this.zzb, null);
    }
}
