package com.google.android.gms.internal.consent_sdk;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbr implements Runnable {
    public final /* synthetic */ zzbv zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbr(zzbv zzbvVar, String str) {
        this.zza = zzbvVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzct.zza(this.zza, this.zzb);
    }
}
