package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfst implements Runnable {
    public final /* synthetic */ zzfsu zza;

    public /* synthetic */ zzfst(zzfsu zzfsuVar) {
        this.zza = zzfsuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsx zzfsxVar;
        IInterface iInterface;
        IBinder.DeathRecipient deathRecipient;
        zzfsw zzfswVar = this.zza.zza;
        zzfsxVar = zzfswVar.zzc;
        zzfsxVar.zzc("unlinkToDeath", new Object[0]);
        iInterface = zzfswVar.zzj;
        iInterface.getClass();
        IBinder asBinder = iInterface.asBinder();
        deathRecipient = zzfswVar.zzh;
        asBinder.unlinkToDeath(deathRecipient, 0);
        zzfswVar.zzj = null;
        zzfswVar.zzf = false;
    }
}
