package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzbye extends zzaxy implements zzbyf {
    public zzbye() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzaxy
    protected final boolean zzdD(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return false;
                }
                zzaxz.zzc(parcel);
                zzc(parcel.readString(), parcel.readString(), (Bundle) zzaxz.zza(parcel, Bundle.CREATOR));
            } else {
                String readString = parcel.readString();
                zzaxz.zzc(parcel);
                zzb(readString);
            }
        } else {
            parcel.readString();
            parcel.readString();
            zzaxz.zzc(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
