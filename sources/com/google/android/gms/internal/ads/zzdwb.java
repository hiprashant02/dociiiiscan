package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdwb implements zzhey {
    private final zzhfh zza;

    public zzdwb(zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    /* renamed from: zza */
    public final String zzb() {
        String packageName = ((zzcgs) this.zza).zza().getPackageName();
        zzhfg.zzb(packageName);
        return packageName;
    }
}
