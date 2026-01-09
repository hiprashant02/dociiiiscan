package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbbh implements Runnable {
    public final /* synthetic */ zzbbm zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzbbh(zzbbm zzbbmVar, Context context) {
        this.zza = zzbbmVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfg)).booleanValue();
        zzbbm zzbbmVar = this.zza;
        Context context = this.zzb;
        if (booleanValue) {
            try {
                zzbbmVar.zza = (zzayc) com.google.android.gms.ads.internal.util.client.zzs.zzb(context, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", new zzbbi());
                zzbbmVar.zza.zze(ObjectWrapper.wrap(context), "GMA_SDK");
                zzbbmVar.zzb = true;
            } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException unused) {
                com.google.android.gms.ads.internal.util.client.zzo.zze("Cannot dynamite load clearcut");
            }
        }
    }
}
