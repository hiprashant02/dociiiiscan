package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzemm implements zzesv {
    final zzbza zza;
    AppSetIdClient zzb;
    private final ScheduledExecutorService zzc;
    private final zzgcd zzd;
    private final Context zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzemm(Context context, zzbza zzbzaVar, ScheduledExecutorService scheduledExecutorService, zzgcd zzgcdVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdi)).booleanValue()) {
            this.zzb = AppSet.getClient(context);
        }
        this.zze = context;
        this.zza = zzbzaVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzgcdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 11;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        Task<AppSetIdInfo> appSetIdInfo;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzde)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdj)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdf)).booleanValue()) {
                    return zzgbs.zzm(zzfqs.zza(this.zzb.getAppSetIdInfo(), null), new zzemj(), zzbzk.zzg);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdi)).booleanValue()) {
                    appSetIdInfo = zzfct.zza(this.zze);
                } else {
                    appSetIdInfo = this.zzb.getAppSetIdInfo();
                }
                if (appSetIdInfo == null) {
                    return zzgbs.zzh(new zzemn(null, -1));
                }
                com.google.common.util.concurrent.f zzn = zzgbs.zzn(zzfqs.zza(appSetIdInfo, null), new zzemk(), zzbzk.zzg);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdg)).booleanValue()) {
                    zzn = zzgbs.zzo(zzn, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdh)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzgbs.zze(zzn, Exception.class, new zzeml(this), this.zzd);
            }
        }
        return zzgbs.zzh(new zzemn(null, -1));
    }
}
