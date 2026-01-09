package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdhz {
    zzbgu zza;
    zzbgr zzb;
    zzbhh zzc;
    zzbhe zzd;
    zzbmc zze;
    final androidx.collection.h zzf = new androidx.collection.h();
    final androidx.collection.h zzg = new androidx.collection.h();

    public final zzdhz zza(zzbgr zzbgrVar) {
        this.zzb = zzbgrVar;
        return this;
    }

    public final zzdhz zzb(zzbgu zzbguVar) {
        this.zza = zzbguVar;
        return this;
    }

    public final zzdhz zzc(String str, zzbha zzbhaVar, zzbgx zzbgxVar) {
        this.zzf.put(str, zzbhaVar);
        if (zzbgxVar != null) {
            this.zzg.put(str, zzbgxVar);
        }
        return this;
    }

    public final zzdhz zzd(zzbmc zzbmcVar) {
        this.zze = zzbmcVar;
        return this;
    }

    public final zzdhz zze(zzbhe zzbheVar) {
        this.zzd = zzbheVar;
        return this;
    }

    public final zzdhz zzf(zzbhh zzbhhVar) {
        this.zzc = zzbhhVar;
        return this;
    }

    public final zzdib zzg() {
        return new zzdib(this);
    }
}
