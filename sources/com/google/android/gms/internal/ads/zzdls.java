package com.google.android.gms.internal.ads;

import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdls implements Runnable {
    public final /* synthetic */ zzdlu zza;

    public /* synthetic */ zzdls(zzdlu zzdluVar) {
        this.zza = zzdluVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.zzd();
        } catch (RemoteException e10) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
        }
    }
}
