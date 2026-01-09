package com.google.android.gms.internal.ads;

import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdcb extends zzdat implements zzdcd {
    public zzdcb(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zza(String str) {
        zzq(new zzdbv("MalformedJson"));
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zzb(String str, String str2) {
        zzq(new zzdby(str, str2));
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zzc(String str) {
        zzq(new zzdbx(str));
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zzd(String str) {
        zzq(new zzdbz(str));
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zze() {
        zzq(new zzdca());
    }

    @Override // com.google.android.gms.internal.ads.zzdcd
    public final void zzf() {
        zzq(new zzdbw());
    }
}
