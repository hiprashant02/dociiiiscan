package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzesf implements zzesv {
    private final zzbxw zza;
    private final zzgcd zzb;
    private final Context zzc;

    public zzesf(zzbxw zzbxwVar, zzgcd zzgcdVar, Context context) {
        this.zza = zzbxwVar;
        this.zzb = zzgcdVar;
        this.zzc = context;
    }

    public static /* synthetic */ zzesg zzc(zzesf zzesfVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        zzbxw zzbxwVar = zzesfVar.zza;
        Context context = zzesfVar.zzc;
        if (!zzbxwVar.zzp(context)) {
            return new zzesg(null, null, null, null, null);
        }
        String zze = zzbxwVar.zze(context);
        if (zze == null) {
            str = "";
        } else {
            str = zze;
        }
        String zzc = zzbxwVar.zzc(context);
        if (zzc == null) {
            str2 = "";
        } else {
            str2 = zzc;
        }
        String zzb = zzbxwVar.zzb(context);
        if (zzb == null) {
            str3 = "";
        } else {
            str3 = zzb;
        }
        boolean zzp = zzbxwVar.zzp(context);
        Long l10 = null;
        if (true != zzp) {
            str4 = null;
        } else {
            str4 = "fa";
        }
        if ("TIME_OUT".equals(str2)) {
            l10 = (Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzax);
        }
        Long l11 = l10;
        if (str4 == null) {
            str5 = "";
        } else {
            str5 = str4;
        }
        return new zzesg(str, str2, str3, str5, l11);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 34;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zzb.zzb(new zzese(this));
    }
}
