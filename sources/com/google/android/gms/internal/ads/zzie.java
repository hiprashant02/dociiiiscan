package com.google.android.gms.internal.ads;

import com.facebook.spectrum.image.ImageSize;
import com.ironsource.b9;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzie implements zzkr {
    private final zzze zza;
    private final long zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long zzf;
    private final HashMap zzg;
    private long zzh;

    public zzie() {
        zzze zzzeVar = new zzze(true, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
        zzl(1000, 0, "bufferForPlaybackMs", "0");
        zzl(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zzl(b9.b.f23524d, 1000, "minBufferMs", "bufferForPlaybackMs");
        zzl(b9.b.f23524d, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzl(b9.b.f23524d, b9.b.f23524d, "maxBufferMs", "minBufferMs");
        zzl(0, 0, "backBufferDurationMs", "0");
        this.zza = zzzeVar;
        this.zzb = zzeu.zzs(50000L);
        this.zzc = zzeu.zzs(50000L);
        this.zzd = zzeu.zzs(1000L);
        this.zze = zzeu.zzs(2000L);
        this.zzf = zzeu.zzs(0L);
        this.zzg = new HashMap();
        this.zzh = -1L;
    }

    private static void zzl(int i10, int i11, String str, String str2) {
        boolean z10;
        String str3 = str + " cannot be less than " + str2;
        if (i10 >= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdc.zze(z10, str3);
    }

    private final void zzm(zzoz zzozVar) {
        if (this.zzg.remove(zzozVar) != null) {
            zzn();
        }
    }

    private final void zzn() {
        if (this.zzg.isEmpty()) {
            this.zza.zze();
        } else {
            this.zza.zzf(zza());
        }
    }

    final int zza() {
        int i10 = 0;
        for (zzic zzicVar : this.zzg.values()) {
            i10 += zzicVar.zzb;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final long zzb(zzoz zzozVar) {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final void zzc(zzoz zzozVar) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.zzh;
        boolean z10 = true;
        if (j10 != -1 && j10 != id2) {
            z10 = false;
        }
        zzdc.zzg(z10, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.zzh = id2;
        HashMap hashMap = this.zzg;
        if (!hashMap.containsKey(zzozVar)) {
            hashMap.put(zzozVar, new zzic(null));
        }
        zzic zzicVar = (zzic) hashMap.get(zzozVar);
        zzicVar.getClass();
        zzicVar.zzb = 13107200;
        zzicVar.zza = false;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final void zzd(zzoz zzozVar) {
        zzm(zzozVar);
        if (this.zzg.isEmpty()) {
            this.zzh = -1L;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final void zze(zzoz zzozVar) {
        zzm(zzozVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final void zzf(zzkq zzkqVar, zzxd zzxdVar, zzyp[] zzypVarArr) {
        zzic zzicVar = (zzic) this.zzg.get(zzkqVar.zza);
        zzicVar.getClass();
        int length = zzypVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 13107200;
            if (i10 < length) {
                zzyp zzypVar = zzypVarArr[i10];
                if (zzypVar != null) {
                    switch (zzypVar.zzg().zzc) {
                        case -1:
                        case 1:
                            break;
                        case 0:
                            i12 = 144310272;
                            break;
                        case 2:
                            i12 = 131072000;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        default:
                            i12 = 131072;
                            break;
                    }
                    i11 += i12;
                }
                i10++;
            } else {
                zzicVar.zzb = Math.max(13107200, i11);
                zzn();
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final boolean zzg(zzoz zzozVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final boolean zzh(zzkq zzkqVar) {
        zzic zzicVar = (zzic) this.zzg.get(zzkqVar.zza);
        zzicVar.getClass();
        int zza = this.zza.zza();
        int zza2 = zza();
        long j10 = this.zzb;
        float f10 = zzkqVar.zzc;
        if (f10 > 1.0f) {
            j10 = Math.min(zzeu.zzq(j10, f10), this.zzc);
        }
        long j11 = zzkqVar.zzb;
        int i10 = (j11 > Math.max(j10, 500000L) ? 1 : (j11 == Math.max(j10, 500000L) ? 0 : -1));
        boolean z10 = false;
        if (i10 < 0) {
            if (zza < zza2) {
                z10 = true;
            }
            zzicVar.zza = z10;
            if (!z10 && j11 < 500000) {
                zzdx.zzf("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.zzc || zza >= zza2) {
            zzicVar.zza = false;
        }
        return zzicVar.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final boolean zzi(zzbl zzblVar, zzuy zzuyVar, long j10) {
        for (zzic zzicVar : this.zzg.values()) {
            if (zzicVar.zza) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final boolean zzj(zzkq zzkqVar) {
        long j10;
        boolean z10 = zzkqVar.zzd;
        long zzr = zzeu.zzr(zzkqVar.zzb, zzkqVar.zzc);
        if (z10) {
            j10 = this.zze;
        } else {
            j10 = this.zzd;
        }
        long j11 = zzkqVar.zze;
        if (j11 != -9223372036854775807L) {
            j10 = Math.min(j11 / 2, j10);
        }
        if (j10 > 0 && zzr < j10 && this.zza.zza() < zza()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzkr
    public final zzze zzk() {
        return this.zza;
    }
}
