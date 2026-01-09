package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzs implements Runnable {
    public final /* synthetic */ ConsentInformation.a zza;
    public final /* synthetic */ zzg zzb;

    public /* synthetic */ zzs(ConsentInformation.a aVar, zzg zzgVar) {
        this.zza = aVar;
        this.zzb = zzgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.onConsentInfoUpdateFailure(this.zzb.zza());
    }
}
