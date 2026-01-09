package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzalf implements zzaka {
    private final zzek zza = new zzek();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzalf(List list) {
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.zzc = bArr[24];
            this.zzd = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.zze = true == "Serif".equals(zzeu.zzC(bArr, 43, bArr.length + (-43))) ? "serif" : "sans-serif";
            int i10 = bArr[25] * 20;
            this.zzg = i10;
            boolean z10 = (bArr[0] & 32) != 0;
            this.zzb = z10;
            if (z10) {
                this.zzf = Math.max(0.0f, Math.min(((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / i10, 0.95f));
                return;
            } else {
                this.zzf = 0.85f;
                return;
            }
        }
        this.zzc = 0;
        this.zzd = -1;
        this.zze = "sans-serif";
        this.zzb = false;
        this.zzf = 0.85f;
        this.zzg = -1;
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & LoaderCallbackInterface.INIT_FAILED) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            int i16 = i10 & 1;
            int i17 = i10 & 2;
            boolean z10 = true;
            if (i16 != 0) {
                if (i17 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                    z10 = false;
                }
            } else {
                if (i17 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
                }
                z10 = false;
            }
            if ((i10 & 4) == 0) {
                if (i16 == 0 && !z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
                    return;
                }
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaka
    public final void zza(byte[] bArr, int i10, int i11, zzajz zzajzVar, zzdk zzdkVar) {
        boolean z10;
        String zzB;
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        zzek zzekVar = this.zza;
        zzekVar.zzJ(bArr, i10 + i11);
        zzekVar.zzL(i10);
        int i15 = 1;
        int i16 = 0;
        int i17 = 2;
        if (zzekVar.zza() >= 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdc.zzd(z10);
        int zzq = zzekVar.zzq();
        if (zzq == 0) {
            zzB = "";
        } else {
            int zzc = zzekVar.zzc();
            Charset zzC = zzekVar.zzC();
            int zzc2 = zzekVar.zzc() - zzc;
            if (zzC == null) {
                zzC = StandardCharsets.UTF_8;
            }
            zzB = zzekVar.zzB(zzq - zzc2, zzC);
        }
        if (zzB.isEmpty()) {
            zzdkVar.zza(new zzajs(zzfww.zzn(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zzB);
        int i18 = this.zzc;
        zzc(spannableStringBuilder, i18, 0, 0, spannableStringBuilder.length(), 16711680);
        int i19 = this.zzd;
        zzb(spannableStringBuilder, i19, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.zze;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f10 = this.zzf;
        while (zzekVar.zza() >= 8) {
            int zzc3 = zzekVar.zzc();
            int zzg = zzekVar.zzg();
            int zzg2 = zzekVar.zzg();
            if (zzg2 == 1937013100) {
                if (zzekVar.zza() >= i17) {
                    z12 = i15;
                } else {
                    z12 = i16;
                }
                zzdc.zzd(z12);
                int zzq2 = zzekVar.zzq();
                int i20 = i16;
                while (i20 < zzq2) {
                    if (zzekVar.zza() >= 12) {
                        z13 = i15;
                    } else {
                        z13 = i16;
                    }
                    zzdc.zzd(z13);
                    int zzq3 = zzekVar.zzq();
                    int zzq4 = zzekVar.zzq();
                    zzekVar.zzM(i17);
                    int zzm = zzekVar.zzm();
                    zzekVar.zzM(i15);
                    int zzg3 = zzekVar.zzg();
                    if (zzq4 > spannableStringBuilder.length()) {
                        i13 = zzq2;
                        zzdx.zzf("Tx3gParser", "Truncating styl end (" + zzq4 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        i14 = spannableStringBuilder.length();
                    } else {
                        i13 = zzq2;
                        i14 = zzq4;
                    }
                    if (zzq3 >= i14) {
                        zzdx.zzf("Tx3gParser", "Ignoring styl with start (" + zzq3 + ") >= end (" + i14 + ").");
                    } else {
                        int i21 = i14;
                        zzc(spannableStringBuilder, zzm, i18, zzq3, i21, 0);
                        zzb(spannableStringBuilder, zzg3, i19, zzq3, i21, 0);
                    }
                    i20++;
                    zzq2 = i13;
                    i15 = 1;
                    i16 = 0;
                    i17 = 2;
                }
                i12 = i17;
            } else if (zzg2 == 1952608120 && this.zzb) {
                i12 = 2;
                if (zzekVar.zza() >= 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zzdc.zzd(z11);
                int i22 = this.zzg;
                int i23 = zzeu.zza;
                f10 = Math.max(0.0f, Math.min(zzekVar.zzq() / i22, 0.95f));
            } else {
                i12 = 2;
            }
            zzekVar.zzL(zzc3 + zzg);
            i17 = i12;
            i15 = 1;
            i16 = 0;
        }
        zzcs zzcsVar = new zzcs();
        zzcsVar.zzl(spannableStringBuilder);
        zzcsVar.zze(f10, 0);
        zzcsVar.zzf(0);
        zzdkVar.zza(new zzajs(zzfww.zzo(zzcsVar.zzp()), -9223372036854775807L, -9223372036854775807L));
    }
}
