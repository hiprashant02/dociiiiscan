package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaep implements zzadc {
    private static final int[] zza = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzb = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private final byte[] zze;
    private final zzaei zzf;
    private boolean zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private zzadf zzn;
    private zzaei zzo;
    private zzaei zzp;
    private zzaeb zzq;
    private long zzr;
    private boolean zzs;

    static {
        int i10 = zzeu.zza;
        zzc = "#!AMR\n".getBytes(StandardCharsets.UTF_8);
        zzd = "#!AMR-WB\n".getBytes(StandardCharsets.UTF_8);
    }

    public zzaep() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[Catch: EOFException -> 0x00b0, TryCatch #0 {EOFException -> 0x00b0, blocks: (B:5:0x0008, B:7:0x0017, B:21:0x0035, B:23:0x003e, B:22:0x003a, B:40:0x007c, B:41:0x0099, B:42:0x009a, B:43:0x00af), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[Catch: EOFException -> 0x00b0, TryCatch #0 {EOFException -> 0x00b0, blocks: (B:5:0x0008, B:7:0x0017, B:21:0x0035, B:23:0x003e, B:22:0x003a, B:40:0x007c, B:41:0x0099, B:42:0x009a, B:43:0x00af), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zza(com.google.android.gms.internal.ads.zzadd r10) {
        /*
            r9 = this;
            int r0 = r9.zzj
            r1 = 0
            r2 = -1
            r3 = 1
            if (r0 == 0) goto L8
            goto L50
        L8:
            r10.zzj()     // Catch: java.io.EOFException -> Lb0
            byte[] r0 = r9.zze     // Catch: java.io.EOFException -> Lb0
            r10.zzh(r0, r1, r3)     // Catch: java.io.EOFException -> Lb0
            r0 = r0[r1]     // Catch: java.io.EOFException -> Lb0
            r4 = r0 & 131(0x83, float:1.84E-43)
            r5 = 0
            if (r4 > 0) goto L9a
            int r0 = r0 >> 3
            boolean r4 = r9.zzg     // Catch: java.io.EOFException -> Lb0
            r0 = r0 & 15
            if (r4 == 0) goto L28
            r6 = 10
            if (r0 < r6) goto L33
            r6 = 13
            if (r0 <= r6) goto L28
            goto L33
        L28:
            if (r4 != 0) goto L75
            r6 = 12
            if (r0 < r6) goto L33
            r6 = 14
            if (r0 > r6) goto L33
            goto L75
        L33:
            if (r4 == 0) goto L3a
            int[] r4 = com.google.android.gms.internal.ads.zzaep.zzb     // Catch: java.io.EOFException -> Lb0
            r0 = r4[r0]     // Catch: java.io.EOFException -> Lb0
            goto L3e
        L3a:
            int[] r4 = com.google.android.gms.internal.ads.zzaep.zza     // Catch: java.io.EOFException -> Lb0
            r0 = r4[r0]     // Catch: java.io.EOFException -> Lb0
        L3e:
            r9.zzi = r0     // Catch: java.io.EOFException -> Lb0
            r9.zzj = r0
            int r4 = r9.zzk
            if (r4 != r2) goto L49
            r9.zzk = r0
            r4 = r0
        L49:
            if (r4 != r0) goto L50
            int r4 = r9.zzl
            int r4 = r4 + r3
            r9.zzl = r4
        L50:
            com.google.android.gms.internal.ads.zzaei r4 = r9.zzp
            int r10 = r4.zzf(r10, r0, r3)
            if (r10 != r2) goto L59
            return r2
        L59:
            int r0 = r9.zzj
            int r0 = r0 - r10
            r9.zzj = r0
            if (r0 <= 0) goto L61
            return r1
        L61:
            com.google.android.gms.internal.ads.zzaei r2 = r9.zzp
            long r3 = r9.zzh
            r5 = 1
            int r6 = r9.zzi
            r7 = 0
            r8 = 0
            r2.zzt(r3, r5, r6, r7, r8)
            long r2 = r9.zzh
            r4 = 20000(0x4e20, double:9.8813E-320)
            long r2 = r2 + r4
            r9.zzh = r2
            return r1
        L75:
            java.lang.String r10 = "WB"
            java.lang.String r1 = "NB"
            if (r3 == r4) goto L7c
            r10 = r1
        L7c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.EOFException -> Lb0
            r1.<init>()     // Catch: java.io.EOFException -> Lb0
            java.lang.String r3 = "Illegal AMR "
            r1.append(r3)     // Catch: java.io.EOFException -> Lb0
            r1.append(r10)     // Catch: java.io.EOFException -> Lb0
            java.lang.String r10 = " frame type "
            r1.append(r10)     // Catch: java.io.EOFException -> Lb0
            r1.append(r0)     // Catch: java.io.EOFException -> Lb0
            java.lang.String r10 = r1.toString()     // Catch: java.io.EOFException -> Lb0
            com.google.android.gms.internal.ads.zzaz r10 = com.google.android.gms.internal.ads.zzaz.zza(r10, r5)     // Catch: java.io.EOFException -> Lb0
            throw r10     // Catch: java.io.EOFException -> Lb0
        L9a:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.io.EOFException -> Lb0
            r10.<init>()     // Catch: java.io.EOFException -> Lb0
            java.lang.String r1 = "Invalid padding bits for frame header "
            r10.append(r1)     // Catch: java.io.EOFException -> Lb0
            r10.append(r0)     // Catch: java.io.EOFException -> Lb0
            java.lang.String r10 = r10.toString()     // Catch: java.io.EOFException -> Lb0
            com.google.android.gms.internal.ads.zzaz r10 = com.google.android.gms.internal.ads.zzaz.zza(r10, r5)     // Catch: java.io.EOFException -> Lb0
            throw r10     // Catch: java.io.EOFException -> Lb0
        Lb0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaep.zza(com.google.android.gms.internal.ads.zzadd):int");
    }

    private static boolean zzg(zzadd zzaddVar, byte[] bArr) {
        zzaddVar.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        zzaddVar.zzh(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    private final boolean zzh(zzadd zzaddVar) {
        byte[] bArr = zzc;
        if (zzg(zzaddVar, bArr)) {
            this.zzg = false;
            zzaddVar.zzk(bArr.length);
            return true;
        }
        byte[] bArr2 = zzd;
        if (!zzg(zzaddVar, bArr2)) {
            return false;
        }
        this.zzg = true;
        zzaddVar.zzk(bArr2.length);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final int zzb(zzadd zzaddVar, zzady zzadyVar) {
        String str;
        int i10;
        int i11;
        zzdc.zzb(this.zzo);
        int i12 = zzeu.zza;
        if (zzaddVar.zzf() == 0 && !zzh(zzaddVar)) {
            throw zzaz.zza("Could not find AMR header.", null);
        }
        if (!this.zzs) {
            this.zzs = true;
            boolean z10 = this.zzg;
            String str2 = "audio/amr-wb";
            if (true == z10) {
                str = "audio/amr-wb";
            } else {
                str = "audio/amr";
            }
            if (true != z10) {
                str2 = "audio/3gpp";
            }
            if (true != z10) {
                i10 = 8000;
            } else {
                i10 = 16000;
            }
            if (z10) {
                i11 = zzb[8];
            } else {
                i11 = zza[7];
            }
            zzaei zzaeiVar = this.zzo;
            zzx zzxVar = new zzx();
            zzxVar.zzE(str);
            zzxVar.zzad(str2);
            zzxVar.zzT(i11);
            zzxVar.zzB(1);
            zzxVar.zzae(i10);
            zzaeiVar.zzm(zzxVar.zzaj());
        }
        int zza2 = zza(zzaddVar);
        if (this.zzq == null) {
            zzaea zzaeaVar = new zzaea(-9223372036854775807L, 0L);
            this.zzq = zzaeaVar;
            this.zzn.zzP(zzaeaVar);
        }
        if (zza2 == -1) {
            return -1;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ List zzd() {
        return zzfww.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zze(zzadf zzadfVar) {
        this.zzn = zzadfVar;
        zzaei zzw = zzadfVar.zzw(0, 1);
        this.zzo = zzw;
        this.zzp = zzw;
        zzadfVar.zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzf(long j10, long j11) {
        this.zzh = 0L;
        this.zzi = 0;
        this.zzj = 0;
        this.zzr = j11;
        this.zzm = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final boolean zzi(zzadd zzaddVar) {
        return zzh(zzaddVar);
    }

    public zzaep(int i10) {
        this.zze = new byte[1];
        this.zzk = -1;
        zzacx zzacxVar = new zzacx();
        this.zzf = zzacxVar;
        this.zzp = zzacxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final /* synthetic */ zzadc zzc() {
        return this;
    }
}
