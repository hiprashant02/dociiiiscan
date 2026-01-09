package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgdr implements zzglh {
    private final zzgtb zza;
    private final List zzb;
    private final zzglq zzc;

    public /* synthetic */ zzgdr(zzgtb zzgtbVar, List list, zzglq zzglqVar, zzgdq zzgdqVar) {
        this.zza = zzgtbVar;
        this.zzb = list;
        this.zzc = zzglqVar;
    }

    public static final zzgdr zzb(zzgtb zzgtbVar) {
        zzj(zzgtbVar);
        return new zzgdr(zzgtbVar, zzi(zzgtbVar));
    }

    public static final zzgdr zzc(zzgdv zzgdvVar) {
        zzgdo zzgdoVar = new zzgdo();
        zzgdm zzgdmVar = new zzgdm(zzgdvVar, null);
        zzgdmVar.zzd();
        zzgdmVar.zzc();
        zzgdoVar.zza(zzgdmVar);
        return zzgdoVar.zzb();
    }

    public static /* bridge */ /* synthetic */ void zzh(zzgtb zzgtbVar) {
        zzj(zzgtbVar);
    }

    private static List zzi(zzgtb zzgtbVar) {
        Integer valueOf;
        zzgdh zza;
        zzgdj zzgdjVar;
        boolean z10;
        ArrayList arrayList = new ArrayList(zzgtbVar.zza());
        for (zzgsz zzgszVar : zzgtbVar.zzh()) {
            int zza2 = zzgszVar.zza();
            try {
                int zza3 = zzgszVar.zza();
                if (zzgszVar.zzf() == zzgtt.RAW) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(zza3);
                }
                zzgnl zza4 = zzgnl.zza(zzgszVar.zzb().zzg(), zzgszVar.zzb().zzf(), zzgszVar.zzb().zzb(), zzgszVar.zzf(), valueOf);
                zzgmi zzc = zzgmi.zzc();
                zzgdz zza5 = zzgdz.zza();
                if (!zzc.zzj(zza4)) {
                    zza = new zzglm(zza4, zza5);
                } else {
                    zza = zzc.zza(zza4, zza5);
                }
                int zzk = zzgszVar.zzk() - 2;
                if (zzk != 1) {
                    if (zzk != 2) {
                        if (zzk == 3) {
                            zzgdjVar = zzgdj.zzc;
                        } else {
                            throw new GeneralSecurityException("Unknown key status");
                            break;
                        }
                    } else {
                        zzgdjVar = zzgdj.zzb;
                    }
                } else {
                    zzgdjVar = zzgdj.zza;
                }
                zzgdj zzgdjVar2 = zzgdjVar;
                if (zza2 == zzgtbVar.zzb()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new zzgdp(zza, zzgdjVar2, zza2, z10, null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void zzj(zzgtb zzgtbVar) {
        if (zzgtbVar != null && zzgtbVar.zza() > 0) {
            return;
        }
        throw new GeneralSecurityException("empty keyset");
    }

    public final String toString() {
        int i10 = zzgec.zza;
        zzgtc zza = zzgtg.zza();
        zzgtb zzgtbVar = this.zza;
        zza.zzb(zzgtbVar.zzb());
        for (zzgsz zzgszVar : zzgtbVar.zzh()) {
            zzgtd zza2 = zzgte.zza();
            zza2.zzc(zzgszVar.zzb().zzg());
            zza2.zzd(zzgszVar.zzk());
            zza2.zzb(zzgszVar.zzf());
            zza2.zza(zzgszVar.zza());
            zza.zza((zzgte) zza2.zzbr());
        }
        return ((zzgtg) zza.zzbr()).toString();
    }

    @Override // com.google.android.gms.internal.ads.zzglh
    public final int zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzglh
    public final /* bridge */ /* synthetic */ zzglg zzd(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzglh
    public final /* bridge */ /* synthetic */ zzglg zze() {
        throw null;
    }

    public final zzgtb zzf() {
        return this.zza;
    }

    public final Object zzg(zzgdc zzgdcVar, Class cls) {
        boolean z10;
        if (zzgdcVar instanceof zzgkw) {
            zzgkw zzgkwVar = (zzgkw) zzgdcVar;
            Class zza = zzgkwVar.zza(cls);
            zzgtb zzgtbVar = this.zza;
            int i10 = zzgec.zza;
            int zzb = zzgtbVar.zzb();
            int i11 = 0;
            int i12 = 0;
            boolean z11 = false;
            boolean z12 = true;
            for (zzgsz zzgszVar : zzgtbVar.zzh()) {
                if (zzgszVar.zzk() == 3) {
                    if (zzgszVar.zzj()) {
                        if (zzgszVar.zzf() != zzgtt.UNKNOWN_PREFIX) {
                            if (zzgszVar.zzk() != 2) {
                                if (zzgszVar.zza() == zzb) {
                                    if (!z11) {
                                        z11 = true;
                                    } else {
                                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                                    }
                                }
                                if (zzgszVar.zzb().zzb() != zzgsn.ASYMMETRIC_PUBLIC) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                z12 &= z10;
                                i12++;
                            } else {
                                throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzgszVar.zza())));
                            }
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzgszVar.zza())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzgszVar.zza())));
                    }
                }
            }
            if (i12 != 0) {
                if (!z11 && !z12) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                zzgnf zzb2 = zzgnj.zzb(zza);
                while (true) {
                    List list = this.zzb;
                    if (i11 < list.size()) {
                        zzgsz zzd = zzgtbVar.zzd(i11);
                        if (zzd.zzk() == 3) {
                            zzgdp zzgdpVar = (zzgdp) list.get(i11);
                            if (zzgdpVar != null) {
                                zzgdh zzb3 = zzgdpVar.zzb();
                                if (zzd.zza() == zzgtbVar.zzb()) {
                                    zzb2.zzb(zzb3, zzd);
                                } else {
                                    zzb2.zza(zzb3, zzd);
                                }
                            } else {
                                throw new GeneralSecurityException("Key parsing of key with index " + i11 + " and type_url " + zzd.zzb().zzg() + " failed, unable to get primitive");
                            }
                        }
                        i11++;
                    } else {
                        return zzgkwVar.zzc(zzb2.zzc(), this.zzc, new zzgdl(zzgkwVar, zza), cls);
                    }
                }
            } else {
                throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
            }
        } else {
            throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
        }
    }

    private zzgdr(zzgtb zzgtbVar, List list) {
        this.zza = zzgtbVar;
        this.zzb = list;
        this.zzc = zzglq.zza;
    }
}
