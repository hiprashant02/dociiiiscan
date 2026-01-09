package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdiw implements View.OnClickListener {
    String zza;
    Long zzb;
    WeakReference zzc;
    private final zzdmt zzd;
    private final Clock zze;
    private zzbhk zzf;
    private zzbjj zzg;

    public zzdiw(zzdmt zzdmtVar, Clock clock) {
        this.zzd = zzdmtVar;
        this.zze = clock;
    }

    private final void zzd() {
        View view;
        this.zza = null;
        this.zzb = null;
        WeakReference weakReference = this.zzc;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            view.setClickable(false);
            view.setOnClickListener(null);
            this.zzc = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeakReference weakReference = this.zzc;
        if (weakReference != null && weakReference.get() == view) {
            if (this.zza != null && this.zzb != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("id", this.zza);
                hashMap.put("time_interval", String.valueOf(this.zze.currentTimeMillis() - this.zzb.longValue()));
                hashMap.put("messageType", "onePointFiveClick");
                this.zzd.zzj("sendMessageToNativeJs", hashMap);
            }
            zzd();
        }
    }

    public final zzbhk zza() {
        return this.zzf;
    }

    public final void zzb() {
        if (this.zzf != null && this.zzb != null) {
            zzd();
            try {
                this.zzf.zze();
            } catch (RemoteException e10) {
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
            }
        }
    }

    public final void zzc(zzbhk zzbhkVar) {
        this.zzf = zzbhkVar;
        zzbjj zzbjjVar = this.zzg;
        if (zzbjjVar != null) {
            this.zzd.zzn("/unconfirmedClick", zzbjjVar);
        }
        zzdiv zzdivVar = new zzdiv(this, zzbhkVar);
        this.zzg = zzdivVar;
        this.zzd.zzl("/unconfirmedClick", zzdivVar);
    }
}
