package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzfqx extends zzaxy implements zzfqy {
    public zzfqx() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    @Override // com.google.android.gms.internal.ads.zzaxy
    protected final boolean zzdD(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zzaxz.zzc(parcel);
            zzb((Bundle) zzaxz.zza(parcel, Bundle.CREATOR));
            return true;
        }
        return false;
    }
}
