package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import com.google.android.ump.ConsentInformation;
import wb.c;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzv implements Runnable {
    public final /* synthetic */ zzw zza;
    public final /* synthetic */ Activity zzb;
    public final /* synthetic */ c zzc;
    public final /* synthetic */ ConsentInformation.b zzd;
    public final /* synthetic */ ConsentInformation.a zze;

    public /* synthetic */ zzv(zzw zzwVar, Activity activity, c cVar, ConsentInformation.b bVar, ConsentInformation.a aVar) {
        this.zza = zzwVar;
        this.zzb = activity;
        this.zzc = cVar;
        this.zzd = bVar;
        this.zze = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzw.zza(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
