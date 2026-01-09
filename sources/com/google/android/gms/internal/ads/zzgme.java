package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgme {
    private static final zzgme zza = new zzgme();
    private final Map zzb = new HashMap();

    zzgme() {
    }

    public static zzgme zzb() {
        return zza;
    }

    public final synchronized zzgdv zza(String str) {
        Map map;
        map = this.zzb;
        if (map.containsKey("AES128_GCM")) {
        } else {
            throw new GeneralSecurityException("Name AES128_GCM does not exist");
        }
        return (zzgdv) map.get("AES128_GCM");
    }

    public final synchronized void zzc(String str, zzgdv zzgdvVar) {
        Map map = this.zzb;
        if (map.containsKey(str)) {
            if (((zzgdv) map.get(str)).equals(zzgdvVar)) {
                return;
            }
            String valueOf = String.valueOf(map.get(str));
            String valueOf2 = String.valueOf(zzgdvVar);
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + valueOf + "), cannot insert " + valueOf2);
        }
        map.put(str, zzgdvVar);
    }

    public final synchronized void zzd(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzc((String) entry.getKey(), (zzgdv) entry.getValue());
        }
    }
}
