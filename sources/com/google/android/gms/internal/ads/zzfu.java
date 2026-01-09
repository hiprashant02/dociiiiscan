package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.List;
import java.util.PriorityQueue;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfu {
    private final zzft zza;
    private final ArrayDeque zzb = new ArrayDeque();
    private final ArrayDeque zzc = new ArrayDeque();
    private final PriorityQueue zzd = new PriorityQueue();
    private int zze = -1;
    private zzfs zzf;

    public zzfu(zzft zzftVar) {
        this.zza = zzftVar;
    }

    private final void zzf(int i10) {
        List list;
        while (true) {
            PriorityQueue priorityQueue = this.zzd;
            if (priorityQueue.size() > i10) {
                zzfs zzfsVar = (zzfs) priorityQueue.poll();
                int i11 = zzeu.zza;
                int i12 = 0;
                while (true) {
                    list = zzfsVar.zza;
                    if (i12 >= list.size()) {
                        break;
                    }
                    this.zza.zza(zzfsVar.zzb, (zzek) list.get(i12));
                    this.zzb.push((zzek) list.get(i12));
                    i12++;
                }
                list.clear();
                zzfs zzfsVar2 = this.zzf;
                if (zzfsVar2 != null && zzfsVar2.zzb == zzfsVar.zzb) {
                    this.zzf = null;
                }
                this.zzc.push(zzfsVar);
            } else {
                return;
            }
        }
    }

    public final int zza() {
        return this.zze;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r7 < ((com.google.android.gms.internal.ads.zzfs) r0.peek()).zzb) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzb(long r7, com.google.android.gms.internal.ads.zzek r9) {
        /*
            r6 = this;
            int r0 = r6.zze
            if (r0 == 0) goto L9f
            r1 = -1
            if (r0 == r1) goto L21
            java.util.PriorityQueue r0 = r6.zzd
            int r2 = r0.size()
            int r3 = r6.zze
            if (r2 < r3) goto L21
            java.lang.Object r0 = r0.peek()
            com.google.android.gms.internal.ads.zzfs r0 = (com.google.android.gms.internal.ads.zzfs) r0
            int r2 = com.google.android.gms.internal.ads.zzeu.zza
            long r2 = r0.zzb
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 >= 0) goto L21
            goto L9f
        L21:
            java.util.ArrayDeque r0 = r6.zzb
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L2f
            com.google.android.gms.internal.ads.zzek r0 = new com.google.android.gms.internal.ads.zzek
            r0.<init>()
            goto L35
        L2f:
            java.lang.Object r0 = r0.pop()
            com.google.android.gms.internal.ads.zzek r0 = (com.google.android.gms.internal.ads.zzek) r0
        L35:
            int r2 = r9.zza()
            r0.zzI(r2)
            byte[] r2 = r9.zzN()
            int r9 = r9.zzc()
            byte[] r3 = r0.zzN()
            int r4 = r0.zza()
            r5 = 0
            java.lang.System.arraycopy(r2, r9, r3, r5, r4)
            com.google.android.gms.internal.ads.zzfs r9 = r6.zzf
            if (r9 == 0) goto L61
            long r2 = r9.zzb
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L5b
            goto L61
        L5b:
            java.util.List r7 = r9.zza
            r7.add(r0)
            return
        L61:
            java.util.ArrayDeque r9 = r6.zzc
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L6f
            com.google.android.gms.internal.ads.zzfs r9 = new com.google.android.gms.internal.ads.zzfs
            r9.<init>()
            goto L75
        L6f:
            java.lang.Object r9 = r9.pop()
            com.google.android.gms.internal.ads.zzfs r9 = (com.google.android.gms.internal.ads.zzfs) r9
        L75:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L7f
            r5 = 1
        L7f:
            com.google.android.gms.internal.ads.zzdc.zzd(r5)
            java.util.List r2 = r9.zza
            boolean r3 = r2.isEmpty()
            com.google.android.gms.internal.ads.zzdc.zzf(r3)
            r9.zzb = r7
            r2.add(r0)
            java.util.PriorityQueue r7 = r6.zzd
            r7.add(r9)
            r6.zzf = r9
            int r7 = r6.zze
            if (r7 == r1) goto L9e
            r6.zzf(r7)
        L9e:
            return
        L9f:
            com.google.android.gms.internal.ads.zzft r0 = r6.zza
            r0.zza(r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfu.zzb(long, com.google.android.gms.internal.ads.zzek):void");
    }

    public final void zzc() {
        this.zzd.clear();
    }

    public final void zzd() {
        zzf(0);
    }

    public final void zze(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdc.zzf(z10);
        this.zze = i10;
        zzf(i10);
    }
}
