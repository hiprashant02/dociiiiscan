package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfsw {
    private final Context zzb;
    private final zzfsx zzc;
    private boolean zzf;
    private final Intent zzg;
    private ServiceConnection zzi;
    private IInterface zzj;
    private final List zze = new ArrayList();
    private final String zzd = "OverlayDisplayService";
    private final zzfuo zza = zzfus.zza(new zzfsn("OverlayDisplayService"));
    private final IBinder.DeathRecipient zzh = new zzfso(this);

    public zzfsw(Context context, zzfsx zzfsxVar, String str, Intent intent, zzfsb zzfsbVar) {
        this.zzb = context;
        this.zzc = zzfsxVar;
        this.zzg = intent;
    }

    public static /* synthetic */ void zzf(zzfsw zzfswVar, Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            zzfswVar.zzc.zza("error caused by ", e10);
        }
    }

    public static /* synthetic */ void zzg(zzfsw zzfswVar, Runnable runnable) {
        if (zzfswVar.zzj == null && !zzfswVar.zzf) {
            zzfswVar.zzc.zzc("Initiate binding to the service.", new Object[0]);
            List list = zzfswVar.zze;
            synchronized (list) {
                list.add(runnable);
            }
            zzfsu zzfsuVar = new zzfsu(zzfswVar, null);
            zzfswVar.zzi = zzfsuVar;
            zzfswVar.zzf = true;
            if (!zzfswVar.zzb.bindService(zzfswVar.zzg, zzfsuVar, 1)) {
                zzfswVar.zzc.zzc("Failed to bind to the service.", new Object[0]);
                zzfswVar.zzf = false;
                List list2 = zzfswVar.zze;
                synchronized (list2) {
                    list2.clear();
                }
            }
        } else if (zzfswVar.zzf) {
            zzfswVar.zzc.zzc("Waiting to bind to the service.", new Object[0]);
            List list3 = zzfswVar.zze;
            synchronized (list3) {
                list3.add(runnable);
            }
        } else {
            runnable.run();
        }
    }

    public static /* synthetic */ void zzh(zzfsw zzfswVar) {
        zzfswVar.zzc.zzc("%s : Binder has died.", zzfswVar.zzd);
        List list = zzfswVar.zze;
        synchronized (list) {
            list.clear();
        }
    }

    public static /* synthetic */ void zzi(zzfsw zzfswVar) {
        if (zzfswVar.zzj != null) {
            zzfswVar.zzc.zzc("Unbind from service.", new Object[0]);
            Context context = zzfswVar.zzb;
            ServiceConnection serviceConnection = zzfswVar.zzi;
            serviceConnection.getClass();
            context.unbindService(serviceConnection);
            zzfswVar.zzf = false;
            zzfswVar.zzj = null;
            zzfswVar.zzi = null;
            List list = zzfswVar.zze;
            synchronized (list) {
                list.clear();
            }
        }
    }

    public final void zzo(Runnable runnable) {
        ((Handler) this.zza.zza()).post(new zzfsp(this, runnable));
    }

    public final IInterface zzc() {
        return this.zzj;
    }

    public final void zzm(Runnable runnable) {
        zzo(new zzfsq(this, runnable));
    }

    public final void zzn() {
        zzo(new zzfsr(this));
    }
}
