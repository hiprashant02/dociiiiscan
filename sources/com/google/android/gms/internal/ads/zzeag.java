package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbbn;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeag {
    private final zzbbg zza;
    private final Context zzb;
    private final zzdzl zzc;
    private final VersionInfoParcel zzd;

    public zzeag(Context context, VersionInfoParcel versionInfoParcel, zzbbg zzbbgVar, zzdzl zzdzlVar) {
        this.zzb = context;
        this.zzd = versionInfoParcel;
        this.zza = zzbbgVar;
        this.zzc = zzdzlVar;
    }

    public static /* synthetic */ Void zza(zzeag zzeagVar, boolean z10, SQLiteDatabase sQLiteDatabase) {
        if (z10) {
            zzeagVar.zzb.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor query = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    arrayList.add(zzbbn.zzaf.zza.zzx(query.getBlob(query.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (zzgyk e10) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to deserialize proto from offline signals database:");
                    com.google.android.gms.ads.internal.util.client.zzo.zzg(e10.getMessage());
                }
            }
            query.close();
            Context context = zzeagVar.zzb;
            zzbbn.zzaf.zzc zzi = zzbbn.zzaf.zzi();
            zzi.zzv(context.getPackageName());
            zzi.zzy(Build.MODEL);
            zzi.zzA(zzeaa.zza(sQLiteDatabase, 0));
            zzi.zzh(arrayList);
            zzi.zzE(zzeaa.zza(sQLiteDatabase, 1));
            zzi.zzx(zzeaa.zza(sQLiteDatabase, 3));
            zzi.zzF(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
            int i11 = 2;
            zzi.zzB(zzeaa.zzb(sQLiteDatabase, 2));
            zzbbn.zzaf zzbr = zzi.zzbr();
            int size = arrayList.size();
            long j10 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                zzbbn.zzaf.zza zzaVar = (zzbbn.zzaf.zza) arrayList.get(i12);
                if (zzaVar.zzk() == zzbbn.zzq.ENUM_TRUE && zzaVar.zze() > j10) {
                    j10 = zzaVar.zze();
                }
            }
            if (j10 != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", Long.valueOf(j10));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            zzbbg zzbbgVar = zzeagVar.zza;
            zzbbgVar.zzb(new zzeae(zzbr));
            VersionInfoParcel versionInfoParcel = zzeagVar.zzd;
            zzbbn.zzar.zza zzd = zzbbn.zzar.zzd();
            zzd.zzg(versionInfoParcel.buddyApkVersion);
            zzd.zzi(versionInfoParcel.clientJarVersion);
            if (true == versionInfoParcel.isClientJar) {
                i11 = 0;
            }
            zzd.zzh(i11);
            zzbbgVar.zzb(new zzeaf(zzd.zzbr()));
            zzbbgVar.zzc(10004);
            zzeaa.zze(sQLiteDatabase);
        }
        return null;
    }

    public final void zzb(boolean z10) {
        try {
            this.zzc.zza(new zzead(this, z10));
        } catch (Exception e10) {
            String valueOf = String.valueOf(e10.getMessage());
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error in offline signals database startup: ".concat(valueOf));
        }
    }
}
