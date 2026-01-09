package com.google.android.gms.internal.ads;

import android.os.SystemClock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzqz {
    private Exception zza;
    private long zzb = -9223372036854775807L;
    private long zzc = -9223372036854775807L;

    public final void zza() {
        this.zza = null;
        this.zzb = -9223372036854775807L;
        this.zzc = -9223372036854775807L;
    }

    public final void zzb(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zza == null) {
            this.zza = exc;
        }
        if (this.zzb == -9223372036854775807L && !zzrf.zzK()) {
            this.zzb = 200 + elapsedRealtime;
        }
        long j10 = this.zzb;
        if (j10 != -9223372036854775807L && elapsedRealtime >= j10) {
            Exception exc2 = this.zza;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.zza;
            zza();
            throw exc3;
        }
        this.zzc = elapsedRealtime + 50;
    }

    public final boolean zzc() {
        if (this.zza == null) {
            return false;
        }
        if (!zzrf.zzK() && SystemClock.elapsedRealtime() >= this.zzc) {
            return false;
        }
        return true;
    }
}
