package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbwk;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzfl implements Runnable {
    public final /* synthetic */ zzbwk zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzbwk zzbwkVar = this.zza;
        if (zzbwkVar != null) {
            try {
                zzbwkVar.zze(1);
            } catch (RemoteException e10) {
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
            }
        }
    }
}
