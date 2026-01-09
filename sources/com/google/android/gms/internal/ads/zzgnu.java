package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgnu {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public /* synthetic */ zzgnu(zzgnq zzgnqVar, zzgnt zzgntVar) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        map = zzgnqVar.zza;
        this.zza = new HashMap(map);
        map2 = zzgnqVar.zzb;
        this.zzb = new HashMap(map2);
        map3 = zzgnqVar.zzc;
        this.zzc = new HashMap(map3);
        map4 = zzgnqVar.zzd;
        this.zzd = new HashMap(map4);
    }

    public final zzgdh zza(zzgnp zzgnpVar, zzgdz zzgdzVar) {
        zzgnr zzgnrVar = new zzgnr(zzgnpVar.getClass(), zzgnpVar.zzd(), null);
        Map map = this.zzb;
        if (map.containsKey(zzgnrVar)) {
            return ((zzglb) map.get(zzgnrVar)).zza(zzgnpVar, zzgdzVar);
        }
        String obj = zzgnrVar.toString();
        throw new GeneralSecurityException("No Key Parser for requested key type " + obj + " available");
    }

    public final zzgdv zzb(zzgnp zzgnpVar) {
        zzgnr zzgnrVar = new zzgnr(zzgnpVar.getClass(), zzgnpVar.zzd(), null);
        Map map = this.zzd;
        if (map.containsKey(zzgnrVar)) {
            return ((zzgmn) map.get(zzgnrVar)).zza(zzgnpVar);
        }
        String obj = zzgnrVar.toString();
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + obj + " available");
    }

    public final zzgnp zzc(zzgdh zzgdhVar, Class cls, zzgdz zzgdzVar) {
        zzgns zzgnsVar = new zzgns(zzgdhVar.getClass(), cls, null);
        Map map = this.zza;
        if (map.containsKey(zzgnsVar)) {
            return ((zzglf) map.get(zzgnsVar)).zza(zzgdhVar, zzgdzVar);
        }
        String obj = zzgnsVar.toString();
        throw new GeneralSecurityException("No Key serializer for " + obj + " available");
    }

    public final zzgnp zzd(zzgdv zzgdvVar, Class cls) {
        zzgns zzgnsVar = new zzgns(zzgdvVar.getClass(), cls, null);
        Map map = this.zzc;
        if (map.containsKey(zzgnsVar)) {
            return ((zzgmr) map.get(zzgnsVar)).zza(zzgdvVar);
        }
        String obj = zzgnsVar.toString();
        throw new GeneralSecurityException("No Key Format serializer for " + obj + " available");
    }

    public final boolean zzi(zzgnp zzgnpVar) {
        return this.zzb.containsKey(new zzgnr(zzgnpVar.getClass(), zzgnpVar.zzd(), null));
    }

    public final boolean zzj(zzgnp zzgnpVar) {
        return this.zzd.containsKey(new zzgnr(zzgnpVar.getClass(), zzgnpVar.zzd(), null));
    }
}
