package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhcg extends zzgxv implements zzgzh {
    private static final zzhcg zza;
    private static volatile zzgzo zzb;
    private int zzc;
    private zzgwn zzd;
    private zzgwn zze;
    private byte zzf = 2;

    static {
        zzhcg zzhcgVar = new zzhcg();
        zza = zzhcgVar;
        zzgxv.zzbZ(zzhcg.class, zzhcgVar);
    }

    private zzhcg() {
        zzgwn zzgwnVar = zzgwn.zzb;
        this.zzd = zzgwnVar;
        this.zze = zzgwnVar;
    }

    public static zzhcf zzc() {
        return (zzhcf) zza.zzaZ();
    }

    public static /* bridge */ /* synthetic */ zzhcg zzd() {
        return zza;
    }

    public static /* synthetic */ void zzf(zzhcg zzhcgVar, zzgwn zzgwnVar) {
        zzhcgVar.zzc |= 1;
        zzhcgVar.zzd = zzgwnVar;
    }

    public static /* synthetic */ void zzg(zzhcg zzhcgVar, zzgwn zzgwnVar) {
        zzhcgVar.zzc |= 2;
        zzhcgVar.zze = zzgwnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    protected final Object zzdc(zzgxu zzgxuVar, Object obj, Object obj2) {
        byte b10 = 1;
        switch (zzgxuVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzf);
            case 1:
                if (obj == null) {
                    b10 = 0;
                }
                this.zzf = b10;
                return null;
            case 2:
                return zzgxv.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new zzhcg();
            case 4:
                return new zzhcf(null);
            case 5:
                return zza;
            case 6:
                zzgzo zzgzoVar = zzb;
                if (zzgzoVar == null) {
                    synchronized (zzhcg.class) {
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
