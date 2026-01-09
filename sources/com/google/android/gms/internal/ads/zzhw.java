package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhw {
    private final zzfuo zza;
    private final Handler zzb;
    private zzhv zzc;
    private zze zzd;
    private int zzf;
    private zzch zzh;
    private float zzg = 1.0f;
    private int zze = 0;

    public zzhw(Context context, Looper looper, zzhv zzhvVar) {
        this.zza = zzfus.zza(new zzhu(context));
        this.zzc = zzhvVar;
        this.zzb = new Handler(looper);
    }

    public static /* synthetic */ void zzc(zzhw zzhwVar, int i10) {
        if (i10 != -3 && i10 != -2) {
            if (i10 != -1) {
                if (i10 != 1) {
                    zzdx.zzf("AudioFocusManager", "Unknown focus change type: " + i10);
                    return;
                }
                zzhwVar.zzh(2);
                zzhwVar.zzg(1);
                return;
            }
            zzhwVar.zzg(-1);
            zzhwVar.zzf();
            zzhwVar.zzh(1);
        } else if (i10 != -2) {
            zzhwVar.zzh(4);
        } else {
            zzhwVar.zzg(0);
            zzhwVar.zzh(3);
        }
    }

    private final void zzf() {
        int i10 = this.zze;
        if (i10 != 1 && i10 != 0 && this.zzh != null) {
            zzcj.zza((AudioManager) this.zza.zza(), this.zzh);
        }
    }

    private final void zzg(int i10) {
        zzhv zzhvVar = this.zzc;
        if (zzhvVar != null) {
            zzhvVar.zza(i10);
        }
    }

    private final void zzh(int i10) {
        float f10;
        if (this.zze != i10) {
            this.zze = i10;
            if (i10 == 4) {
                f10 = 0.2f;
            } else {
                f10 = 1.0f;
            }
            if (this.zzg != f10) {
                this.zzg = f10;
                zzhv zzhvVar = this.zzc;
                if (zzhvVar != null) {
                    zzhvVar.zzb(f10);
                }
            }
        }
    }

    public final float zza() {
        return this.zzg;
    }

    public final int zzb(boolean z10, int i10) {
        if (i10 != 1 && this.zzf == 1) {
            if (z10) {
                if (this.zze == 2) {
                    return 1;
                }
                if (this.zzh == null) {
                    zzce zzceVar = new zzce(1);
                    zze zzeVar = this.zzd;
                    zzeVar.getClass();
                    zzceVar.zza(zzeVar);
                    zzceVar.zzb(new zzht(this), this.zzb);
                    this.zzh = zzceVar.zzc();
                }
                if (zzcj.zzb((AudioManager) this.zza.zza(), this.zzh) == 1) {
                    zzh(2);
                    return 1;
                }
                zzh(1);
                return -1;
            }
            int i11 = this.zze;
            if (i11 == 1) {
                return -1;
            }
            if (i11 == 3) {
                return 0;
            }
            return 1;
        }
        zzf();
        zzh(0);
        return 1;
    }

    public final void zzd() {
        this.zzc = null;
        zzf();
        zzh(0);
    }

    public final void zze(zze zzeVar) {
        int i10;
        if (!Objects.equals(this.zzd, zzeVar)) {
            this.zzd = zzeVar;
            if (zzeVar == null) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            this.zzf = i10;
        }
    }
}
