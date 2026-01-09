package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeao implements zzfex {
    public final /* synthetic */ zzeat zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzeao(zzeat zzeatVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, String str) {
        this.zza = zzeatVar;
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final Object zza(Object obj) {
        this.zza.zzg((SQLiteDatabase) obj, this.zzb, this.zzc);
        return null;
    }
}
