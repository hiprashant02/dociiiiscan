package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfif {
    private final com.google.android.gms.ads.internal.util.client.zzx zza;
    private final com.google.android.gms.ads.internal.util.client.zzu zzb;
    private final zzgce zzc;
    private final zzfig zzd;

    public zzfif(com.google.android.gms.ads.internal.util.client.zzx zzxVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzgce zzgceVar, zzfig zzfigVar) {
        this.zza = zzxVar;
        this.zzb = zzuVar;
        this.zzc = zzgceVar;
        this.zzd = zzfigVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzfif zzfifVar, int i10, long j10, String str, com.google.android.gms.ads.internal.util.client.zzt zztVar) {
        if (zztVar != com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE) {
            return zzgbs.zzh(zztVar);
        }
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = zzfifVar.zza;
        long zzb = zzxVar.zzb();
        if (i10 != 1) {
            zzb = (long) (zzxVar.zza() * j10);
        }
        return zzfifVar.zze(str, zzb, i10 + 1);
    }

    private final com.google.common.util.concurrent.f zze(String str, long j10, int i10) {
        String str2;
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        if (i10 > zzxVar.zzc()) {
            zzfig zzfigVar = this.zzd;
            if (zzfigVar != null && zzxVar.zzd()) {
                zzfigVar.zza(str, "", 2);
                return zzgbs.zzh(com.google.android.gms.ads.internal.util.client.zzt.BUFFERED);
            }
            return zzgbs.zzh(com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziG)).booleanValue()) {
            Uri parse = Uri.parse(str);
            String encodedQuery = parse.getEncodedQuery();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            clearQuery.appendQueryParameter("pa", Integer.toString(i10));
            str2 = String.valueOf(clearQuery.build()) + "&" + encodedQuery;
        } else {
            str2 = str;
        }
        zzfie zzfieVar = new zzfie(this, i10, j10, str);
        if (j10 == 0) {
            zzgce zzgceVar = this.zzc;
            return zzgbs.zzn(zzgceVar.zzb(new zzfid(this, str2)), zzfieVar, zzgceVar);
        }
        zzgce zzgceVar2 = this.zzc;
        return zzgbs.zzn(zzgceVar2.zzc(new zzfic(this, str2), j10, TimeUnit.MILLISECONDS), zzfieVar, zzgceVar2);
    }

    public final com.google.common.util.concurrent.f zzd(String str) {
        try {
            return zze(str, 0L, 1);
        } catch (NullPointerException | RejectedExecutionException unused) {
            return zzgbs.zzh(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
        }
    }
}
