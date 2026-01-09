package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzta {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zza(android.media.MediaCodecInfo.VideoCapabilities r2, int r3, int r4, double r5) {
        /*
            java.util.List r2 = com.google.android.gms.internal.ads.h3.a(r2)
            r0 = 0
            if (r2 == 0) goto L53
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Le
            goto L53
        Le:
            int r5 = (int) r5
            com.google.android.gms.internal.ads.j3.a()
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r3 = com.google.android.gms.internal.ads.i3.a(r3, r4, r5)
            int r2 = zzc(r2, r3)
            r3 = 1
            if (r2 != r3) goto L52
            java.lang.Boolean r4 = com.google.android.gms.internal.ads.zztb.zzb()
            if (r4 != 0) goto L52
            int r4 = com.google.android.gms.internal.ads.zzeu.zza
            r5 = 35
            if (r4 < r5) goto L2b
        L29:
            r3 = r0
            goto L40
        L2b:
            int r4 = zzb(r0)
            int r5 = zzb(r3)
            if (r4 != 0) goto L36
            goto L40
        L36:
            r6 = 2
            if (r5 != 0) goto L3c
            if (r4 == r6) goto L29
            goto L40
        L3c:
            if (r4 != r6) goto L40
            if (r5 == r6) goto L29
        L40:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.android.gms.internal.ads.zztb.zzc(r3)
            java.lang.Boolean r3 = com.google.android.gms.internal.ads.zztb.zzb()
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L52
            return r0
        L52:
            return r2
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzta.zza(android.media.MediaCodecInfo$VideoCapabilities, int, int, double):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        r2 = r2.getSupportedPerformancePoints();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int zzb(boolean r4) {
        /*
            r0 = 0
            com.google.android.gms.internal.ads.zzx r1 = new com.google.android.gms.internal.ads.zzx     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            r1.<init>()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            java.lang.String r2 = "video/avc"
            r1.zzad(r2)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            com.google.android.gms.internal.ads.zzz r1 = r1.zzaj()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            java.lang.String r2 = r1.zzo     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r2 == 0) goto L59
            com.google.android.gms.internal.ads.zzti r2 = com.google.android.gms.internal.ads.zzti.zza     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            java.util.List r4 = com.google.android.gms.internal.ads.zztt.zze(r2, r1, r4, r0)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            r1 = r0
        L1a:
            int r2 = r4.size()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r1 >= r2) goto L59
            java.lang.Object r2 = r4.get(r1)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            com.google.android.gms.internal.ads.zzsz r2 = (com.google.android.gms.internal.ads.zzsz) r2     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            android.media.MediaCodecInfo$CodecCapabilities r2 = r2.zzd     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r2 == 0) goto L56
            java.lang.Object r2 = r4.get(r1)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            com.google.android.gms.internal.ads.zzsz r2 = (com.google.android.gms.internal.ads.zzsz) r2     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            android.media.MediaCodecInfo$CodecCapabilities r2 = r2.zzd     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            android.media.MediaCodecInfo$VideoCapabilities r2 = r2.getVideoCapabilities()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r2 == 0) goto L56
            java.util.List r2 = com.google.android.gms.internal.ads.h3.a(r2)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r2 == 0) goto L56
            boolean r3 = r2.isEmpty()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            if (r3 != 0) goto L56
            com.google.android.gms.internal.ads.j3.a()     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            r4 = 720(0x2d0, float:1.009E-42)
            r1 = 60
            r3 = 1280(0x500, float:1.794E-42)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = com.google.android.gms.internal.ads.i3.a(r3, r4, r1)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            int r4 = zzc(r2, r4)     // Catch: com.google.android.gms.internal.ads.zztn -> L59
            return r4
        L56:
            int r1 = r1 + 1
            goto L1a
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzta.zzb(boolean):int");
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        boolean covers;
        for (int i10 = 0; i10 < list.size(); i10++) {
            covers = f3.a(list.get(i10)).covers(performancePoint);
            if (covers) {
                return 2;
            }
        }
        return 1;
    }
}
