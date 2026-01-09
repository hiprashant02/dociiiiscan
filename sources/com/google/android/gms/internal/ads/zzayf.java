package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzayf extends BroadcastReceiver {
    final /* synthetic */ zzayi zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzayf(zzayi zzayiVar) {
        this.zza = zzayiVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.zzj(3);
    }
}
