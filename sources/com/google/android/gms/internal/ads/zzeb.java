package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeb implements Runnable {
    public final /* synthetic */ zzei zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzeb(zzei zzeiVar, Context context) {
        this.zza = zzeiVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.zzb.registerReceiver(new zzeg(this.zza, null), intentFilter);
    }
}
