package com.google.android.gms.internal.consent_sdk;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbe implements Runnable {
    public final /* synthetic */ zzbo zza;
    public final /* synthetic */ zzbc zzb;

    public /* synthetic */ zzbe(zzbo zzboVar, zzbc zzbcVar) {
        this.zza = zzboVar;
        this.zzb = zzbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbo.zza(this.zza, this.zzb);
    }
}
