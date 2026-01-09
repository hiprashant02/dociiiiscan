package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfsu implements ServiceConnection {
    final /* synthetic */ zzfsw zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzfsu(zzfsw zzfswVar, zzfsv zzfsvVar) {
        this.zza = zzfswVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzfsx zzfsxVar;
        zzfsw zzfswVar = this.zza;
        zzfsxVar = zzfswVar.zzc;
        zzfsxVar.zzc("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        zzfswVar.zzo(new zzfss(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzfsx zzfsxVar;
        zzfsw zzfswVar = this.zza;
        zzfsxVar = zzfswVar.zzc;
        zzfsxVar.zzc("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        zzfswVar.zzo(new zzfst(this));
    }
}
