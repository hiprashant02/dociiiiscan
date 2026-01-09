package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzerd implements zzesv {
    private static String zza;
    private final zzgcd zzb;
    private final Context zzc;

    public zzerd(zzgcd zzgcdVar, Context context) {
        this.zzb = zzgcdVar;
        this.zzc = context;
    }

    public static /* synthetic */ zzere zzc(zzerd zzerdVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfv)).booleanValue()) {
                if (zza == null) {
                    zza = com.google.android.gms.ads.internal.zzv.zzB().zzf(zzerdVar.zzc);
                }
                return new zzere(zza);
            }
            return new zzere(com.google.android.gms.ads.internal.zzv.zzB().zzf(zzerdVar.zzc));
        }
        return new zzere(null);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 27;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zzb.zzb(new zzerc(this));
    }
}
