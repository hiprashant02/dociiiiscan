package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdwx extends zzdxb {
    private final Context zzg;
    private final Executor zzh;

    public zzdwx(Context context, Executor executor) {
        this.zzg = context;
        this.zzh = executor;
        this.zzf = new zzbud(context, com.google.android.gms.ads.internal.zzv.zzu().zzb(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbuq zzdwzVar;
        synchronized (this.zzb) {
            if (!this.zzd) {
                this.zzd = true;
                try {
                    zzbum zzp = this.zzf.zzp();
                    zzbuy zzbuyVar = this.zze;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmW)).booleanValue()) {
                        zzdwzVar = new zzdxa(this.zza, this.zze);
                    } else {
                        zzdwzVar = new zzdwz(this);
                    }
                    zzp.zzg(zzbuyVar, zzdwzVar);
                } catch (RemoteException | IllegalArgumentException unused) {
                    this.zza.zzd(new zzdxq(1));
                } catch (Throwable th2) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(th2, "RemoteAdRequestClientTask.onConnected");
                    this.zza.zzd(new zzdxq(1));
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdxb, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Cannot connect to remote service, fallback to local instance.");
        this.zza.zzd(new zzdxq(1));
    }

    public final com.google.common.util.concurrent.f zza(zzbuy zzbuyVar) {
        synchronized (this.zzb) {
            if (this.zzc) {
                return this.zza;
            }
            this.zzc = true;
            this.zze = zzbuyVar;
            this.zzf.checkAvailabilityAndConnect();
            zzbzp zzbzpVar = this.zza;
            zzbzpVar.addListener(new zzdww(this), zzbzk.zzg);
            zzdxb.zzc(this.zzg, zzbzpVar, this.zzh);
            return zzbzpVar;
        }
    }
}
