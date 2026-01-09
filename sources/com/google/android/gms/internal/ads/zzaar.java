package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaar {
    private final Context zza;
    private final zzabb zzb;
    private zzby zzc;
    private zzca zzd;
    private final List zze = zzfww.zzn();
    private final zzbv zzf = zzbv.zza;
    private zzdg zzg = zzdg.zza;
    private boolean zzh;

    public zzaar(Context context, zzabb zzabbVar) {
        this.zza = context.getApplicationContext();
        this.zzb = zzabbVar;
    }

    public static /* bridge */ /* synthetic */ Context zza(zzaar zzaarVar) {
        return zzaarVar.zza;
    }

    public static /* bridge */ /* synthetic */ zzbv zzb(zzaar zzaarVar) {
        return zzaarVar.zzf;
    }

    public static /* bridge */ /* synthetic */ zzca zzc(zzaar zzaarVar) {
        return zzaarVar.zzd;
    }

    public static /* bridge */ /* synthetic */ zzdg zzd(zzaar zzaarVar) {
        return zzaarVar.zzg;
    }

    public static /* bridge */ /* synthetic */ zzabb zzg(zzaar zzaarVar) {
        return zzaarVar.zzb;
    }

    public static /* bridge */ /* synthetic */ List zzh(zzaar zzaarVar) {
        return zzaarVar.zze;
    }

    public final zzaar zze(zzdg zzdgVar) {
        this.zzg = zzdgVar;
        return this;
    }

    public final zzaax zzf() {
        zzdc.zzf(!this.zzh);
        if (this.zzd == null) {
            if (this.zzc == null) {
                this.zzc = new zzaau(false);
            }
            this.zzd = new zzaav(this.zzc);
        }
        zzaax zzaaxVar = new zzaax(this, null);
        this.zzh = true;
        return zzaaxVar;
    }
}
