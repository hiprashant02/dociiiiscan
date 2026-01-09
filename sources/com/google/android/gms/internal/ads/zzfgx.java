package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfgx extends zzgxv implements zzgzh {
    private static final zzfgx zza;
    private static volatile zzgzo zzb;
    private int zzc;
    private zzfgu zzd;

    static {
        zzfgx zzfgxVar = new zzfgx();
        zza = zzfgxVar;
        zzgxv.zzbZ(zzfgx.class, zzfgxVar);
    }

    private zzfgx() {
    }

    public static zzfgw zza() {
        return (zzfgw) zza.zzaZ();
    }

    public static /* bridge */ /* synthetic */ zzfgx zzb() {
        return zza;
    }

    public static /* synthetic */ void zzc(zzfgx zzfgxVar, zzfgu zzfguVar) {
        zzfguVar.getClass();
        zzfgxVar.zzd = zzfguVar;
        zzfgxVar.zzc |= 1;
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
                                    synchronized (zzfgx.class) {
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
                    return new zzfgw(null);
                }
                return new zzfgx();
            }
            return zzgxv.zzbQ(zza, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zzc", "zzd"});
        }
        return (byte) 1;
    }
}
