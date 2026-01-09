package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbgs extends zzaxx implements zzbgu {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbgu
    public final void zze(zzbgk zzbgkVar) {
        Parcel zza = zza();
        zzaxz.zzf(zza, zzbgkVar);
        zzda(1, zza);
    }
}
