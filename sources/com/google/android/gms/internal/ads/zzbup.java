package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzbup extends zzaxy implements zzbuq {
    public zzbup() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzaxy
    protected final boolean zzdD(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return false;
                }
                zzaxz.zzc(parcel);
                zzg((ParcelFileDescriptor) zzaxz.zza(parcel, ParcelFileDescriptor.CREATOR), (zzbuy) zzaxz.zza(parcel, zzbuy.CREATOR));
            } else {
                zzaxz.zzc(parcel);
                zze((com.google.android.gms.ads.internal.util.zzbb) zzaxz.zza(parcel, com.google.android.gms.ads.internal.util.zzbb.CREATOR));
            }
        } else {
            zzaxz.zzc(parcel);
            zzf((ParcelFileDescriptor) zzaxz.zza(parcel, ParcelFileDescriptor.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
