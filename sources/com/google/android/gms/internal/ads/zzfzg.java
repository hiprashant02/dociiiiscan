package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfzg extends zzfzi {
    private zzfzg(zzfze zzfzeVar, Character ch2) {
        super(zzfzeVar, ch2);
        char[] cArr;
        cArr = zzfzeVar.zzf;
        zzftw.zze(cArr.length == 64);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi, com.google.android.gms.internal.ads.zzfzj
    final int zza(byte[] bArr, CharSequence charSequence) {
        CharSequence zzg = zzg(charSequence);
        int length = zzg.length();
        zzfze zzfzeVar = this.zzb;
        if (zzfzeVar.zzd(length)) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < zzg.length()) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                int zzb = (zzfzeVar.zzb(zzg.charAt(i10)) << 18) | (zzfzeVar.zzb(zzg.charAt(i12)) << 12);
                bArr[i11] = (byte) (zzb >>> 16);
                int i14 = i12 + 1;
                if (i14 < zzg.length()) {
                    int i15 = i14 + 1;
                    int zzb2 = zzb | (zzfzeVar.zzb(zzg.charAt(i14)) << 6);
                    i11 = i13 + 1;
                    bArr[i13] = (byte) ((zzb2 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                    if (i15 < zzg.length()) {
                        bArr[i11] = (byte) ((zzb2 | zzfzeVar.zzb(zzg.charAt(i15))) & LoaderCallbackInterface.INIT_FAILED);
                        i11++;
                        i10 = i15 + 1;
                    } else {
                        i10 = i15;
                    }
                } else {
                    i10 = i14;
                    i11 = i13;
                }
            }
            return i11;
        }
        throw new zzfzh("Invalid input length " + zzg.length());
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final zzfzj zzb(zzfze zzfzeVar, Character ch2) {
        return new zzfzg(zzfzeVar, ch2);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi, com.google.android.gms.internal.ads.zzfzj
    final void zzc(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        zzftw.zzk(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = i12 + 1;
            int i15 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i16 = bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i17 = i14 + 1;
            int i18 = bArr[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            zzfze zzfzeVar = this.zzb;
            int i19 = (i15 << 16) | (i16 << 8) | i18;
            appendable.append(zzfzeVar.zza(i19 >>> 18));
            appendable.append(zzfzeVar.zza((i19 >>> 12) & 63));
            appendable.append(zzfzeVar.zza((i19 >>> 6) & 63));
            appendable.append(zzfzeVar.zza(i19 & 63));
            i12 = i17 + 1;
        }
        if (i12 < i11) {
            zzh(appendable, bArr, i12, i11 - i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfzg(String str, String str2, Character ch2) {
        this(new zzfze(str, str2.toCharArray()), ch2);
    }
}
