package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzh implements Runnable {
    public final /* synthetic */ zzm zza;

    public /* synthetic */ zzh(zzm zzmVar) {
        this.zza = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzp<?> poll;
        ScheduledExecutorService scheduledExecutorService;
        Context context;
        zzm zzmVar = this.zza;
        while (true) {
            synchronized (zzmVar) {
                if (zzmVar.zza != 2) {
                    return;
                }
                if (zzmVar.zzd.isEmpty()) {
                    zzmVar.zzf();
                    return;
                }
                poll = zzmVar.zzd.poll();
                zzmVar.zze.put(poll.zza, poll);
                scheduledExecutorService = zzmVar.zzf.zzc;
                scheduledExecutorService.schedule(new zzk(zzmVar, poll), 30L, TimeUnit.SECONDS);
            }
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(poll);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 8);
                sb2.append("Sending ");
                sb2.append(valueOf);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            context = zzmVar.zzf.zzb;
            Messenger messenger = zzmVar.zzb;
            Message obtain = Message.obtain();
            obtain.what = poll.zzc;
            obtain.arg1 = poll.zza;
            obtain.replyTo = messenger;
            Bundle bundle = new Bundle();
            bundle.putBoolean("oneWay", poll.zzb());
            bundle.putString("pkg", context.getPackageName());
            bundle.putBundle("data", poll.zzd);
            obtain.setData(bundle);
            try {
                zzmVar.zzc.zza(obtain);
            } catch (RemoteException e10) {
                zzmVar.zza(2, e10.getMessage());
            }
        }
    }
}
