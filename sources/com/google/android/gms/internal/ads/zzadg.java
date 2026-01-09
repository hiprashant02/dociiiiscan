package com.google.android.gms.internal.ads;

import java.io.EOFException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzadg {
    public static int zza(zzadd zzaddVar, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int zzb = zzaddVar.zzb(bArr, i10 + i12, i11 - i12);
            if (zzb == -1) {
                break;
            }
            i12 += zzb;
        }
        return i12;
    }

    public static void zzb(boolean z10, String str) {
        if (z10) {
            return;
        }
        throw zzaz.zza(str, null);
    }

    public static boolean zzc(zzadd zzaddVar, byte[] bArr, int i10, int i11, boolean z10) {
        try {
            return zzaddVar.zzm(bArr, 0, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static boolean zzd(zzadd zzaddVar, byte[] bArr, int i10, int i11) {
        try {
            zzaddVar.zzi(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzadd zzaddVar, int i10) {
        try {
            zzaddVar.zzk(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
