package com.apm.insight.runtime;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;
/* compiled from: ProcessTrack.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static File f9256a;

    /* compiled from: ProcessTrack.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9257a;

        /* renamed from: b  reason: collision with root package name */
        private String f9258b;

        /* renamed from: c  reason: collision with root package name */
        private long f9259c;

        a(String str) {
            String[] split = str.split("\\s+");
            if (split.length == 3) {
                this.f9258b = split[0];
                this.f9257a = split[1];
                try {
                    this.f9259c = Long.parseLong(split[2]);
                    return;
                } catch (Throwable th2) {
                    com.apm.insight.c.a();
                    k.a(new RuntimeException("err ProcessTrack line:".concat(str), th2), "NPTH_CATCH");
                    return;
                }
            }
            com.apm.insight.c.a();
            k.a(new RuntimeException("err ProcessTrack line:".concat(str)), "NPTH_CATCH");
        }
    }

    public static File a(long j10) {
        String j11 = com.apm.insight.l.j.j(com.apm.insight.e.g());
        return new File(j11, "apminsight/ProcessTrack/" + ((j10 - (j10 % com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS)) / com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS));
    }

    public static HashMap<String, a> a(long j10, String str) {
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/ProcessTrack/" + ((j10 - (j10 % com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS)) / com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS));
        String[] list = file.list();
        HashMap<String, a> hashMap = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray a10 = com.apm.insight.l.f.a(file2, length > 1048576 ? length - 524288 : 0L);
                    int length2 = a10.length() - 1;
                    while (true) {
                        if (length2 >= 0) {
                            String optString = a10.optString(length2);
                            if (!TextUtils.isEmpty(optString) && optString.startsWith(str)) {
                                hashMap.put(str2.replace('_', ':').replace(".txt", ""), new a(optString));
                                break;
                            }
                            length2--;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {all -> 0x0078, blocks: (B:2:0x0000, B:4:0x0004, B:10:0x0051, B:7:0x0010, B:8:0x004d), top: B:13:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.String r10, java.lang.String r11) {
        /*
            java.io.File r0 = com.apm.insight.runtime.p.f9256a     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L4d
            android.content.Context r0 = com.apm.insight.e.g()     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = com.apm.insight.l.a.d(r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L10
            r0 = 0
            goto L4f
        L10:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L78
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L78
            android.content.Context r4 = com.apm.insight.e.g()     // Catch: java.lang.Throwable -> L78
            java.lang.String r4 = com.apm.insight.l.j.j(r4)     // Catch: java.lang.Throwable -> L78
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = "apminsight/ProcessTrack/"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L78
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            long r8 = r1 % r6
            long r1 = r1 - r8
            long r1 = r1 / r6
            r5.append(r1)     // Catch: java.lang.Throwable -> L78
            r1 = 47
            r5.append(r1)     // Catch: java.lang.Throwable -> L78
            r1 = 58
            r2 = 95
            java.lang.String r0 = r0.replace(r1, r2)     // Catch: java.lang.Throwable -> L78
            r5.append(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = ".txt"
            r5.append(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L78
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L78
            com.apm.insight.runtime.p.f9256a = r3     // Catch: java.lang.Throwable -> L78
        L4d:
            java.io.File r0 = com.apm.insight.runtime.p.f9256a     // Catch: java.lang.Throwable -> L78
        L4f:
            if (r0 == 0) goto L78
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r1.<init>()     // Catch: java.lang.Throwable -> L78
            r1.append(r10)     // Catch: java.lang.Throwable -> L78
            r10 = 32
            r1.append(r10)     // Catch: java.lang.Throwable -> L78
            r1.append(r11)     // Catch: java.lang.Throwable -> L78
            r1.append(r10)     // Catch: java.lang.Throwable -> L78
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L78
            r1.append(r10)     // Catch: java.lang.Throwable -> L78
            r10 = 10
            r1.append(r10)     // Catch: java.lang.Throwable -> L78
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Throwable -> L78
            r11 = 1
            com.apm.insight.l.f.a(r0, r10, r11)     // Catch: java.lang.Throwable -> L78
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.p.a(java.lang.String, java.lang.String):void");
    }
}
