package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbur extends zzaxx {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbur(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
    }

    public final void zze(com.google.android.gms.ads.internal.util.zzbb zzbbVar) {
        Parcel zza = zza();
        zzaxz.zzd(zza, zzbbVar);
        zzda(2, zza);
    }

    public final void zzf(String str, zzbui zzbuiVar) {
        Parcel zza = zza();
        zza.writeString(str);
        zzaxz.zzd(zza, zzbuiVar);
        zzda(1, zza);
    }
}
