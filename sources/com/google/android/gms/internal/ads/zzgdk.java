package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgdk {
    public static final zzgdv zza(zzgdv zzgdvVar) {
        if (zzgdvVar != null) {
            return zzgdvVar;
        }
        return zzgeb.zza(zzb(null).zzaV());
    }

    static final zzgst zzb(zzgdv zzgdvVar) {
        try {
            return ((zzgnm) zzgmi.zzc().zze(null, zzgnm.class)).zzc();
        } catch (GeneralSecurityException e10) {
            throw new zzgnw("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat("null"), e10);
        }
    }
}
