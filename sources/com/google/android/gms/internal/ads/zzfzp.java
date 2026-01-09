package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfzp {
    public static final /* synthetic */ int zza = 0;

    static {
        Math.log(2.0d);
    }

    public static int zza(double d10, RoundingMode roundingMode) {
        boolean z10;
        boolean zzd;
        boolean z11 = false;
        if (d10 > 0.0d && zzfzq.zzb(d10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzftw.zzf(z10, "x must be positive and finite");
        int exponent = Math.getExponent(d10);
        if (Math.getExponent(d10) >= -1022) {
            switch (zzfzo.zza[roundingMode.ordinal()]) {
                case 1:
                    zzfzv.zzb(zzd(d10));
                    return exponent;
                case 2:
                    return exponent;
                case 3:
                    z11 = !zzd(d10);
                    break;
                case 4:
                    if (exponent < 0) {
                        z11 = true;
                    }
                    zzd = zzd(d10);
                    z11 &= !zzd;
                    break;
                case 5:
                    if (exponent >= 0) {
                        z11 = true;
                    }
                    zzd = zzd(d10);
                    z11 &= !zzd;
                    break;
                case 6:
                case 7:
                case 8:
                    double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & 4503599627370495L) | 4607182418800017408L);
                    if (longBitsToDouble * longBitsToDouble > 2.0d) {
                        z11 = true;
                        break;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            if (z11) {
                return exponent + 1;
            }
            return exponent;
        }
        return zza(d10 * 4.503599627370496E15d, roundingMode) - 52;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (java.lang.Math.abs(r8 - r4) == 0.5d) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long zzb(double r8, java.math.RoundingMode r10) {
        /*
            boolean r0 = com.google.android.gms.internal.ads.zzfzq.zzb(r8)
            if (r0 == 0) goto Lbb
            int[] r0 = com.google.android.gms.internal.ads.zzfzo.zza
            int r1 = r10.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r4 = 0
            switch(r0) {
                case 1: goto L76;
                case 2: goto L65;
                case 3: goto L56;
                case 4: goto L7d;
                case 5: goto L45;
                case 6: goto L40;
                case 7: goto L2b;
                case 8: goto L1c;
                default: goto L16;
            }
        L16:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L1c:
            double r4 = java.lang.Math.rint(r8)
            double r6 = r8 - r4
            double r6 = java.lang.Math.abs(r6)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L7e
            goto L7d
        L2b:
            double r4 = java.lang.Math.rint(r8)
            double r6 = r8 - r4
            double r6 = java.lang.Math.abs(r6)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L7e
            double r2 = java.lang.Math.copySign(r2, r8)
            double r4 = r8 + r2
            goto L7e
        L40:
            double r4 = java.lang.Math.rint(r8)
            goto L7e
        L45:
            boolean r0 = zzc(r8)
            if (r0 == 0) goto L4c
            goto L7d
        L4c:
            long r2 = (long) r8
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L53
            r0 = r1
            goto L54
        L53:
            r0 = -1
        L54:
            long r4 = (long) r0
            goto L73
        L56:
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L7d
            boolean r0 = zzc(r8)
            if (r0 == 0) goto L61
            goto L7d
        L61:
            long r2 = (long) r8
            r4 = 1
            goto L73
        L65:
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 >= 0) goto L7d
            boolean r0 = zzc(r8)
            if (r0 == 0) goto L70
            goto L7d
        L70:
            long r2 = (long) r8
            r4 = -1
        L73:
            long r2 = r2 + r4
            double r4 = (double) r2
            goto L7e
        L76:
            boolean r0 = zzc(r8)
            com.google.android.gms.internal.ads.zzfzv.zzb(r0)
        L7d:
            r4 = r8
        L7e:
            r2 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            double r2 = r2 - r4
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            r2 = 0
            if (r0 >= 0) goto L8a
            r0 = r1
            goto L8b
        L8a:
            r0 = r2
        L8b:
            r6 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 >= 0) goto L92
            goto L93
        L92:
            r1 = r2
        L93:
            r0 = r0 & r1
            if (r0 == 0) goto L98
            long r8 = (long) r4
            return r8
        L98:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "rounded value is out of range for input "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r8 = " and rounding mode "
            r1.append(r8)
            r1.append(r10)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        Lbb:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "input is infinite or NaN"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfzp.zzb(double, java.math.RoundingMode):long");
    }

    public static boolean zzc(double d10) {
        if (!zzfzq.zzb(d10)) {
            return false;
        }
        if (d10 != 0.0d && 52 - Long.numberOfTrailingZeros(zzfzq.zza(d10)) > Math.getExponent(d10)) {
            return false;
        }
        return true;
    }

    public static boolean zzd(double d10) {
        if (d10 > 0.0d && zzfzq.zzb(d10)) {
            long zza2 = zzfzq.zza(d10);
            if ((zza2 & ((-1) + zza2)) == 0) {
                return true;
            }
        }
        return false;
    }
}
