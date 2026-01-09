package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzblj extends zzaxx implements zzbll {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzblj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbll
    public final void zze(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        zzda(3, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbll
    public final void zzf() {
        zzda(2, zza());
    }
}
