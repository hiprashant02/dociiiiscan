package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzalj {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzek zzc = new zzek();
    private final StringBuilder zzd = new StringBuilder();

    static String zza(zzek zzekVar, StringBuilder sb2) {
        zzc(zzekVar);
        if (zzekVar.zza() == 0) {
            return null;
        }
        String zzd = zzd(zzekVar, sb2);
        if (!"".equals(zzd)) {
            return zzd;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((char) zzekVar.zzm());
        return sb3.toString();
    }

    static void zzc(zzek zzekVar) {
        while (true) {
            for (boolean z10 = true; zzekVar.zza() > 0 && z10; z10 = false) {
                char c10 = (char) zzekVar.zzN()[zzekVar.zzc()];
                if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                    int zzc = zzekVar.zzc();
                    int zzd = zzekVar.zzd();
                    byte[] zzN = zzekVar.zzN();
                    if (zzc + 2 <= zzd) {
                        int i10 = zzc + 1;
                        if (zzN[zzc] == 47) {
                            int i11 = i10 + 1;
                            if (zzN[i10] == 42) {
                                while (true) {
                                    int i12 = i11 + 1;
                                    if (i12 >= zzd) {
                                        break;
                                    } else if (((char) zzN[i11]) == '*' && ((char) zzN[i12]) == '/') {
                                        zzd = i12 + 1;
                                        i11 = zzd;
                                    } else {
                                        i11 = i12;
                                    }
                                }
                                zzekVar.zzM(zzd - zzekVar.zzc());
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    zzekVar.zzM(1);
                }
            }
            return;
        }
    }

    private static String zzd(zzek zzekVar, StringBuilder sb2) {
        sb2.setLength(0);
        int zzc = zzekVar.zzc();
        int zzd = zzekVar.zzd();
        loop0: while (true) {
            for (boolean z10 = false; zzc < zzd && !z10; z10 = true) {
                char c10 = (char) zzekVar.zzN()[zzc];
                if ((c10 >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || ((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                    sb2.append(c10);
                    zzc++;
                }
            }
        }
        zzekVar.zzM(zzc - zzekVar.zzc());
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x0307, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
        if (")".equals(zza(r4, r1)) == false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zzb(com.google.android.gms.internal.ads.zzek r18) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalj.zzb(com.google.android.gms.internal.ads.zzek):java.util.List");
    }
}
