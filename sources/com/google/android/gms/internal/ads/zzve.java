package com.google.android.gms.internal.ads;

import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzve implements zzdk {
    public final /* synthetic */ zzvi zza;
    public final /* synthetic */ zzup zzb;
    public final /* synthetic */ zzuu zzc;
    public final /* synthetic */ IOException zzd;
    public final /* synthetic */ boolean zze;

    public /* synthetic */ zzve(zzvi zzviVar, zzup zzupVar, zzuu zzuuVar, IOException iOException, boolean z10) {
        this.zza = zzviVar;
        this.zzb = zzupVar;
        this.zzc = zzuuVar;
        this.zzd = iOException;
        this.zze = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzdk
    public final void zza(Object obj) {
        ((zzvj) obj).zzaj(0, this.zza.zzb, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
