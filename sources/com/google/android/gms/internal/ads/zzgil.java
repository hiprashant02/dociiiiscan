package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgil {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzgii(), zzgih.class, zzgcy.class);
    private static final zzgdi zzc = zzgli.zzd("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzgcy.class, zzgsn.SYMMETRIC, zzgui.zzg());
    private static final zzglz zzd = new zzgij();
    private static final zzglx zze = new zzgik();

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzgkl.zza;
            zzgkl.zze(zzgmi.zzc());
            zzgmf.zza().zzc(zzb);
            zzgme zzb2 = zzgme.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("XCHACHA20_POLY1305", zzgin.zzc(zzgim.zza));
            hashMap.put("XCHACHA20_POLY1305_RAW", zzgin.zzc(zzgim.zzc));
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            zzgly.zzb().zzc(zze, zzgin.class);
            zzgma.zza().zzb(zzd, zzgin.class);
            zzgkx.zzc().zzd(zzc, true);
            return;
        }
        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
    }
}
