package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcul {
    private final Context zza;
    private final zzfbp zzb;
    private final Bundle zzc;
    private final zzfbh zzd;
    private final zzcuc zze;
    private final zzeck zzf;
    private final int zzg;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzcul(zzcuj zzcujVar, zzcuk zzcukVar) {
        this.zza = zzcuj.zzb(zzcujVar);
        this.zzb = zzcuj.zzo(zzcujVar);
        this.zzc = zzcuj.zzc(zzcujVar);
        this.zzd = zzcuj.zzn(zzcujVar);
        this.zze = zzcuj.zzd(zzcujVar);
        this.zzf = zzcuj.zzm(zzcujVar);
        this.zzg = zzcuj.zza(zzcujVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zza() {
        return this.zzg;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Context zzb(Context context) {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Bundle zzc() {
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzcuc zzd() {
        return this.zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzcuj zze() {
        zzcuj zzcujVar = new zzcuj();
        zzcujVar.zzf(this.zza);
        zzcujVar.zzk(this.zzb);
        zzcujVar.zzg(this.zzc);
        zzcujVar.zzh(this.zze);
        zzcujVar.zze(this.zzf);
        return zzcujVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzeck zzf(String str) {
        zzeck zzeckVar = this.zzf;
        if (zzeckVar != null) {
            return zzeckVar;
        }
        return new zzeck(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfbh zzg() {
        return this.zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfbp zzh() {
        return this.zzb;
    }
}
