package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgrg extends zzgxv implements zzgzh {
    private static final zzgrg zza;
    private static volatile zzgzo zzb;
    private int zzc;
    private zzgrj zzd;
    private int zze;

    static {
        zzgrg zzgrgVar = new zzgrg();
        zza = zzgrgVar;
        zzgxv.zzbZ(zzgrg.class, zzgrgVar);
    }

    private zzgrg() {
    }

    public static zzgre zzb() {
        return (zzgre) zza.zzaZ();
    }

    public static zzgrg zzd(zzgwn zzgwnVar, zzgxf zzgxfVar) {
        return (zzgrg) zzgxv.zzbr(zza, zzgwnVar, zzgxfVar);
    }

    public static /* synthetic */ void zzh(zzgrg zzgrgVar, zzgrj zzgrjVar) {
        zzgrjVar.getClass();
        zzgrgVar.zzd = zzgrjVar;
        zzgrgVar.zzc |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    protected final Object zzdc(zzgxu zzgxuVar, Object obj, Object obj2) {
        int ordinal = zzgxuVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                zzgzo zzgzoVar = zzb;
                                if (zzgzoVar == null) {
                                    synchronized (zzgrg.class) {
                                        zzgzoVar = zzb;
                                        if (zzgzoVar == null) {
                                            zzgzoVar = new zzgxq(zza);
                                            zzb = zzgzoVar;
                                        }
                                    }
                                }
                                return zzgzoVar;
                            }
                            throw null;
                        }
                        return zza;
                    }
                    return new zzgre(null);
                }
                return new zzgrg();
            }
            return zzgxv.zzbQ(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }

    public final zzgrj zzf() {
        zzgrj zzgrjVar = this.zzd;
        if (zzgrjVar == null) {
            return zzgrj.zzd();
        }
        return zzgrjVar;
    }
}
