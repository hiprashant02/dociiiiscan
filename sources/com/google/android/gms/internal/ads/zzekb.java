package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzekb implements zzekg {
    final /* synthetic */ zzekc zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzekb(zzekc zzekcVar) {
        this.zza = zzekcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzekg
    public final void zza() {
        synchronized (this.zza) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzekg
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcqg zzcqgVar = (zzcqg) obj;
        zzekc zzekcVar = this.zza;
        synchronized (zzekcVar) {
            zzekcVar.zzc = zzcqgVar.zzl();
            zzcqgVar.zzk();
        }
    }
}
