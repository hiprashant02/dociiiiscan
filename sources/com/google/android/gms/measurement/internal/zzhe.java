package com.google.android.gms.measurement.internal;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzhe implements Runnable {
    public final /* synthetic */ zzid zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzhe(zzid zzidVar, String str) {
        this.zza = zzidVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzid zzidVar = this.zza;
        if (zzidVar.zzs.zzh().zzp(this.zzb)) {
            zzidVar.zzs.zzh().zzo();
        }
    }
}
