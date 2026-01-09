package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgom implements zzgnk {
    private static final zzgom zza = new zzgom();

    private zzgom() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzc() {
        zzgmf.zza().zzd(zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final Class zza() {
        return zzgoj.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final Class zzb() {
        return zzgoj.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgnk
    public final /* bridge */ /* synthetic */ Object zze(zzglh zzglhVar, zzglq zzglqVar, zzgdl zzgdlVar) {
        zzgvs zzc;
        zzglg zze = zzglhVar.zze();
        if (zze != null) {
            zzgmt zzgmtVar = new zzgmt();
            for (int i10 = 0; i10 < zzglhVar.zza(); i10++) {
                zzglg zzd = zzglhVar.zzd(i10);
                zzgoj zzgojVar = (zzgoj) zzgdlVar.zza(zzd);
                zzgdh zzb = zzd.zzb();
                if (zzb instanceof zzgpb) {
                    zzc = ((zzgpb) zzb).zzd();
                } else if (zzb instanceof zzglm) {
                    zzc = ((zzglm) zzb).zzc();
                } else {
                    String name = zzb.getClass().getName();
                    String valueOf = String.valueOf(zzb.zza());
                    throw new GeneralSecurityException("Cannot get output prefix for key of class " + name + " with parameters " + valueOf);
                }
                zzgmtVar.zza(zzc, zzgojVar);
            }
            return new zzgok(zzgmtVar.zzb(), (zzgoj) zzgdlVar.zza(zze), null);
        }
        throw new GeneralSecurityException("no primary in primitive set");
    }
}
