package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzf implements Handler.Callback {
    public final /* synthetic */ zzm zza;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        zzm zzmVar = this.zza;
        int i10 = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Received response to request: ");
            sb2.append(i10);
            Log.d("MessengerIpcClient", sb2.toString());
        }
        synchronized (zzmVar) {
            zzp<?> zzpVar = zzmVar.zze.get(i10);
            if (zzpVar == null) {
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("Received response for unknown request: ");
                sb3.append(i10);
                Log.w("MessengerIpcClient", sb3.toString());
                return true;
            }
            zzmVar.zze.remove(i10);
            zzmVar.zzf();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                zzpVar.zzc(new zzq(4, "Not supported by GmsCore", null));
                return true;
            }
            zzpVar.zza(data);
            return true;
        }
    }
}
