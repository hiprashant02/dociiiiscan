package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzhc implements Runnable {
    public final /* synthetic */ zzid zza;
    public final /* synthetic */ Bundle zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzhc(zzid zzidVar, Bundle bundle, long j10) {
        this.zza = zzidVar;
        this.zzb = bundle;
        this.zzc = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzid zzidVar = this.zza;
        Bundle bundle = this.zzb;
        long j10 = this.zzc;
        if (TextUtils.isEmpty(zzidVar.zzs.zzh().zzm())) {
            zzidVar.zzR(bundle, 0, j10);
        } else {
            zzidVar.zzs.zzay().zzl().zza("Using developer consent only; google app id found");
        }
    }
}
