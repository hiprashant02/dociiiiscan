package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhck extends zzgxv implements zzgzh {
    private static final zzhck zza;
    private static volatile zzgzo zzb;
    private int zzc;
    private zzhcj zzd;
    private zzgwn zzf;
    private zzgwn zzg;
    private int zzh;
    private byte zzi = 2;
    private zzgyh zze = zzgxv.zzbK();

    static {
        zzhck zzhckVar = new zzhck();
        zza = zzhckVar;
        zzgxv.zzbZ(zzhck.class, zzhckVar);
    }

    private zzhck() {
        zzgwn zzgwnVar = zzgwn.zzb;
        this.zzf = zzgwnVar;
        this.zzg = zzgwnVar;
    }

    public static zzhch zzc() {
        return (zzhch) zza.zzaZ();
    }

    public static /* synthetic */ void zzf(zzhck zzhckVar, zzhcg zzhcgVar) {
        zzhcgVar.getClass();
        zzgyh zzgyhVar = zzhckVar.zze;
        if (!zzgyhVar.zzc()) {
            zzhckVar.zze = zzgxv.zzbL(zzgyhVar);
        }
        zzhckVar.zze.add(zzhcgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    protected final Object zzdc(zzgxu zzgxuVar, Object obj, Object obj2) {
        byte b10 = 1;
        switch (zzgxuVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzi);
            case 1:
                if (obj == null) {
                    b10 = 0;
                }
                this.zzi = b10;
                return null;
            case 2:
                return zzgxv.zzbQ(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", "zze", zzhcg.class, "zzf", "zzg", "zzh"});
            case 3:
                return new zzhck();
            case 4:
                return new zzhch(null);
            case 5:
                return zza;
            case 6:
                zzgzo zzgzoVar = zzb;
                if (zzgzoVar == null) {
                    synchronized (zzhck.class) {
                        zzgzoVar = zzb;
                        if (zzgzoVar == null) {
                            zzgzoVar = new zzgxq(zza);
                            zzb = zzgzoVar;
                        }
                    }
                }
                return zzgzoVar;
            default:
                throw null;
        }
    }
}
