package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbgp extends zzaxx implements zzbgr {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbgr
    public final void zze(zzbgi zzbgiVar) {
        Parcel zza = zza();
        zzaxz.zzf(zza, zzbgiVar);
        zzda(1, zza);
    }
}
