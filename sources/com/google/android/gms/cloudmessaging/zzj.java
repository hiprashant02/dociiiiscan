package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzj implements Runnable {
    public final /* synthetic */ zzm zza;
    public final /* synthetic */ IBinder zzb;

    public /* synthetic */ zzj(zzm zzmVar, IBinder iBinder) {
        this.zza = zzmVar;
        this.zzb = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzm zzmVar = this.zza;
        IBinder iBinder = this.zzb;
        synchronized (zzmVar) {
            try {
                if (iBinder == null) {
                    zzmVar.zza(0, "Null service connection");
                    return;
                }
                try {
                    zzmVar.zzc = new zzn(iBinder);
                    zzmVar.zza = 2;
                    zzmVar.zzc();
                } catch (RemoteException e10) {
                    zzmVar.zza(0, e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
