package com.google.android.gms.internal.mlkit_common;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpp implements Runnable {
    public final /* synthetic */ zzpr zza;
    public final /* synthetic */ zzpi zzb;
    public final /* synthetic */ zzlf zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzpp(zzpr zzprVar, zzpi zzpiVar, zzlf zzlfVar, String str) {
        this.zza = zzprVar;
        this.zzb = zzpiVar;
        this.zzc = zzlfVar;
        this.zzd = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb(this.zzb, this.zzc, this.zzd);
    }
}
