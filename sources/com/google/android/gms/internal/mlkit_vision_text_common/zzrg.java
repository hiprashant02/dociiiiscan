package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import nc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzrg implements zzqs {
    private final zzmx zza;
    private zzps zzb = new zzps();
    private final int zzc;

    private zzrg(zzmx zzmxVar, int i10) {
        this.zza = zzmxVar;
        zzrp.zza();
        this.zzc = i10;
    }

    public static zzqs zzf(zzmx zzmxVar) {
        return new zzrg(zzmxVar, 0);
    }

    public static zzqs zzg(zzmx zzmxVar, int i10) {
        return new zzrg(zzmxVar, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqs
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqs
    public final zzqs zzb(zzmw zzmwVar) {
        this.zza.zzf(zzmwVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqs
    public final zzqs zzc(zzps zzpsVar) {
        this.zzb = zzpsVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqs
    public final String zzd() {
        zzpu zzf = this.zza.zzj().zzf();
        if (zzf != null && !zzab.zzb(zzf.zzk())) {
            return (String) Preconditions.checkNotNull(zzf.zzk());
        }
        return "NA";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqs
    public final byte[] zze(int i10, boolean z10) {
        boolean z11;
        int i11 = i10 ^ 1;
        zzps zzpsVar = this.zzb;
        if (1 != i11) {
            z11 = false;
        } else {
            z11 = true;
        }
        zzpsVar.zzf(Boolean.valueOf(z11));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzi(this.zzb.zzm());
        try {
            zzrp.zza();
            if (i10 == 0) {
                return new d().i(zzkz.zza).j(true).h().encode(this.zza.zzj()).getBytes(cc.N);
            }
            zzmz zzj = this.zza.zzj();
            zzde zzdeVar = new zzde();
            zzkz.zza.configure(zzdeVar);
            return zzdeVar.zza().zza(zzj);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
