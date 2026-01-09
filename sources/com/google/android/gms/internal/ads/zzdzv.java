package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.internal.ads.zzbbn;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdzv implements zzfex {
    public final /* synthetic */ zzdzw zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ ArrayList zzc;
    public final /* synthetic */ zzbbn.zzab zzd;
    public final /* synthetic */ zzbbn.zzaf.zzd zze;

    public /* synthetic */ zzdzv(zzdzw zzdzwVar, boolean z10, ArrayList arrayList, zzbbn.zzab zzabVar, zzbbn.zzaf.zzd zzdVar) {
        this.zza = zzdzwVar;
        this.zzb = z10;
        this.zzc = arrayList;
        this.zzd = zzabVar;
        this.zze = zzdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final Object zza(Object obj) {
        zzdzp zzdzpVar;
        zzdzx zzdzxVar = this.zza.zzb;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (!zzdzxVar.zzf()) {
            zzbbn.zzaf.zzd zzdVar = this.zze;
            zzbbn.zzab zzabVar = this.zzd;
            ArrayList arrayList = this.zzc;
            boolean z10 = this.zzb;
            byte[] zze = zzdzx.zze(zzdzxVar, z10, arrayList, zzabVar, zzdVar);
            zzeaa.zzf(sQLiteDatabase, z10, true);
            zzdzpVar = zzdzxVar.zzf;
            zzeaa.zzc(sQLiteDatabase, zzdzpVar.zzd(), zze);
            return null;
        }
        return null;
    }
}
