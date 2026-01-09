package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbax implements Runnable {
    public final /* synthetic */ zzbba zza;
    public final /* synthetic */ zzbar zzb;
    public final /* synthetic */ zzbas zzc;
    public final /* synthetic */ zzbzp zzd;

    public /* synthetic */ zzbax(zzbba zzbbaVar, zzbar zzbarVar, zzbas zzbasVar, zzbzp zzbzpVar) {
        this.zza = zzbbaVar;
        this.zzb = zzbarVar;
        this.zzc = zzbasVar;
        this.zzd = zzbzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbap zzf;
        zzbba zzbbaVar = this.zza;
        zzbar zzbarVar = this.zzb;
        zzbzp zzbzpVar = this.zzd;
        try {
            zzbau zzq = zzbarVar.zzq();
            boolean zzp = zzbarVar.zzp();
            zzbas zzbasVar = this.zzc;
            if (zzp) {
                zzf = zzq.zzg(zzbasVar);
            } else {
                zzf = zzq.zzf(zzbasVar);
            }
            if (!zzf.zze()) {
                zzbzpVar.zzd(new RuntimeException("No entry contents."));
                zzbbc.zze(zzbbaVar.zzc);
                return;
            }
            zzbaz zzbazVar = new zzbaz(zzbbaVar, zzf.zzc(), 1);
            int read = zzbazVar.read();
            if (read != -1) {
                zzbazVar.unread(read);
                zzbzpVar.zzc(zzbbe.zzb(zzbazVar, zzf.zzd(), zzf.zzg(), zzf.zza(), zzf.zzf()));
                return;
            }
            throw new IOException("Unable to read from cache.");
        } catch (RemoteException | IOException e10) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to obtain a cache service instance.", e10);
            zzbzpVar.zzd(e10);
            zzbbc.zze(zzbbaVar.zzc);
        }
    }
}
