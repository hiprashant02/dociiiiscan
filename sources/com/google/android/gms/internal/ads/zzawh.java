package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzawh extends BroadcastReceiver {
    final /* synthetic */ zzawi zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzawh(zzawi zzawiVar) {
        this.zza = zzawiVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.zzf();
    }
}
