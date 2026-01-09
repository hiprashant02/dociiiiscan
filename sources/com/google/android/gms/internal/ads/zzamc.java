package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzamc implements zzamg {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzaei zzi;
    private zzaei zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzaei zzw;
    private long zzx;
    private final zzej zzc = new zzej(new byte[7], 7);
    private final zzek zzd = new zzek(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = -9223372036854775807L;
    private long zzv = -9223372036854775807L;

    public zzamc(boolean z10, String str, int i10, String str2) {
        this.zzb = z10;
        this.zze = str;
        this.zzf = i10;
        this.zzg = str2;
        zzh();
    }

    public static boolean zzf(int i10) {
        if ((i10 & 65526) == 65520) {
            return true;
        }
        return false;
    }

    private final void zzg() {
        this.zzo = false;
        zzh();
    }

    private final void zzh() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzi() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private final void zzj(zzaei zzaeiVar, long j10, int i10, int i11) {
        this.zzk = 4;
        this.zzl = i10;
        this.zzw = zzaeiVar;
        this.zzx = j10;
        this.zzu = i11;
    }

    private final boolean zzk(zzek zzekVar, byte[] bArr, int i10) {
        int min = Math.min(zzekVar.zza(), i10 - this.zzl);
        zzekVar.zzH(bArr, this.zzl, min);
        int i11 = this.zzl + min;
        this.zzl = i11;
        if (i11 == i10) {
            return true;
        }
        return false;
    }

    private static final boolean zzl(byte b10, byte b11) {
        return zzf((b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 65280);
    }

    private static final boolean zzm(zzek zzekVar, byte[] bArr, int i10) {
        if (zzekVar.zza() < i10) {
            return false;
        }
        zzekVar.zzH(bArr, 0, i10);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzamg
    public final void zza(zzek zzekVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        char c10;
        boolean z10;
        int i14;
        boolean z11;
        this.zzi.getClass();
        int i15 = zzeu.zza;
        while (zzekVar.zza() > 0) {
            int i16 = this.zzk;
            boolean z12 = false;
            int i17 = 2;
            if (i16 != 0) {
                if (i16 != 1) {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            int min = Math.min(zzekVar.zza(), this.zzu - this.zzl);
                            this.zzw.zzr(zzekVar, min);
                            int i18 = this.zzl + min;
                            this.zzl = i18;
                            if (i18 == this.zzu) {
                                if (this.zzv != -9223372036854775807L) {
                                    z12 = true;
                                }
                                zzdc.zzf(z12);
                                this.zzw.zzt(this.zzv, 1, this.zzu, 0, null);
                                this.zzv += this.zzx;
                                zzh();
                            }
                        } else {
                            if (true != this.zzn) {
                                i10 = 5;
                            } else {
                                i10 = 7;
                            }
                            zzej zzejVar = this.zzc;
                            if (zzk(zzekVar, zzejVar.zza, i10)) {
                                zzejVar.zzl(0);
                                if (!this.zzs) {
                                    int zzd = zzejVar.zzd(2) + 1;
                                    if (zzd != 2) {
                                        zzdx.zzf("AdtsReader", "Detected audio object type: " + zzd + ", but assuming AAC LC.");
                                    }
                                    zzejVar.zzn(5);
                                    int zzd2 = zzejVar.zzd(3);
                                    int i19 = this.zzq;
                                    byte[] bArr = {(byte) (((i19 >> 1) & 7) | 16), (byte) (((zzd2 << 3) & 120) | ((i19 << 7) & 128))};
                                    zzabw zza2 = zzaby.zza(bArr);
                                    zzx zzxVar = new zzx();
                                    zzxVar.zzO(this.zzh);
                                    zzxVar.zzE(this.zzg);
                                    zzxVar.zzad("audio/mp4a-latm");
                                    zzxVar.zzC(zza2.zzc);
                                    zzxVar.zzB(zza2.zzb);
                                    zzxVar.zzae(zza2.zza);
                                    zzxVar.zzP(Collections.singletonList(bArr));
                                    zzxVar.zzS(this.zze);
                                    zzxVar.zzab(this.zzf);
                                    zzz zzaj = zzxVar.zzaj();
                                    this.zzt = 1024000000 / zzaj.zzF;
                                    this.zzi.zzm(zzaj);
                                    this.zzs = true;
                                } else {
                                    zzejVar.zzn(10);
                                }
                                zzejVar.zzn(4);
                                int zzd3 = zzejVar.zzd(13) - 7;
                                if (this.zzn) {
                                    zzd3 -= 2;
                                }
                                zzj(this.zzi, this.zzt, 0, zzd3);
                            }
                        }
                    } else {
                        zzek zzekVar2 = this.zzd;
                        if (zzk(zzekVar, zzekVar2.zzN(), 10)) {
                            this.zzj.zzr(zzekVar2, 10);
                            zzekVar2.zzL(6);
                            zzj(this.zzj, 0L, 10, 10 + zzekVar2.zzl());
                        }
                    }
                } else if (zzekVar.zza() != 0) {
                    zzej zzejVar2 = this.zzc;
                    zzejVar2.zza[0] = zzekVar.zzN()[zzekVar.zzc()];
                    zzejVar2.zzl(2);
                    int zzd4 = zzejVar2.zzd(4);
                    int i20 = this.zzq;
                    if (i20 != -1 && zzd4 != i20) {
                        zzg();
                    } else {
                        if (!this.zzo) {
                            this.zzo = true;
                            this.zzp = this.zzr;
                            this.zzq = zzd4;
                        }
                        zzi();
                    }
                }
            } else {
                byte[] zzN = zzekVar.zzN();
                int zzc = zzekVar.zzc();
                int zzd5 = zzekVar.zzd();
                while (true) {
                    if (zzc < zzd5) {
                        i11 = zzc + 1;
                        i12 = zzN[zzc] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (this.zzm == 512 && zzl((byte) -1, (byte) i12)) {
                            if (!this.zzo) {
                                int i21 = i11 - 2;
                                zzekVar.zzL(i21 + 1);
                                zzej zzejVar3 = this.zzc;
                                if (zzm(zzekVar, zzejVar3.zza, 1)) {
                                    zzejVar3.zzl(4);
                                    int zzd6 = zzejVar3.zzd(1);
                                    int i22 = this.zzp;
                                    if (i22 == -1 || zzd6 == i22) {
                                        if (this.zzq != -1) {
                                            if (!zzm(zzekVar, zzejVar3.zza, 1)) {
                                                break;
                                            }
                                            zzejVar3.zzl(i17);
                                            if (zzejVar3.zzd(4) == this.zzq) {
                                                zzekVar.zzL(i21 + 2);
                                            }
                                        }
                                        if (!zzm(zzekVar, zzejVar3.zza, 4)) {
                                            break;
                                        }
                                        zzejVar3.zzl(14);
                                        int zzd7 = zzejVar3.zzd(13);
                                        if (zzd7 >= 7) {
                                            byte[] zzN2 = zzekVar.zzN();
                                            int zzd8 = zzekVar.zzd();
                                            int i23 = i21 + zzd7;
                                            if (i23 < zzd8) {
                                                byte b10 = zzN2[i23];
                                                if (b10 == -1) {
                                                    int i24 = i23 + 1;
                                                    if (i24 == zzd8) {
                                                        break;
                                                    }
                                                    byte b11 = zzN2[i24];
                                                    if (zzl((byte) -1, b11) && ((b11 & 8) >> 3) == zzd6) {
                                                        break;
                                                    }
                                                } else if (b10 == 73) {
                                                    int i25 = i23 + 1;
                                                    if (i25 == zzd8) {
                                                        break;
                                                    } else if (zzN2[i25] == 68) {
                                                        int i26 = i23 + 2;
                                                        if (i26 == zzd8) {
                                                            break;
                                                        } else if (zzN2[i26] == 51) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                        }
                        int i27 = this.zzm;
                        int i28 = i27 | i12;
                        if (i28 != 329) {
                            if (i28 != 511) {
                                if (i28 != 836) {
                                    if (i28 != 1075) {
                                        if (i27 != 256) {
                                            this.zzm = 256;
                                            zzc = i11 - 1;
                                            i17 = 2;
                                        } else {
                                            i13 = 2;
                                            c10 = 3;
                                            z10 = false;
                                            zzc = i11;
                                            i17 = i13;
                                        }
                                    } else {
                                        this.zzk = 2;
                                        this.zzl = 3;
                                        this.zzu = 0;
                                        this.zzd.zzL(0);
                                        zzekVar.zzL(i11);
                                        break;
                                    }
                                } else {
                                    i13 = 2;
                                    c10 = 3;
                                    z10 = false;
                                    i14 = 1024;
                                }
                            } else {
                                i13 = 2;
                                c10 = 3;
                                z10 = false;
                                i14 = 512;
                            }
                        } else {
                            i13 = 2;
                            c10 = 3;
                            z10 = false;
                            i14 = 768;
                        }
                        this.zzm = i14;
                        zzc = i11;
                        i17 = i13;
                    } else {
                        zzekVar.zzL(zzc);
                        break;
                    }
                }
                this.zzr = (i12 & 8) >> 3;
                if (1 != ((i12 & 1) ^ 1)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                this.zzn = z11;
                if (!this.zzo) {
                    this.zzk = 1;
                    this.zzl = 0;
                } else {
                    zzi();
                }
                zzekVar.zzL(i11);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamg
    public final void zzb(zzadf zzadfVar, zzanu zzanuVar) {
        zzanuVar.zzc();
        this.zzh = zzanuVar.zzb();
        zzaei zzw = zzadfVar.zzw(zzanuVar.zza(), 1);
        this.zzi = zzw;
        this.zzw = zzw;
        if (this.zzb) {
            zzanuVar.zzc();
            zzaei zzw2 = zzadfVar.zzw(zzanuVar.zza(), 5);
            this.zzj = zzw2;
            zzx zzxVar = new zzx();
            zzxVar.zzO(zzanuVar.zzb());
            zzxVar.zzE(this.zzg);
            zzxVar.zzad("application/id3");
            zzw2.zzm(zzxVar.zzaj());
            return;
        }
        this.zzj = new zzacx();
    }

    @Override // com.google.android.gms.internal.ads.zzamg
    public final void zzd(long j10, int i10) {
        this.zzv = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzamg
    public final void zze() {
        this.zzv = -9223372036854775807L;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzamg
    public final void zzc(boolean z10) {
    }
}
