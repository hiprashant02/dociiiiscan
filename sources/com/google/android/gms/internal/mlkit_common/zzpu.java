package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import nc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final class zzpu implements zzpi {
    private final zzlg zza;
    private zzod zzb = new zzod();

    private zzpu(zzlg zzlgVar, int i10) {
        this.zza = zzlgVar;
        zzqf.zza();
    }

    public static zzpi zzf(zzlg zzlgVar) {
        return new zzpu(zzlgVar, 0);
    }

    public static zzpi zzg() {
        return new zzpu(new zzlg(), 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpi
    public final zzpi zza(zzlf zzlfVar) {
        this.zza.zzf(zzlfVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpi
    public final zzpi zzb(zzlm zzlmVar) {
        this.zza.zzi(zzlmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpi
    public final zzpi zzc(zzod zzodVar) {
        this.zzb = zzodVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpi
    public final String zzd() {
        zzof zzf = this.zza.zzk().zzf();
        if (zzf != null && !zzag.zzc(zzf.zzk())) {
            return (String) Preconditions.checkNotNull(zzf.zzk());
        }
        return "NA";
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpi
    public final byte[] zze(int i10, boolean z10) {
        boolean z11;
        int i11 = i10 ^ 1;
        zzod zzodVar = this.zzb;
        if (1 != i11) {
            z11 = false;
        } else {
            z11 = true;
        }
        zzodVar.zzf(Boolean.valueOf(z11));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzj(this.zzb.zzm());
        try {
            zzqf.zza();
            if (i10 == 0) {
                return new d().i(zzjj.zza).j(true).h().encode(this.zza.zzk()).getBytes(cc.N);
            }
            zzli zzk = this.zza.zzk();
            zzbs zzbsVar = new zzbs();
            zzjj.zza.configure(zzbsVar);
            return zzbsVar.zza().zza(zzk);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
