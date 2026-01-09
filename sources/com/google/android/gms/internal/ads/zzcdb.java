package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcdb extends zzccs implements zzcaw {
    public static final /* synthetic */ int zzd = 0;
    private zzcax zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcck zzi;
    private long zzj;
    private long zzk;

    public zzcdb(zzcbg zzcbgVar, zzcbf zzcbfVar) {
        super(zzcbgVar);
        zzcdt zzcdtVar = new zzcdt(zzcbgVar.getContext(), zzcbfVar, (zzcbg) this.zzc.get(), null);
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("ExoPlayerAdapter initialized.");
        this.zze = zzcdtVar;
        zzcdtVar.zzL(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.google.android.gms.internal.ads.zzcdb, com.google.android.gms.internal.ads.zzccs] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.google.android.gms.internal.ads.zzcdb] */
    /* JADX WARN: Type inference failed for: r2v31 */
    public static /* synthetic */ void zzb(zzcdb zzcdbVar) {
        String str;
        zzcdb zzcdbVar2;
        zzcdb zzcdbVar3;
        zzbcg zzc;
        long longValue;
        long intValue;
        zzcdb zzcdbVar4;
        long j10;
        long j11;
        String str2;
        long j12;
        boolean z10;
        long j13;
        long j14;
        long j15;
        String zzc2 = zzc(zzcdbVar.zzf);
        String str3 = "error";
        try {
            zzbbz zzbbzVar = zzbci.zzN;
            zzc = com.google.android.gms.ads.internal.client.zzbd.zzc();
            longValue = ((Long) zzc.zzb(zzbbzVar)).longValue() * 1000;
            intValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzt)).intValue();
            zzcdbVar2 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcc)).booleanValue();
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
            str = zzc2;
            zzcdbVar2 = zzcdbVar;
        }
        synchronized (zzcdbVar) {
            try {
                long currentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
                long j16 = zzcdbVar.zzj;
                if (currentTimeMillis - j16 <= longValue) {
                    try {
                        if (!zzcdbVar.zzg) {
                            if (zzcdbVar.zzh) {
                                zzcdbVar3 = zzcdbVar;
                            } else if (zzcdbVar.zze.zzV()) {
                                long zzz = zzcdbVar.zze.zzz();
                                if (zzz > 0) {
                                    long zzv = zzcdbVar.zze.zzv();
                                    if (zzv != zzcdbVar.zzk) {
                                        if (zzv > 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        boolean z11 = z10;
                                        try {
                                            String str4 = zzcdbVar.zzf;
                                            if (zzcdbVar2 != 0) {
                                                j13 = zzcdbVar.zze.zzA();
                                            } else {
                                                j13 = -1;
                                            }
                                            if (zzcdbVar2 != 0) {
                                                j14 = zzcdbVar.zze.zzx();
                                            } else {
                                                j14 = -1;
                                            }
                                            if (zzcdbVar2 != 0) {
                                                j15 = zzcdbVar.zze.zzB();
                                            } else {
                                                j15 = -1;
                                            }
                                            long j17 = j13;
                                            j11 = intValue;
                                            str2 = zzc2;
                                            try {
                                                zzcdbVar.zzo(str4, zzc2, zzv, zzz, z11, j17, j14, j15, zzcax.zzs(), zzcax.zzu());
                                                zzcdbVar2 = zzcdbVar;
                                                j10 = zzv;
                                                try {
                                                    ((zzcdb) zzcdbVar2).zzk = j10;
                                                    j12 = zzz;
                                                    zzcdbVar2 = zzcdbVar2;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    str = str2;
                                                    throw th;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                zzcdbVar2 = zzcdbVar;
                                                str = str2;
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            zzcdbVar2 = zzcdbVar;
                                            str = zzc2;
                                        }
                                    } else {
                                        j10 = zzv;
                                        j11 = intValue;
                                        str2 = zzc2;
                                        zzcdbVar2 = zzcdbVar;
                                        j12 = zzz;
                                    }
                                    if (j10 >= j12) {
                                        zzcdbVar2.zzj(((zzcdb) zzcdbVar2).zzf, str2, j12);
                                        zzcdbVar3 = zzcdbVar2;
                                    } else {
                                        int i10 = (((zzcdb) zzcdbVar2).zze.zzw() > j11 ? 1 : (((zzcdb) zzcdbVar2).zze.zzw() == j11 ? 0 : -1));
                                        zzcdbVar4 = zzcdbVar2;
                                        if (i10 >= 0) {
                                            zzcdbVar4 = zzcdbVar2;
                                            if (j10 > 0) {
                                                zzcdbVar3 = zzcdbVar2;
                                            }
                                        }
                                    }
                                } else {
                                    zzcdbVar4 = zzcdbVar;
                                }
                                zzcdbVar4.zzx(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzO)).longValue());
                                return;
                            } else {
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                            com.google.android.gms.ads.internal.zzv.zzz().zzc(zzcdbVar3.zzi);
                        }
                        throw new IOException("Abort requested before buffering finished. ");
                    } catch (Throwable th6) {
                        th = th6;
                        str3 = zzc;
                        str = j16;
                    }
                } else {
                    str = zzc2;
                    zzcdbVar2 = zzcdbVar;
                    try {
                        throw new IOException("Timeout reached. Limit: " + longValue + " ms");
                    } catch (Throwable th7) {
                        th = th7;
                        str3 = "downloadTimeout";
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                str = zzc2;
                zzcdbVar2 = zzcdbVar;
            }
            try {
                throw th;
            } catch (Exception e11) {
                e = e11;
                String str5 = str3;
                String str6 = "Failed to preload url " + zzcdbVar2.zzf + " Exception: " + e.getMessage();
                int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj(str6);
                com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                zzcdbVar.release();
                zzcdbVar2.zzg(zzcdbVar2.zzf, str, str5, zzd(str5, e));
                zzcdbVar3 = zzcdbVar2;
                com.google.android.gms.ads.internal.zzv.zzz().zzc(zzcdbVar3.zzi);
            }
        }
    }

    protected static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzg(str)));
    }

    private static String zzd(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        return str + "/" + canonicalName + ":" + message;
    }

    private final void zzx(long j10) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new zzcda(this), j10);
    }

    @Override // com.google.android.gms.internal.ads.zzccs, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcax zzcaxVar = this.zze;
        if (zzcaxVar != null) {
            zzcaxVar.zzL(null);
            this.zze.zzH();
        }
    }

    public final zzcax zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzL(null);
        zzcax zzcaxVar = this.zze;
        this.zze = null;
        return zzcaxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final void zzf() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzg(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzi(boolean z10, long j10) {
        zzcbg zzcbgVar = (zzcbg) this.zzc.get();
        if (zzcbgVar != null) {
            zzbzk.zzf.execute(new zzccz(zzcbgVar, z10, j10));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzk(String str, Exception exc) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache error", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzl(String str, Exception exc) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk("Precache exception", exc);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final void zzp(int i10) {
        this.zze.zzJ(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final void zzq(int i10) {
        this.zze.zzK(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final void zzr(int i10) {
        this.zze.zzM(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final void zzs(int i10) {
        this.zze.zzN(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final boolean zzt(String str) {
        return zzu(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzccs] */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // com.google.android.gms.internal.ads.zzccs
    public final boolean zzu(String str, String[] strArr) {
        String str2;
        String str3;
        zzcdb zzcdbVar;
        long j10;
        long j11;
        long j12;
        ?? r12;
        long j13;
        String str4;
        long j14;
        long j15;
        boolean z10;
        long j16;
        long j17;
        long j18;
        long j19;
        zzcdb zzcdbVar2 = this;
        String str5 = str;
        zzcdbVar2.zzf = str5;
        String str6 = "error";
        String zzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            zzcdbVar2.zze.zzF(uriArr, zzcdbVar2.zzb);
            zzcbg zzcbgVar = (zzcbg) zzcdbVar2.zzc.get();
            if (zzcbgVar != null) {
                zzcbgVar.zzt(zzc, zzcdbVar2);
            }
            Clock zzC = com.google.android.gms.ads.internal.zzv.zzC();
            long currentTimeMillis = zzC.currentTimeMillis();
            long longValue = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzO)).longValue();
            long longValue2 = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzN)).longValue() * 1000;
            long intValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzt)).intValue();
            boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcc)).booleanValue();
            long j20 = -1;
            while (true) {
                synchronized (this) {
                    try {
                        if (zzC.currentTimeMillis() - currentTimeMillis <= longValue2) {
                            if (!zzcdbVar2.zzg) {
                                if (zzcdbVar2.zzh) {
                                    break;
                                } else if (zzcdbVar2.zze.zzV()) {
                                    long zzz = zzcdbVar2.zze.zzz();
                                    if (zzz > 0) {
                                        long zzv = zzcdbVar2.zze.zzv();
                                        if (zzv != j20) {
                                            if (zzv > 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (booleanValue) {
                                                j16 = zzcdbVar2.zze.zzA();
                                            } else {
                                                j16 = -1;
                                            }
                                            if (booleanValue) {
                                                j17 = zzcdbVar2.zze.zzx();
                                            } else {
                                                j17 = -1;
                                            }
                                            if (booleanValue) {
                                                j18 = zzcdbVar2.zze.zzB();
                                            } else {
                                                j18 = -1;
                                            }
                                            try {
                                                j10 = intValue;
                                                j19 = zzz;
                                                j11 = longValue2;
                                                j13 = longValue;
                                                str4 = zzc;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                zzcdbVar = this;
                                                str2 = str;
                                                str3 = zzc;
                                            }
                                            try {
                                                zzo(str, zzc, zzv, j19, z10, j16, j17, j18, zzcax.zzs(), zzcax.zzu());
                                                j15 = zzv;
                                                j14 = zzz;
                                                str2 = j19;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                zzcdbVar = this;
                                                str2 = str;
                                                str3 = str4;
                                                try {
                                                    throw th;
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    String str7 = str6;
                                                    int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                                                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to preload url " + str2 + " Exception: " + e.getMessage());
                                                    com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
                                                    release();
                                                    zzcdbVar.zzg(str2, str3, str7, zzd(str7, e));
                                                    return false;
                                                }
                                            }
                                        } else {
                                            j10 = intValue;
                                            j11 = longValue2;
                                            j13 = longValue;
                                            str4 = zzc;
                                            j14 = zzz;
                                            j15 = j20;
                                            str2 = intValue;
                                        }
                                        zzcdbVar = (zzv > j14 ? 1 : (zzv == j14 ? 0 : -1));
                                        if (zzcdbVar >= 0) {
                                            zzj(str, str4, j14);
                                        } else {
                                            try {
                                                zzcdb zzcdbVar3 = this;
                                                str2 = str;
                                                str3 = str4;
                                                if (zzcdbVar3.zze.zzw() < j10 || zzv <= 0) {
                                                    j12 = j13;
                                                    r12 = j15;
                                                    zzcdbVar = zzcdbVar3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                throw th;
                                            }
                                        }
                                    } else {
                                        j10 = intValue;
                                        j11 = longValue2;
                                        str2 = str5;
                                        str3 = zzc;
                                        zzcdbVar = zzcdbVar2;
                                        j12 = longValue;
                                        r12 = j20;
                                    }
                                    try {
                                        try {
                                            zzcdbVar.wait(j12);
                                        } catch (InterruptedException unused) {
                                            throw new IOException("Wait interrupted.");
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str6 = r12;
                                        throw th;
                                    }
                                } else {
                                    throw new IOException("ExoPlayer was released during preloading.");
                                }
                            } else {
                                throw new IOException("Abort requested before buffering finished. ");
                            }
                        } else {
                            throw new IOException("Timeout reached. Limit: " + longValue2 + " ms");
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str2 = str5;
                        str3 = zzc;
                        zzcdbVar = zzcdbVar2;
                    }
                }
                longValue = j12;
                zzcdbVar2 = zzcdbVar;
                str5 = str2;
                zzc = str3;
                intValue = j10;
                longValue2 = j11;
                j20 = r12;
            }
            return true;
        } catch (Exception e11) {
            e = e11;
            str2 = str5;
            str3 = zzc;
            zzcdbVar = zzcdbVar2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzv() {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzccs
    public final boolean zzw(String str, String[] strArr, zzcck zzcckVar) {
        this.zzf = str;
        this.zzi = zzcckVar;
        String zzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            this.zze.zzF(uriArr, this.zzb);
            zzcbg zzcbgVar = (zzcbg) this.zzc.get();
            if (zzcbgVar != null) {
                zzcbgVar.zzt(zzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            this.zzk = -1L;
            zzx(0L);
            return true;
        } catch (Exception e10) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to preload url " + str + " Exception: " + e10.getMessage());
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e10, "VideoStreamExoPlayerCache.preload");
            release();
            zzg(str, zzc, "error", zzd("error", e10));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzm(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    public final void zzD(int i10, int i11) {
    }
}
