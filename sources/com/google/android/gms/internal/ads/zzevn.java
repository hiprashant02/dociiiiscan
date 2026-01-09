package com.google.android.gms.internal.ads;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzevn implements zzesv {
    private final zzbza zza;
    private final boolean zzb;
    private final boolean zzc;
    private final ScheduledExecutorService zzd;
    private final zzgcd zze;
    private final int zzf;
    private final int zzg;

    public zzevn(zzbza zzbzaVar, boolean z10, boolean z11, zzbyp zzbypVar, zzgcd zzgcdVar, String str, ScheduledExecutorService scheduledExecutorService, int i10, int i11) {
        this.zza = zzbzaVar;
        this.zzb = z10;
        this.zzc = z11;
        this.zze = zzgcdVar;
        this.zzd = scheduledExecutorService;
        this.zzf = i10;
        this.zzg = i11;
    }

    public static /* synthetic */ zzevo zzc(zzevn zzevnVar, Exception exc) {
        zzevnVar.zza.zzw(exc, "TrustlessTokenSignal");
        return new zzevo(null);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 50;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        boolean z10;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgX)).booleanValue() && this.zzc) {
            return zzgbs.zzh(new zzevo(null));
        }
        if (this.zzg != 2) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgZ)).booleanValue()) {
                z10 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzha)).split(SchemaConstants.SEPARATOR_COMMA)).contains(String.valueOf(this.zzf));
            } else {
                z10 = this.zzb;
            }
            if (!z10) {
                return zzgbs.zzh(new zzevo(null));
            }
            com.google.common.util.concurrent.f zzh = zzgbs.zzh(null);
            zzevl zzevlVar = new zzevl();
            zzgcd zzgcdVar = this.zze;
            return zzgbs.zze(zzgbs.zzo(zzgbs.zzm(zzh, zzevlVar, zzgcdVar), ((Long) zzbew.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzd), Exception.class, new zzevm(this), zzgcdVar);
        }
        return zzgbs.zzh(new zzevo(null));
    }
}
