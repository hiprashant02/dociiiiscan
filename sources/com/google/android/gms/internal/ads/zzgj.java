package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgj {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzaq.zzb("media3.datasource");
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "DataSpec[GET" + TokenAuthenticationScheme.SCHEME_DELIMITER + obj + ", " + this.zze + ", " + this.zzf + ", null, " + this.zzg + b9.i.f23668e;
    }

    public final zzgh zza() {
        return new zzgh(this, null);
    }

    public final boolean zzb(int i10) {
        if ((this.zzg & i10) == i10) {
            return true;
        }
        return false;
    }

    private zzgj(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        boolean z10 = false;
        boolean z11 = j11 >= 0;
        zzdc.zzd(z11);
        zzdc.zzd(z11);
        if (j12 <= 0) {
            j12 = j12 == -1 ? -1L : j12;
            zzdc.zzd(z10);
            uri.getClass();
            this.zza = uri;
            this.zzb = 1;
            this.zzc = null;
            this.zzd = Collections.unmodifiableMap(new HashMap(map));
            this.zze = j11;
            this.zzf = j12;
            this.zzg = i11;
        }
        z10 = true;
        zzdc.zzd(z10);
        uri.getClass();
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zze = j11;
        this.zzf = j12;
        this.zzg = i11;
    }

    @Deprecated
    public zzgj(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, null, 0, null);
    }
}
