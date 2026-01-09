package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfss implements Runnable {
    public final /* synthetic */ zzfsu zza;
    public final /* synthetic */ IBinder zzb;

    public /* synthetic */ zzfss(zzfsu zzfsuVar, IBinder iBinder) {
        this.zza = zzfsuVar;
        this.zzb = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsx zzfsxVar;
        zzfsx zzfsxVar2;
        List list;
        List<Runnable> list2;
        List list3;
        IInterface iInterface;
        IBinder.DeathRecipient deathRecipient;
        zzfqw zzb = zzfqv.zzb(this.zzb);
        zzfsu zzfsuVar = this.zza;
        zzfsw zzfswVar = zzfsuVar.zza;
        zzfswVar.zzj = zzb;
        zzfsxVar = zzfswVar.zzc;
        zzfsxVar.zzc("linkToDeath", new Object[0]);
        try {
            iInterface = zzfswVar.zzj;
            iInterface.getClass();
            IBinder asBinder = iInterface.asBinder();
            deathRecipient = zzfswVar.zzh;
            asBinder.linkToDeath(deathRecipient, 0);
        } catch (RemoteException e10) {
            zzfsxVar2 = zzfsuVar.zza.zzc;
            zzfsxVar2.zzb(e10, "linkToDeath failed", new Object[0]);
        }
        zzfsw zzfswVar2 = zzfsuVar.zza;
        zzfswVar2.zzf = false;
        list = zzfswVar2.zze;
        synchronized (list) {
            list2 = zzfswVar2.zze;
            for (Runnable runnable : list2) {
                runnable.run();
            }
            list3 = zzfswVar2.zze;
            list3.clear();
        }
    }
}
