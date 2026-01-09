package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzerx implements Runnable {
    public final /* synthetic */ zzesb zza;
    public final /* synthetic */ zzbqx zzb;
    public final /* synthetic */ Bundle zzc;
    public final /* synthetic */ List zzd;
    public final /* synthetic */ zzeiq zze;
    public final /* synthetic */ zzbzp zzf;

    public /* synthetic */ zzerx(zzesb zzesbVar, zzbqx zzbqxVar, Bundle bundle, List list, zzeiq zzeiqVar, zzbzp zzbzpVar) {
        this.zza = zzesbVar;
        this.zzb = zzbqxVar;
        this.zzc = bundle;
        this.zzd = list;
        this.zze = zzeiqVar;
        this.zzf = zzbzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzesb.zze(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
