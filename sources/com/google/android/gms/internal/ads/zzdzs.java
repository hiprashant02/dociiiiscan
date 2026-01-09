package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.internal.ads.zzbbn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdzs implements zzfex {
    public final /* synthetic */ zzdzt zza;
    public final /* synthetic */ long zzb;

    public /* synthetic */ zzdzs(zzdzt zzdztVar, long j10) {
        this.zza = zzdztVar;
        this.zzb = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final Object zza(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (!this.zza.zzf()) {
            long j10 = this.zzb;
            zzbbn.zzaf.zza.C0323zza zzn = zzbbn.zzaf.zza.zzn();
            zzn.zzP(j10);
            byte[] zzaV = zzn.zzbr().zzaV();
            zzeaa.zzf(sQLiteDatabase, false, false);
            zzeaa.zzc(sQLiteDatabase, j10, zzaV);
            return null;
        }
        return null;
    }
}
