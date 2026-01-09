package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhbh extends zzgxv implements zzgzh {
    private static final zzhbh zza;
    private static volatile zzgzo zzb;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        zzhbh zzhbhVar = new zzhbh();
        zza = zzhbhVar;
        zzgxv.zzbZ(zzhbh.class, zzhbhVar);
    }

    private zzhbh() {
    }

    public static zzhbg zzc() {
        return (zzhbg) zza.zzaZ();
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
                                    synchronized (zzhbh.class) {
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
                    return new zzhbg(null);
                }
                return new zzhbh();
            }
            return zzgxv.zzbQ(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
