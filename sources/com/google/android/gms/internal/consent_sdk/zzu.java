package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzu implements Runnable {
    public final /* synthetic */ zzw zza;
    public final /* synthetic */ ConsentInformation.b zzb;
    public final /* synthetic */ zzab zzc;

    public /* synthetic */ zzu(zzw zzwVar, ConsentInformation.b bVar, zzab zzabVar) {
        this.zza = zzwVar;
        this.zzb = bVar;
        this.zzc = zzabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzw.zzb(this.zza, this.zzb, this.zzc);
    }
}
