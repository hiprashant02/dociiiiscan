package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzana implements zzanv {
    private final zzamg zza;
    private final zzej zzb = new zzej(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzer zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzana(zzamg zzamgVar) {
        this.zza = zzamgVar;
    }

    private final void zze(int i10) {
        this.zzc = i10;
        this.zzd = 0;
    }

    private final boolean zzf(zzek zzekVar, byte[] bArr, int i10) {
        int min = Math.min(zzekVar.zza(), i10 - this.zzd);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            zzekVar.zzM(min);
        } else {
            zzekVar.zzH(bArr, this.zzd, min);
        }
        int i11 = this.zzd + min;
        this.zzd = i11;
        if (i11 == i10) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(zzek zzekVar, int i10) {
        int i11;
        int i12;
        boolean z10;
        int i13;
        zzek zzekVar2;
        int i14;
        int i15;
        int i16;
        int i17;
        long j10;
        int i18;
        boolean z11;
        zzek zzekVar3 = zzekVar;
        zzdc.zzb(this.zze);
        int i19 = -1;
        int i20 = 2;
        boolean z12 = 0;
        int i21 = 1;
        if ((i10 & 1) != 0) {
            int i22 = this.zzc;
            if (i22 != 0 && i22 != 1) {
                if (i22 != 2) {
                    int i23 = this.zzj;
                    if (i23 != -1) {
                        zzdx.zzf("PesReader", "Unexpected start indicator: expected " + i23 + " more bytes");
                    }
                    if (zzekVar.zzd() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.zza.zzc(z11);
                } else {
                    zzdx.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zze(1);
        }
        int i24 = i10;
        while (zzekVar.zza() > 0) {
            int i25 = this.zzc;
            if (i25 != 0) {
                if (i25 != i21) {
                    if (i25 != i20) {
                        int zza = zzekVar.zza();
                        int i26 = this.zzj;
                        if (i26 == i19) {
                            i16 = z12;
                        } else {
                            i16 = zza - i26;
                        }
                        if (i16 > 0) {
                            zza -= i16;
                            zzekVar3.zzK(zzekVar.zzc() + zza);
                        }
                        zzamg zzamgVar = this.zza;
                        zzamgVar.zza(zzekVar3);
                        int i27 = this.zzj;
                        if (i27 != i19) {
                            int i28 = i27 - zza;
                            this.zzj = i28;
                            if (i28 == 0) {
                                zzamgVar.zzc(z12);
                                zze(i21);
                            }
                        }
                        i11 = i24;
                        i12 = i20;
                        z10 = z12;
                        i13 = i21;
                        zzekVar2 = zzekVar3;
                        i14 = i19;
                    } else {
                        int min = Math.min(10, this.zzi);
                        zzej zzejVar = this.zzb;
                        if (zzf(zzekVar3, zzejVar.zza, min) && zzf(zzekVar3, null, this.zzi)) {
                            zzejVar.zzl(z12);
                            if (this.zzf) {
                                zzejVar.zzn(4);
                                long zzd = zzejVar.zzd(3);
                                zzejVar.zzn(i21);
                                int zzd2 = zzejVar.zzd(15) << 15;
                                zzejVar.zzn(i21);
                                long zzd3 = zzejVar.zzd(15);
                                zzejVar.zzn(i21);
                                if (!this.zzh && this.zzg) {
                                    zzejVar.zzn(4);
                                    zzejVar.zzn(i21);
                                    zzejVar.zzn(i21);
                                    i17 = i24;
                                    long zzd4 = zzejVar.zzd(15);
                                    zzejVar.zzn(i21);
                                    this.zze.zzb(zzd4 | (zzejVar.zzd(15) << 15) | (zzejVar.zzd(3) << 30));
                                    this.zzh = true;
                                } else {
                                    i17 = i24;
                                }
                                j10 = this.zze.zzb((zzd << 30) | zzd2 | zzd3);
                            } else {
                                i17 = i24;
                                j10 = -9223372036854775807L;
                            }
                            if (true != this.zzk) {
                                i18 = 0;
                            } else {
                                i18 = 4;
                            }
                            int i29 = i17 | i18;
                            this.zza.zzd(j10, i29);
                            zze(3);
                            zzekVar3 = zzekVar;
                            i24 = i29;
                            i19 = -1;
                            i20 = 2;
                            z12 = 0;
                            i21 = 1;
                        } else {
                            i11 = i24;
                            i14 = i19;
                            i12 = i20;
                            z10 = z12;
                            i13 = i21;
                            zzekVar2 = zzekVar;
                        }
                    }
                } else {
                    i11 = i24;
                    zzej zzejVar2 = this.zzb;
                    zzekVar2 = zzekVar;
                    if (zzf(zzekVar2, zzejVar2.zza, 9)) {
                        z10 = false;
                        zzejVar2.zzl(0);
                        int zzd5 = zzejVar2.zzd(24);
                        i13 = 1;
                        if (zzd5 != 1) {
                            zzdx.zzf("PesReader", "Unexpected start code prefix: " + zzd5);
                            i14 = -1;
                            this.zzj = -1;
                            i15 = 0;
                            i12 = 2;
                        } else {
                            zzejVar2.zzn(8);
                            int zzd6 = zzejVar2.zzd(16);
                            zzejVar2.zzn(5);
                            this.zzk = zzejVar2.zzp();
                            i12 = 2;
                            zzejVar2.zzn(2);
                            this.zzf = zzejVar2.zzp();
                            this.zzg = zzejVar2.zzp();
                            zzejVar2.zzn(6);
                            int zzd7 = zzejVar2.zzd(8);
                            this.zzi = zzd7;
                            if (zzd6 == 0) {
                                this.zzj = -1;
                                i14 = -1;
                            } else {
                                int i30 = (zzd6 - 3) - zzd7;
                                this.zzj = i30;
                                if (i30 < 0) {
                                    zzdx.zzf("PesReader", "Found negative packet payload size: " + i30);
                                    i14 = -1;
                                    this.zzj = -1;
                                } else {
                                    i14 = -1;
                                }
                            }
                            i15 = 2;
                        }
                        zze(i15);
                    } else {
                        i14 = -1;
                        z10 = false;
                        i13 = 1;
                        i12 = 2;
                    }
                }
            } else {
                i11 = i24;
                i12 = i20;
                z10 = z12;
                i13 = i21;
                zzekVar2 = zzekVar3;
                i14 = i19;
                zzekVar2.zzM(zzekVar.zza());
            }
            i19 = i14;
            zzekVar3 = zzekVar2;
            i21 = i13;
            i20 = i12;
            z12 = z10;
            i24 = i11;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zzb(zzer zzerVar, zzadf zzadfVar, zzanu zzanuVar) {
        this.zze = zzerVar;
        this.zza.zzb(zzadfVar, zzanuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }

    public final boolean zzd(boolean z10) {
        if (this.zzc == 3 && this.zzj == -1) {
            return true;
        }
        return false;
    }
}
