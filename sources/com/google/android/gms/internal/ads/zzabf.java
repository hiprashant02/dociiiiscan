package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzabf {
    private final zzaag zza = new zzaag();
    private final zzabd zzb;
    private final zzabe zzc;
    private boolean zzd;
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzabf(Context context) {
        DisplayManager displayManager;
        zzabd zzabdVar;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService(b9.h.f23614d)) == null) {
            zzabdVar = null;
        } else {
            zzabdVar = new zzabd(this, displayManager);
        }
        this.zzb = zzabdVar;
        this.zzc = zzabdVar != null ? zzabe.zza() : null;
        this.zzk = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzb(zzabf zzabfVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            zzabfVar.zzk = refreshRate;
            zzabfVar.zzl = (refreshRate * 80) / 100;
            return;
        }
        zzdx.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        zzabfVar.zzk = -9223372036854775807L;
        zzabfVar.zzl = -9223372036854775807L;
    }

    private final void zzk() {
        Surface surface;
        if (zzeu.zza >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE && this.zzh != 0.0f) {
            this.zzh = 0.0f;
            zzabc.zza(surface, 0.0f);
        }
    }

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        if (java.lang.Math.abs(r2 - r8.zzg) >= r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
        if (r0.zzb() >= 30) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r6 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzm() {
        /*
            r8 = this;
            int r0 = com.google.android.gms.internal.ads.zzeu.zza
            r1 = 30
            if (r0 < r1) goto L62
            android.view.Surface r0 = r8.zze
            if (r0 != 0) goto Lb
            goto L62
        Lb:
            com.google.android.gms.internal.ads.zzaag r0 = r8.zza
            boolean r2 = r0.zzg()
            if (r2 == 0) goto L18
            float r2 = r0.zza()
            goto L1a
        L18:
            float r2 = r8.zzf
        L1a:
            float r3 = r8.zzg
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 == 0) goto L62
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L51
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L51
            boolean r1 = r0.zzg()
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L44
            long r0 = r0.zzd()
            r4 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L44
            r3 = 1017370378(0x3ca3d70a, float:0.02)
        L44:
            float r0 = r8.zzg
            float r0 = r2 - r0
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L5a
            goto L5b
        L51:
            if (r5 != 0) goto L5d
            int r0 = r0.zzb()
            if (r0 < r1) goto L5a
            goto L5b
        L5a:
            r6 = r7
        L5b:
            if (r6 == 0) goto L62
        L5d:
            r8.zzg = r2
            r8.zzn(r7)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabf.zzm():void");
    }

    private final void zzn(boolean z10) {
        Surface surface;
        if (zzeu.zza >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE) {
            float f10 = 0.0f;
            if (this.zzd) {
                float f11 = this.zzg;
                if (f11 != -1.0f) {
                    f10 = this.zzi * f11;
                }
            }
            if (z10 || this.zzh != f10) {
                this.zzh = f10;
                zzabc.zza(surface, f10);
            }
        }
    }

    public final long zza(long j10) {
        long j11;
        if (this.zzp != -1) {
            zzaag zzaagVar = this.zza;
            if (zzaagVar.zzg()) {
                long zzc = zzaagVar.zzc();
                long j12 = this.zzq + (((float) (zzc * (this.zzm - this.zzp))) / this.zzi);
                if (Math.abs(j10 - j12) > 20000000) {
                    zzl();
                } else {
                    j10 = j12;
                }
            }
        }
        this.zzn = this.zzm;
        this.zzo = j10;
        zzabe zzabeVar = this.zzc;
        if (zzabeVar != null && this.zzk != -9223372036854775807L) {
            long j13 = zzabeVar.zza;
            if (j13 != -9223372036854775807L) {
                long j14 = this.zzk;
                long j15 = j13 + (((j10 - j13) / j14) * j14);
                if (j10 <= j15) {
                    j11 = j15 - j14;
                } else {
                    j15 = j14 + j15;
                    j11 = j15;
                }
                long j16 = this.zzl;
                if (j15 - j10 >= j10 - j11) {
                    j15 = j11;
                }
                return j15 - j16;
            }
        }
        return j10;
    }

    public final void zzc(float f10) {
        this.zzf = f10;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j10) {
        long j11 = this.zzn;
        if (j11 != -1) {
            this.zzp = j11;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j10 * 1000);
        zzm();
    }

    public final void zze(float f10) {
        this.zzi = f10;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        zzabd zzabdVar = this.zzb;
        if (zzabdVar != null) {
            zzabe zzabeVar = this.zzc;
            zzabeVar.getClass();
            zzabeVar.zzb();
            zzabdVar.zza();
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzabd zzabdVar = this.zzb;
        if (zzabdVar != null) {
            zzabdVar.zzb();
            zzabe zzabeVar = this.zzc;
            zzabeVar.getClass();
            zzabeVar.zzc();
        }
        zzk();
    }

    public final void zzi(Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzk();
        this.zze = surface;
        zzn(true);
    }

    public final void zzj(int i10) {
        if (this.zzj == i10) {
            return;
        }
        this.zzj = i10;
        zzn(true);
    }
}
