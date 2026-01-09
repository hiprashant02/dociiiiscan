package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzaxy;
import com.google.android.gms.internal.ads.zzaxz;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public abstract class zzcd extends zzaxy implements zzce {
    public zzcd() {
        super("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzaxy
    protected final boolean zzdD(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            zzaxz.zzc(parcel);
            zzf((zzfp) zzaxz.zza(parcel, zzfp.CREATOR));
        } else {
            zzaxz.zzc(parcel);
            zze((zzfp) zzaxz.zza(parcel, zzfp.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
