package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzghf {
    public static final /* synthetic */ int zza = 0;
    private static final zzgvs zzb;
    private static final zzgmr zzc;
    private static final zzgmn zzd;
    private static final zzglf zze;
    private static final zzglb zzf;

    static {
        zzgvs zzb2 = zzgnx.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzb = zzb2;
        zzc = zzgmr.zzb(new zzghb(), zzgha.class, zzgnm.class);
        zzd = zzgmn.zzb(new zzghc(), zzb2, zzgnm.class);
        zze = zzglf.zzb(new zzghd(), zzggy.class, zzgnl.class);
        zzf = zzglb.zzb(new zzghe(), zzb2, zzgnl.class);
    }

    public static /* synthetic */ zzggy zza(zzgnl zzgnlVar, zzgdz zzgdzVar) {
        if (zzgnlVar.zzg().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                zzgtj zzd2 = zzgtj.zzd(zzgnlVar.zze(), zzgxf.zza());
                if (zzd2.zza() == 0) {
                    return zzggy.zzc(zzgha.zzc(zzd2.zzf().zzf(), zzf(zzgnlVar.zzc())), zzgnlVar.zzf());
                }
                String valueOf = String.valueOf(zzd2);
                throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + valueOf);
            } catch (zzgyk e10) {
                throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
    }

    public static /* synthetic */ zzgha zzb(zzgnm zzgnmVar) {
        if (zzgnmVar.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                return zzgha.zzc(zzgtm.zzd(zzgnmVar.zzc().zzh(), zzgxf.zza()).zzf(), zzf(zzgnmVar.zzc().zzg()));
            } catch (zzgyk e10) {
                throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzgnmVar.zzc().zzi())));
    }

    public static /* synthetic */ zzgnl zzc(zzggy zzggyVar, zzgdz zzgdzVar) {
        zzgth zzb2 = zzgtj.zzb();
        zzgtk zza2 = zzgtm.zza();
        zza2.zza(zzggyVar.zzd().zzd());
        zzb2.zza((zzgtm) zza2.zzbr());
        return zzgnl.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzgtj) zzb2.zzbr()).zzaN(), zzgsn.REMOTE, zzg(zzggyVar.zzd().zzb()), zzggyVar.zze());
    }

    public static /* synthetic */ zzgnm zzd(zzgha zzghaVar) {
        zzgsr zza2 = zzgst.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzgtk zza3 = zzgtm.zza();
        zza3.zza(zzghaVar.zzd());
        zza2.zzc(((zzgtm) zza3.zzbr()).zzaN());
        zza2.zza(zzg(zzghaVar.zzb()));
        return zzgnm.zzb((zzgst) zza2.zzbr());
    }

    public static void zze(zzgmi zzgmiVar) {
        zzgmiVar.zzi(zzc);
        zzgmiVar.zzh(zzd);
        zzgmiVar.zzg(zze);
        zzgmiVar.zzf(zzf);
    }

    private static zzggz zzf(zzgtt zzgttVar) {
        int ordinal = zzgttVar.ordinal();
        if (ordinal != 1) {
            if (ordinal == 3) {
                return zzggz.zzb;
            }
            int zza2 = zzgttVar.zza();
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zza2);
        }
        return zzggz.zza;
    }

    private static zzgtt zzg(zzggz zzggzVar) {
        if (zzggz.zza.equals(zzggzVar)) {
            return zzgtt.TINK;
        }
        if (zzggz.zzb.equals(zzggzVar)) {
            return zzgtt.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzggzVar.toString()));
    }
}
