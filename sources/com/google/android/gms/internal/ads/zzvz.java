package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzvz implements zzzn, zzun {
    final /* synthetic */ zzwe zza;
    private final Uri zzc;
    private final zzhd zzd;
    private final zzvt zze;
    private final zzadf zzf;
    private final zzdj zzg;
    private volatile boolean zzi;
    private long zzk;
    private zzaei zzm;
    private boolean zzn;
    private final zzady zzh = new zzady();
    private boolean zzj = true;
    private final long zzb = zzup.zza();
    private zzgj zzl = zzi(0);

    public zzvz(zzwe zzweVar, Uri uri, zzge zzgeVar, zzvt zzvtVar, zzadf zzadfVar, zzdj zzdjVar) {
        this.zza = zzweVar;
        this.zzc = uri;
        this.zzd = new zzhd(zzgeVar);
        this.zze = zzvtVar;
        this.zzf = zzadfVar;
        this.zzg = zzdjVar;
    }

    public static /* bridge */ /* synthetic */ void zzf(zzvz zzvzVar, long j10, long j11) {
        zzvzVar.zzh.zza = j10;
        zzvzVar.zzk = j11;
        zzvzVar.zzj = true;
        zzvzVar.zzn = false;
    }

    private final zzgj zzi(long j10) {
        Map map;
        zzgh zzghVar = new zzgh();
        zzghVar.zzd(this.zzc);
        zzghVar.zzc(j10);
        zzghVar.zza(6);
        map = zzwe.zzb;
        zzghVar.zzb(map);
        return zzghVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzun
    public final void zza(zzek zzekVar) {
        long zzS;
        long max;
        if (this.zzn) {
            zzS = this.zza.zzS(true);
            max = Math.max(zzS, this.zzk);
        } else {
            max = this.zzk;
        }
        int zza = zzekVar.zza();
        zzaei zzaeiVar = this.zzm;
        zzaeiVar.getClass();
        zzaeiVar.zzr(zzekVar, zza);
        zzaeiVar.zzt(max, 1, zza, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x009c A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00b2 A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00c8 A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00de A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00fa A[Catch: all -> 0x01f2, TRY_LEAVE, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0130 A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0144 A[Catch: all -> 0x01f2, TryCatch #2 {all -> 0x01f2, blocks: (B:151:0x000b, B:161:0x003c, B:162:0x0041, B:165:0x0055, B:166:0x005b, B:175:0x0091, B:177:0x009c, B:179:0x00a8, B:181:0x00b2, B:183:0x00be, B:185:0x00c8, B:187:0x00d4, B:189:0x00de, B:191:0x00f0, B:193:0x00fa, B:194:0x0100, B:203:0x0130, B:204:0x0137, B:206:0x0144, B:208:0x014c, B:210:0x0167, B:197:0x010a, B:200:0x011e, B:170:0x0067, B:173:0x007d), top: B:266:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0182 A[Catch: all -> 0x01ef, TryCatch #7 {all -> 0x01ef, blocks: (B:212:0x0179, B:214:0x0182, B:215:0x0185, B:217:0x0189), top: B:276:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0189 A[Catch: all -> 0x01ef, TRY_LEAVE, TryCatch #7 {all -> 0x01ef, blocks: (B:212:0x0179, B:214:0x0182, B:215:0x0185, B:217:0x0189), top: B:276:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01d1 A[EDGE_INSN: B:284:0x01d1->B:237:0x01d1 ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzzn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvz.zzh():void");
    }
}
