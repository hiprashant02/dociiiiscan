package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgwr extends zzgwt {
    public static final /* synthetic */ int zza = 0;
    private final ByteBuffer zzf;
    private final long zzg;
    private long zzh;
    private long zzi;
    private final long zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzgwr(ByteBuffer byteBuffer, boolean z10, zzgws zzgwsVar) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzf = byteBuffer.duplicate();
        long zze = zzhas.zze(byteBuffer);
        this.zzg = zze;
        this.zzh = byteBuffer.limit() + zze;
        long position = zze + byteBuffer.position();
        this.zzi = position;
        this.zzj = position;
    }

    private final int zzC() {
        return (int) (this.zzh - this.zzi);
    }

    private final void zzI() {
        long j10 = this.zzh + this.zzk;
        this.zzh = j10;
        int i10 = (int) (j10 - this.zzj);
        int i11 = this.zzm;
        if (i10 > i11) {
            int i12 = i10 - i11;
            this.zzk = i12;
            this.zzh = j10 - i12;
            return;
        }
        this.zzk = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final boolean zzA() {
        if (this.zzi == this.zzh) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final boolean zzB() {
        if (zzq() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final double zza() {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final float zzb() {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzc() {
        return (int) (this.zzi - this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzd(int i10) {
        if (i10 >= 0) {
            int zzc = i10 + zzc();
            int i11 = this.zzm;
            if (zzc <= i11) {
                this.zzm = zzc;
                zzI();
                return i11;
            }
            throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzgyk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zze() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzf() {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzg() {
        return zzi();
    }

    public final int zzh() {
        long j10 = this.zzi;
        if (this.zzh - j10 >= 4) {
            this.zzi = 4 + j10;
            int zza2 = zzhas.zza(j10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int zza3 = zzhas.zza(1 + j10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int zza4 = zzhas.zza(2 + j10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            return ((zzhas.zza(j10 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (zza3 << 8) | zza2 | (zza4 << 16);
        }
        throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
        if (com.google.android.gms.internal.ads.zzhas.zza(r4) >= 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzi() {
        /*
            r10 = this;
            long r0 = r10.zzi
            long r2 = r10.zzh
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L87
        La:
            r2 = 1
            long r4 = r0 + r2
            byte r0 = com.google.android.gms.internal.ads.zzhas.zza(r0)
            if (r0 < 0) goto L17
            r10.zzi = r4
            return r0
        L17:
            long r6 = r10.zzh
            long r6 = r6 - r4
            r8 = 9
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 < 0) goto L87
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r4)
            int r1 = r1 << 7
            r0 = r0 ^ r1
            if (r0 >= 0) goto L2e
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L84
        L2e:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r6)
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L3d
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L3b:
            r6 = r4
            goto L84
        L3d:
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r4)
            int r1 = r1 << 21
            r0 = r0 ^ r1
            if (r0 >= 0) goto L4d
            r1 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r1
            goto L84
        L4d:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r6)
            int r6 = r1 << 28
            r0 = r0 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r6
            if (r1 >= 0) goto L3b
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r4)
            if (r1 >= 0) goto L84
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r6)
            if (r1 >= 0) goto L3b
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r4)
            if (r1 >= 0) goto L84
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r6)
            if (r1 >= 0) goto L3b
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzhas.zza(r4)
            if (r1 < 0) goto L87
        L84:
            r10.zzi = r6
            return r0
        L87:
            long r0 = r10.zzr()
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgwr.zzi():int");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzj() {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzk() {
        return zzgwt.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzl() {
        if (zzA()) {
            this.zzl = 0;
            return 0;
        }
        int zzi = zzi();
        this.zzl = zzi;
        if ((zzi >>> 3) != 0) {
            return zzi;
        }
        throw new zzgyk("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final int zzm() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final long zzn() {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final long zzo() {
        return zzq();
    }

    public final long zzp() {
        long j10 = this.zzi;
        if (this.zzh - j10 >= 8) {
            this.zzi = 8 + j10;
            return ((zzhas.zza(j10 + 7) & 255) << 56) | (zzhas.zza(j10) & 255) | ((zzhas.zza(1 + j10) & 255) << 8) | ((zzhas.zza(2 + j10) & 255) << 16) | ((zzhas.zza(3 + j10) & 255) << 24) | ((zzhas.zza(4 + j10) & 255) << 32) | ((zzhas.zza(5 + j10) & 255) << 40) | ((zzhas.zza(6 + j10) & 255) << 48);
        }
        throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final long zzq() {
        long zza2;
        long j10;
        long j11;
        int i10;
        long j12 = this.zzi;
        if (this.zzh != j12) {
            long j13 = j12 + 1;
            byte zza3 = zzhas.zza(j12);
            if (zza3 >= 0) {
                this.zzi = j13;
                return zza3;
            } else if (this.zzh - j13 >= 9) {
                long j14 = j13 + 1;
                int zza4 = zza3 ^ (zzhas.zza(j13) << 7);
                if (zza4 < 0) {
                    i10 = zza4 ^ (-128);
                } else {
                    long j15 = j14 + 1;
                    int zza5 = zza4 ^ (zzhas.zza(j14) << 14);
                    if (zza5 >= 0) {
                        zza2 = zza5 ^ 16256;
                    } else {
                        j14 = j15 + 1;
                        int zza6 = zza5 ^ (zzhas.zza(j15) << 21);
                        if (zza6 < 0) {
                            i10 = zza6 ^ (-2080896);
                        } else {
                            j15 = j14 + 1;
                            long zza7 = zza6 ^ (zzhas.zza(j14) << 28);
                            if (zza7 >= 0) {
                                j11 = 266354560;
                            } else {
                                long j16 = j15 + 1;
                                long zza8 = zza7 ^ (zzhas.zza(j15) << 35);
                                if (zza8 < 0) {
                                    j10 = -34093383808L;
                                } else {
                                    j15 = j16 + 1;
                                    zza7 = zza8 ^ (zzhas.zza(j16) << 42);
                                    if (zza7 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        j16 = j15 + 1;
                                        zza8 = zza7 ^ (zzhas.zza(j15) << 49);
                                        if (zza8 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            j15 = j16 + 1;
                                            zza2 = (zza8 ^ (zzhas.zza(j16) << 56)) ^ 71499008037633920L;
                                            if (zza2 < 0) {
                                                long j17 = 1 + j15;
                                                if (zzhas.zza(j15) >= 0) {
                                                    j14 = j17;
                                                    this.zzi = j14;
                                                    return zza2;
                                                }
                                            }
                                        }
                                    }
                                }
                                zza2 = zza8 ^ j10;
                                j14 = j16;
                                this.zzi = j14;
                                return zza2;
                            }
                            zza2 = zza7 ^ j11;
                        }
                    }
                    j14 = j15;
                    this.zzi = j14;
                    return zza2;
                }
                zza2 = i10;
                this.zzi = j14;
                return zza2;
            }
        }
        return zzr();
    }

    final long zzr() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            long j11 = this.zzi;
            if (j11 != this.zzh) {
                this.zzi = 1 + j11;
                byte zza2 = zzhas.zza(j11);
                j10 |= (zza2 & Byte.MAX_VALUE) << i10;
                if ((zza2 & 128) == 0) {
                    return j10;
                }
            } else {
                throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        throw new zzgyk("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final long zzs() {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final long zzt() {
        return zzgwt.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final long zzu() {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final zzgwn zzv() {
        int zzi = zzi();
        if (zzi > 0 && zzi <= zzC()) {
            byte[] bArr = new byte[zzi];
            long j10 = zzi;
            zzhas.zzo(this.zzi, bArr, 0L, j10);
            this.zzi += j10;
            zzgwn zzgwnVar = zzgwn.zzb;
            return new zzgwk(bArr);
        } else if (zzi == 0) {
            return zzgwn.zzb;
        } else {
            if (zzi < 0) {
                throw new zzgyk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final String zzw() {
        int zzi = zzi();
        if (zzi > 0 && zzi <= zzC()) {
            byte[] bArr = new byte[zzi];
            long j10 = zzi;
            zzhas.zzo(this.zzi, bArr, 0L, j10);
            String str = new String(bArr, zzgyi.zza);
            this.zzi += j10;
            return str;
        } else if (zzi == 0) {
            return "";
        } else {
            if (zzi < 0) {
                throw new zzgyk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final String zzx() {
        int zzi = zzi();
        if (zzi > 0 && zzi <= zzC()) {
            String zzg = zzhax.zzg(this.zzf, (int) (this.zzi - this.zzg), zzi);
            this.zzi += zzi;
            return zzg;
        } else if (zzi == 0) {
            return "";
        } else {
            if (zzi <= 0) {
                throw new zzgyk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final void zzy(int i10) {
        if (this.zzl == i10) {
            return;
        }
        throw new zzgyk("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public final void zzz(int i10) {
        this.zzm = i10;
        zzI();
    }
}
