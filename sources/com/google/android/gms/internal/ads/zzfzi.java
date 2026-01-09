package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.math.RoundingMode;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzfzi extends zzfzj {
    private volatile zzfzj zza;
    final zzfze zzb;
    final Character zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfzi(zzfze zzfzeVar, Character ch2) {
        this.zzb = zzfzeVar;
        boolean z10 = true;
        if (ch2 != null) {
            ch2.charValue();
            if (zzfzeVar.zze(cc.T)) {
                z10 = false;
            }
        }
        zzftw.zzi(z10, "Padding character %s was already in alphabet", ch2);
        this.zzc = ch2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzfzi) {
            zzfzi zzfziVar = (zzfzi) obj;
            if (this.zzb.equals(zzfziVar.zzb) && Objects.equals(this.zzc, zzfziVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch2 = this.zzc;
        return Objects.hashCode(ch2) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        zzfze zzfzeVar = this.zzb;
        sb2.append(zzfzeVar);
        if (8 % zzfzeVar.zzb != 0) {
            Character ch2 = this.zzc;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    int zza(byte[] bArr, CharSequence charSequence) {
        int i10;
        CharSequence zzg = zzg(charSequence);
        int length = zzg.length();
        zzfze zzfzeVar = this.zzb;
        if (zzfzeVar.zzd(length)) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < zzg.length()) {
                long j10 = 0;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    i10 = zzfzeVar.zzc;
                    if (i13 >= i10) {
                        break;
                    }
                    j10 <<= zzfzeVar.zzb;
                    if (i11 + i13 < zzg.length()) {
                        j10 |= zzfzeVar.zzb(zzg.charAt(i14 + i11));
                        i14++;
                    }
                    i13++;
                }
                int i15 = zzfzeVar.zzd;
                int i16 = i14 * zzfzeVar.zzb;
                int i17 = (i15 - 1) * 8;
                while (i17 >= (i15 * 8) - i16) {
                    bArr[i12] = (byte) ((j10 >>> i17) & 255);
                    i17 -= 8;
                    i12++;
                }
                i11 += i10;
            }
            return i12;
        }
        throw new zzfzh("Invalid input length " + zzg.length());
    }

    zzfzj zzb(zzfze zzfzeVar, Character ch2) {
        return new zzfzi(zzfzeVar, ch2);
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    void zzc(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        zzftw.zzk(0, i11, bArr.length);
        while (i12 < i11) {
            int i13 = this.zzb.zzd;
            zzh(appendable, bArr, i12, Math.min(i13, i11 - i12));
            i12 += i13;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final int zzd(int i10) {
        return (int) (((this.zzb.zzb * i10) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final int zze(int i10) {
        zzfze zzfzeVar = this.zzb;
        return zzfzeVar.zzc * zzfzs.zzb(i10, zzfzeVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    public final zzfzj zzf() {
        zzfzj zzfzjVar = this.zza;
        if (zzfzjVar == null) {
            zzfze zzfzeVar = this.zzb;
            zzfze zzc = zzfzeVar.zzc();
            if (zzc == zzfzeVar) {
                zzfzjVar = this;
            } else {
                zzfzjVar = zzb(zzc, this.zzc);
            }
            this.zza = zzfzjVar;
        }
        return zzfzjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        Character ch2 = this.zzc;
        if (ch2 == null) {
            return charSequence;
        }
        ch2.charValue();
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzh(Appendable appendable, byte[] bArr, int i10, int i11) {
        boolean z10;
        zzftw.zzk(i10, i10 + i11, bArr.length);
        zzfze zzfzeVar = this.zzb;
        int i12 = zzfzeVar.zzd;
        int i13 = 0;
        if (i11 <= i12) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzftw.zze(z10);
        long j10 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            j10 = (j10 | (bArr[i10 + i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8;
        }
        int i15 = (i11 + 1) * 8;
        int i16 = zzfzeVar.zzb;
        while (i13 < i11 * 8) {
            appendable.append(zzfzeVar.zza(zzfzeVar.zza & ((int) (j10 >>> ((i15 - i16) - i13)))));
            i13 += i16;
        }
        Character ch2 = this.zzc;
        if (ch2 != null) {
            while (i13 < i12 * 8) {
                ch2.charValue();
                appendable.append(cc.T);
                i13 += i16;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfzi(String str, String str2, Character ch2) {
        this(new zzfze(str, str2.toCharArray()), ch2);
    }
}
