package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import nc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final class zzro implements zzra {
    private final zznf zza;
    private zzpx zzb = new zzpx();
    private final int zzc;

    private zzro(zznf zznfVar, int i10) {
        this.zza = zznfVar;
        zzrx.zza();
        this.zzc = i10;
    }

    public static zzra zzf(zznf zznfVar) {
        return new zzro(zznfVar, 0);
    }

    public static zzra zzg(zznf zznfVar, int i10) {
        return new zzro(zznfVar, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzra
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzra
    public final zzra zzb(zzne zzneVar) {
        this.zza.zzf(zzneVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzra
    public final zzra zzc(zzpx zzpxVar) {
        this.zzb = zzpxVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzra
    public final String zzd() {
        zzpz zzf = this.zza.zzj().zzf();
        if (zzf != null && !zzar.zzb(zzf.zzk())) {
            return (String) Preconditions.checkNotNull(zzf.zzk());
        }
        return "NA";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzra
    public final byte[] zze(int i10, boolean z10) {
        boolean z11;
        int i11 = i10 ^ 1;
        zzpx zzpxVar = this.zzb;
        if (1 != i11) {
            z11 = false;
        } else {
            z11 = true;
        }
        zzpxVar.zzf(Boolean.valueOf(z11));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzi(this.zzb.zzm());
        try {
            zzrx.zza();
            if (i10 == 0) {
                return new d().i(zzlh.zza).j(true).h().encode(this.zza.zzj()).getBytes(cc.N);
            }
            zznh zzj = this.zza.zzj();
            zzdo zzdoVar = new zzdo();
            zzlh.zza.configure(zzdoVar);
            return zzdoVar.zza().zza(zzj);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
