package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzaoa implements zzanz {
    private final zzadf zza;
    private final zzaei zzb;
    private final zzaoc zzc;
    private final zzz zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzaoa(zzadf zzadfVar, zzaei zzaeiVar, zzaoc zzaocVar, String str, int i10) {
        this.zza = zzadfVar;
        this.zzb = zzaeiVar;
        this.zzc = zzaocVar;
        int i11 = zzaocVar.zzb * zzaocVar.zze;
        int i12 = zzaocVar.zzd;
        int i13 = i11 / 8;
        if (i12 == i13) {
            int i14 = zzaocVar.zzc * i13;
            int i15 = i14 * 8;
            int max = Math.max(i13, i14 / 10);
            this.zze = max;
            zzx zzxVar = new zzx();
            zzxVar.zzE("audio/wav");
            zzxVar.zzad(str);
            zzxVar.zzA(i15);
            zzxVar.zzY(i15);
            zzxVar.zzT(max);
            zzxVar.zzB(zzaocVar.zzb);
            zzxVar.zzae(zzaocVar.zzc);
            zzxVar.zzX(i10);
            this.zzd = zzxVar.zzaj();
            return;
        }
        throw zzaz.zza("Expected block size: " + i13 + "; got: " + i12, null);
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void zza(int i10, long j10) {
        zzaof zzaofVar = new zzaof(this.zzc, 1, i10, j10);
        this.zza.zzP(zzaofVar);
        zzaei zzaeiVar = this.zzb;
        zzaeiVar.zzm(this.zzd);
        zzaeiVar.zzl(zzaofVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void zzb(long j10) {
        this.zzf = j10;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final boolean zzc(zzadd zzaddVar, long j10) {
        int i10;
        int i11;
        int i12;
        long j11 = j10;
        while (true) {
            i10 = (j11 > 0L ? 1 : (j11 == 0L ? 0 : -1));
            if (i10 <= 0 || (i11 = this.zzg) >= (i12 = this.zze)) {
                break;
            }
            int zzf = this.zzb.zzf(zzaddVar, (int) Math.min(i12 - i11, j11), true);
            if (zzf == -1) {
                j11 = 0;
            } else {
                this.zzg += zzf;
                j11 -= zzf;
            }
        }
        zzaoc zzaocVar = this.zzc;
        int i13 = this.zzg;
        int i14 = zzaocVar.zzd;
        int i15 = i13 / i14;
        if (i15 > 0) {
            int i16 = i15 * i14;
            int i17 = this.zzg - i16;
            this.zzb.zzt(this.zzf + zzeu.zzu(this.zzh, 1000000L, zzaocVar.zzc, RoundingMode.DOWN), 1, i16, i17, null);
            this.zzh += i15;
            this.zzg = i17;
        }
        if (i10 <= 0) {
            return true;
        }
        return false;
    }
}
