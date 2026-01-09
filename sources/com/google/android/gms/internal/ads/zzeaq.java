package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeaq implements Runnable {
    public final /* synthetic */ SQLiteDatabase zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zzc;

    public /* synthetic */ zzeaq(SQLiteDatabase sQLiteDatabase, String str, com.google.android.gms.ads.internal.util.client.zzu zzuVar) {
        this.zza = sQLiteDatabase;
        this.zzb = str;
        this.zzc = zzuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzeat.zzf(this.zza, this.zzb, this.zzc);
    }
}
