package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfjc extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzfjd zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfjc(zzfjd zzfjdVar) {
        this.zza = zzfjdVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.zza.zzr(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.zza.zzr(false);
    }
}
