package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzamy {
    public byte[] zza;
    public int zzb;
    private final int zzc;
    private boolean zzd;
    private boolean zze;

    public zzamy(int i10, int i11) {
        this.zzc = i10;
        byte[] bArr = new byte[Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
        this.zza = bArr;
        bArr[2] = 1;
    }

    public final void zza(byte[] bArr, int i10, int i11) {
        if (!this.zzd) {
            return;
        }
        int i12 = i11 - i10;
        byte[] bArr2 = this.zza;
        int length = bArr2.length;
        int i13 = this.zzb + i12;
        if (length < i13) {
            this.zza = Arrays.copyOf(bArr2, i13 + i13);
        }
        System.arraycopy(bArr, i10, this.zza, this.zzb, i12);
        this.zzb += i12;
    }

    public final void zzb() {
        this.zzd = false;
        this.zze = false;
    }

    public final void zzc(int i10) {
        boolean z10 = true;
        zzdc.zzf(!this.zzd);
        if (i10 != this.zzc) {
            z10 = false;
        }
        this.zzd = z10;
        if (z10) {
            this.zzb = 3;
            this.zze = false;
        }
    }

    public final boolean zzd(int i10) {
        if (!this.zzd) {
            return false;
        }
        this.zzb -= i10;
        this.zzd = false;
        this.zze = true;
        return true;
    }

    public final boolean zze() {
        return this.zze;
    }
}
