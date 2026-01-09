package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgph implements zzgnk {
    private static final zzgph zza = new zzgph();
    private static final zzgna zzb = zzgna.zzb(new zzgpd(), zzglm.class, zzgdu.class);

    zzgph() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzc() {
        zzgmf.zza().zzd(zza);
        zzgmf.zza().zzc(zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final Class zza() {
        return zzgdu.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final Class zzb() {
        return zzgdu.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final /* bridge */ /* synthetic */ Object zze(zzglh zzglhVar, zzglq zzglqVar, zzgdl zzgdlVar) {
        zzglr zzglrVar;
        zzglr zzglrVar2;
        zzgvs zzc;
        zzgmt zzgmtVar = new zzgmt();
        for (int i10 = 0; i10 < zzglhVar.zza(); i10++) {
            zzglg zzd = zzglhVar.zzd(i10);
            zzgdu zzgduVar = (zzgdu) zzgdlVar.zza(zzd);
            zzgdh zzb2 = zzd.zzb();
            if (zzb2 instanceof zzgpb) {
                zzc = ((zzgpb) zzb2).zzd();
            } else if (zzb2 instanceof zzglm) {
                zzc = ((zzglm) zzb2).zzc();
            } else {
                String name = zzb2.getClass().getName();
                String valueOf = String.valueOf(zzb2.zza());
                throw new GeneralSecurityException("Cannot get output prefix for key of class " + name + " with parameters " + valueOf);
            }
            zzgmtVar.zza(zzc, new zzgpe(zzgduVar, zzd.zza()));
        }
        if (!zzglqVar.zza()) {
            zzgls zza2 = zzgmd.zzb().zza();
            zzglr zza3 = zza2.zza(zzglhVar, zzglqVar, "mac", "compute");
            zzglrVar2 = zza2.zza(zzglhVar, zzglqVar, "mac", "verify");
            zzglrVar = zza3;
        } else {
            zzglrVar = zzglv.zza;
            zzglrVar2 = zzglrVar;
        }
        return new zzgpf(new zzgpe((zzgdu) zzgdlVar.zza(zzglhVar.zze()), zzglhVar.zze().zza()), zzgmtVar.zzb(), zzglrVar, zzglrVar2, null);
    }
}
