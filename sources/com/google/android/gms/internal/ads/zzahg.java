package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import okhttp3.internal.ws.RealWebSocket;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzahg {
    private final zzek zza = new zzek(8);
    private int zzb;

    private final long zzb(zzadd zzaddVar) {
        int i10;
        zzek zzekVar = this.zza;
        zzacr zzacrVar = (zzacr) zzaddVar;
        int i11 = 0;
        zzacrVar.zzm(zzekVar.zzN(), 0, 1, false);
        int i12 = zzekVar.zzN()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i12 != 0) {
            int i13 = 128;
            int i14 = 0;
            while (true) {
                i10 = i14 + 1;
                if ((i12 & i13) != 0) {
                    break;
                }
                i13 >>= 1;
                i14 = i10;
            }
            int i15 = i12 & (~i13);
            zzacrVar.zzm(zzekVar.zzN(), 1, i14, false);
            while (i11 < i14) {
                i11++;
                i15 = (zzekVar.zzN()[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i15 << 8);
            }
            this.zzb += i10;
            return i15;
        }
        return Long.MIN_VALUE;
    }

    public final boolean zza(zzadd zzaddVar) {
        long zzb;
        int i10;
        long zzd = zzaddVar.zzd();
        int i11 = (zzd > (-1L) ? 1 : (zzd == (-1L) ? 0 : -1));
        long j10 = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (i11 != 0 && zzd <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j10 = zzd;
        }
        zzek zzekVar = this.zza;
        zzacr zzacrVar = (zzacr) zzaddVar;
        zzacrVar.zzm(zzekVar.zzN(), 0, 4, false);
        this.zzb = 4;
        for (long zzu = zzekVar.zzu(); zzu != 440786851; zzu = ((zzu << 8) & (-256)) | (zzekVar.zzN()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) {
            int i12 = (int) j10;
            int i13 = this.zzb + 1;
            this.zzb = i13;
            if (i13 == i12) {
                return false;
            }
            zzacrVar.zzm(zzekVar.zzN(), 0, 1, false);
        }
        long zzb2 = zzb(zzaddVar);
        long j11 = this.zzb;
        if (zzb2 != Long.MIN_VALUE) {
            long j12 = j11 + zzb2;
            if (i11 == 0 || j12 < zzd) {
                while (true) {
                    int i14 = (this.zzb > j12 ? 1 : (this.zzb == j12 ? 0 : -1));
                    if (i14 < 0) {
                        if (zzb(zzaddVar) == Long.MIN_VALUE || (zzb(zzaddVar)) < 0) {
                            return false;
                        }
                        if (i10 != 0) {
                            int i15 = (int) zzb;
                            zzacrVar.zzl(i15, false);
                            this.zzb += i15;
                        }
                    } else if (i14 == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
