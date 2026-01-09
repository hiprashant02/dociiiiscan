package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzoo implements zzox {
    public static final zzfuo zza = new zzom();
    private static final Random zzb = new Random();
    private final zzbk zzc;
    private final zzbj zzd;
    private final HashMap zze;
    private zzow zzf;
    private zzbl zzg;
    private String zzh;
    private long zzi;

    public zzoo() {
        throw null;
    }

    public final long zzl() {
        long j10;
        long j11;
        zzon zzonVar = (zzon) this.zze.get(this.zzh);
        if (zzonVar != null) {
            j10 = zzonVar.zzd;
            if (j10 != -1) {
                j11 = zzonVar.zzd;
                return j11;
            }
        }
        return this.zzi + 1;
    }

    private final zzon zzm(int i10, zzuy zzuyVar) {
        long j10;
        int i11;
        zzuy zzuyVar2;
        zzuy zzuyVar3;
        HashMap hashMap = this.zze;
        long j11 = Long.MAX_VALUE;
        zzon zzonVar = null;
        for (zzon zzonVar2 : hashMap.values()) {
            zzonVar2.zzg(i10, zzuyVar);
            if (zzonVar2.zzj(i10, zzuyVar)) {
                j10 = zzonVar2.zzd;
                if (j10 != -1 && j10 >= j11) {
                    if (i11 == 0) {
                        int i12 = zzeu.zza;
                        zzuyVar2 = zzonVar.zze;
                        if (zzuyVar2 != null) {
                            zzuyVar3 = zzonVar2.zze;
                            if (zzuyVar3 != null) {
                                zzonVar = zzonVar2;
                            }
                        }
                    }
                } else {
                    zzonVar = zzonVar2;
                    j11 = j10;
                }
            }
        }
        if (zzonVar == null) {
            String zzn = zzn();
            zzon zzonVar3 = new zzon(this, zzn, i10, zzuyVar);
            hashMap.put(zzn, zzonVar3);
            return zzonVar3;
        }
        return zzonVar;
    }

    public static String zzn() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private final void zzo(zzon zzonVar) {
        long j10;
        long j11;
        j10 = zzonVar.zzd;
        if (j10 != -1) {
            j11 = zzonVar.zzd;
            this.zzi = j11;
        }
        this.zzh = null;
    }

    private final void zzp(zzmh zzmhVar) {
        String str;
        long j10;
        zzuy zzuyVar;
        zzuy zzuyVar2;
        zzuy zzuyVar3;
        String unused;
        String unused2;
        if (zzmhVar.zzb.zzo()) {
            String str2 = this.zzh;
            if (str2 != null) {
                zzon zzonVar = (zzon) this.zze.get(str2);
                zzonVar.getClass();
                zzo(zzonVar);
                return;
            }
            return;
        }
        zzon zzonVar2 = (zzon) this.zze.get(this.zzh);
        int i10 = zzmhVar.zzc;
        zzuy zzuyVar4 = zzmhVar.zzd;
        zzon zzm = zzm(i10, zzuyVar4);
        str = zzm.zzb;
        this.zzh = str;
        zzi(zzmhVar);
        if (zzuyVar4 != null && zzuyVar4.zzb()) {
            if (zzonVar2 != null) {
                long j11 = zzuyVar4.zzd;
                j10 = zzonVar2.zzd;
                if (j10 == j11) {
                    zzuyVar = zzonVar2.zze;
                    if (zzuyVar != null) {
                        zzuyVar2 = zzonVar2.zze;
                        if (zzuyVar2.zzb == zzuyVar4.zzb) {
                            zzuyVar3 = zzonVar2.zze;
                            if (zzuyVar3.zzc == zzuyVar4.zzc) {
                                return;
                            }
                        }
                    }
                }
            }
            unused = zzm(i10, new zzuy(zzuyVar4.zza, zzuyVar4.zzd)).zzb;
            unused2 = zzm.zzb;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final synchronized String zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final synchronized String zzf(zzbl zzblVar, zzuy zzuyVar) {
        String str;
        str = zzm(zzblVar.zzn(zzuyVar.zza, this.zzd).zzc, zzuyVar).zzb;
        return str;
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final synchronized void zzg(zzmh zzmhVar) {
        boolean z10;
        zzow zzowVar;
        String str;
        String str2 = this.zzh;
        if (str2 != null) {
            zzon zzonVar = (zzon) this.zze.get(str2);
            zzonVar.getClass();
            zzo(zzonVar);
        }
        Iterator it2 = this.zze.values().iterator();
        while (it2.hasNext()) {
            zzon zzonVar2 = (zzon) it2.next();
            it2.remove();
            z10 = zzonVar2.zzf;
            if (z10 && (zzowVar = this.zzf) != null) {
                str = zzonVar2.zzb;
                zzowVar.zzv(zzmhVar, str, false);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final void zzh(zzow zzowVar) {
        this.zzf = zzowVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x003a, code lost:
        if (r2 == r10.zzc) goto L21;
     */
    @Override // com.google.android.gms.internal.ads.zzox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzi(com.google.android.gms.internal.ads.zzmh r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzow r0 = r9.zzf     // Catch: java.lang.Throwable -> Lb4
            r0.getClass()
            com.google.android.gms.internal.ads.zzbl r0 = r10.zzb     // Catch: java.lang.Throwable -> Lb4
            boolean r1 = r0.zzo()     // Catch: java.lang.Throwable -> Lb4
            if (r1 == 0) goto L10
            goto Lb2
        L10:
            com.google.android.gms.internal.ads.zzuy r1 = r10.zzd     // Catch: java.lang.Throwable -> Lb4
            if (r1 == 0) goto L3c
            long r2 = r9.zzl()     // Catch: java.lang.Throwable -> Lb4
            long r4 = r1.zzd     // Catch: java.lang.Throwable -> Lb4
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 < 0) goto Lb2
            java.util.HashMap r2 = r9.zze     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r3 = r9.zzh     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzon r2 = (com.google.android.gms.internal.ads.zzon) r2     // Catch: java.lang.Throwable -> Lb4
            if (r2 == 0) goto L3c
            long r3 = com.google.android.gms.internal.ads.zzon.zzb(r2)     // Catch: java.lang.Throwable -> Lb4
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L3c
            int r2 = com.google.android.gms.internal.ads.zzon.zza(r2)     // Catch: java.lang.Throwable -> Lb4
            int r3 = r10.zzc     // Catch: java.lang.Throwable -> Lb4
            if (r2 != r3) goto Lb2
        L3c:
            int r2 = r10.zzc     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzon r3 = r9.zzm(r2, r1)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r4 = r9.zzh     // Catch: java.lang.Throwable -> Lb4
            if (r4 != 0) goto L4c
            java.lang.String r4 = com.google.android.gms.internal.ads.zzon.zzd(r3)     // Catch: java.lang.Throwable -> Lb4
            r9.zzh = r4     // Catch: java.lang.Throwable -> Lb4
        L4c:
            r4 = 1
            if (r1 == 0) goto L86
            boolean r5 = r1.zzb()     // Catch: java.lang.Throwable -> Lb4
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.zza     // Catch: java.lang.Throwable -> Lb4
            long r6 = r1.zzd     // Catch: java.lang.Throwable -> Lb4
            int r1 = r1.zzb     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzuy r8 = new com.google.android.gms.internal.ads.zzuy     // Catch: java.lang.Throwable -> Lb4
            r8.<init>(r5, r6, r1)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzon r2 = r9.zzm(r2, r8)     // Catch: java.lang.Throwable -> Lb4
            boolean r6 = com.google.android.gms.internal.ads.zzon.zzi(r2)     // Catch: java.lang.Throwable -> Lb4
            if (r6 != 0) goto L86
            com.google.android.gms.internal.ads.zzon.zzf(r2, r4)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzbj r6 = r9.zzd     // Catch: java.lang.Throwable -> Lb4
            r0.zzn(r5, r6)     // Catch: java.lang.Throwable -> Lb4
            r6.zzg(r1)     // Catch: java.lang.Throwable -> Lb4
            r0 = 0
            long r5 = com.google.android.gms.internal.ads.zzeu.zzv(r0)     // Catch: java.lang.Throwable -> Lb4
            long r7 = com.google.android.gms.internal.ads.zzeu.zzv(r0)     // Catch: java.lang.Throwable -> Lb4
            long r5 = r5 + r7
            java.lang.Math.max(r0, r5)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzon.zzd(r2)     // Catch: java.lang.Throwable -> Lb4
        L86:
            boolean r0 = com.google.android.gms.internal.ads.zzon.zzi(r3)     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto L92
            com.google.android.gms.internal.ads.zzon.zzf(r3, r4)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzon.zzd(r3)     // Catch: java.lang.Throwable -> Lb4
        L92:
            java.lang.String r0 = com.google.android.gms.internal.ads.zzon.zzd(r3)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = r9.zzh     // Catch: java.lang.Throwable -> Lb4
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto Lb2
            boolean r0 = com.google.android.gms.internal.ads.zzon.zzh(r3)     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto Lb2
            com.google.android.gms.internal.ads.zzon.zze(r3, r4)     // Catch: java.lang.Throwable -> Lb4
            com.google.android.gms.internal.ads.zzow r0 = r9.zzf     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = com.google.android.gms.internal.ads.zzon.zzd(r3)     // Catch: java.lang.Throwable -> Lb4
            r0.zzu(r10, r1)     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r9)
            return
        Lb2:
            monitor-exit(r9)
            return
        Lb4:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoo.zzi(com.google.android.gms.internal.ads.zzmh):void");
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final synchronized void zzj(zzmh zzmhVar, int i10) {
        boolean z10;
        String str;
        String str2;
        boolean z11;
        this.zzf.getClass();
        Iterator it2 = this.zze.values().iterator();
        while (it2.hasNext()) {
            zzon zzonVar = (zzon) it2.next();
            if (zzonVar.zzk(zzmhVar)) {
                it2.remove();
                z10 = zzonVar.zzf;
                if (z10) {
                    str = zzonVar.zzb;
                    boolean equals = str.equals(this.zzh);
                    boolean z12 = false;
                    if (i10 == 0 && equals) {
                        z11 = zzonVar.zzg;
                        if (z11) {
                            z12 = true;
                        }
                    }
                    if (equals) {
                        zzo(zzonVar);
                    }
                    zzow zzowVar = this.zzf;
                    str2 = zzonVar.zzb;
                    zzowVar.zzv(zzmhVar, str2, z12);
                }
            }
        }
        zzp(zzmhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final synchronized void zzk(zzmh zzmhVar) {
        boolean z10;
        String str;
        String str2;
        this.zzf.getClass();
        zzbl zzblVar = this.zzg;
        this.zzg = zzmhVar.zzb;
        Iterator it2 = this.zze.values().iterator();
        while (it2.hasNext()) {
            zzon zzonVar = (zzon) it2.next();
            if (!zzonVar.zzl(zzblVar, this.zzg) || zzonVar.zzk(zzmhVar)) {
                it2.remove();
                z10 = zzonVar.zzf;
                if (z10) {
                    str = zzonVar.zzb;
                    if (str.equals(this.zzh)) {
                        zzo(zzonVar);
                    }
                    zzow zzowVar = this.zzf;
                    str2 = zzonVar.zzb;
                    zzowVar.zzv(zzmhVar, str2, false);
                }
            }
        }
        zzp(zzmhVar);
    }

    public zzoo(zzfuo zzfuoVar) {
        this.zzc = new zzbk();
        this.zzd = new zzbj();
        this.zze = new HashMap();
        this.zzg = zzbl.zza;
        this.zzi = -1L;
    }
}
