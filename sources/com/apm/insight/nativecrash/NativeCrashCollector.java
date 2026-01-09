package com.apm.insight.nativecrash;

import android.os.SystemClock;
import androidx.annotation.Keep;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.e;
import com.apm.insight.l.j;
import com.apm.insight.l.m;
import com.apm.insight.runtime.a.c;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.k;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NativeCrashCollector {
    public static int a() {
        return 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:22:0x006a, B:23:0x0076, B:25:0x007c, B:27:0x0092, B:29:0x0098, B:31:0x009e), top: B:36:0x006a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            return r1
        L9:
            java.lang.String r0 = "main"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L22
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            java.lang.Thread r6 = r6.getThread()
            java.lang.StackTraceElement[] r6 = r6.getStackTrace()
            java.lang.String r6 = com.apm.insight.l.m.a(r6)
            return r6
        L22:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.ThreadGroup r0 = r0.getThreadGroup()
            int r2 = r0.activeCount()
            int r3 = r2 / 2
            int r2 = r2 + r3
            java.lang.Thread[] r2 = new java.lang.Thread[r2]
            int r0 = r0.enumerate(r2)
            r3 = 0
        L3c:
            if (r3 >= r0) goto L6a
            r4 = r2[r3]
            java.lang.String r4 = r4.getName()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L67
            boolean r5 = r4.equals(r6)
            if (r5 != 0) goto L5c
            boolean r5 = r4.startsWith(r6)
            if (r5 != 0) goto L5c
            boolean r4 = r4.endsWith(r6)
            if (r4 == 0) goto L67
        L5c:
            r6 = r2[r3]
            java.lang.StackTraceElement[] r6 = r6.getStackTrace()
            java.lang.String r6 = com.apm.insight.l.m.a(r6)
            return r6
        L67:
            int r3 = r3 + 1
            goto L3c
        L6a:
            java.util.Map r0 = java.lang.Thread.getAllStackTraces()     // Catch: java.lang.Throwable -> La9
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> La9
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> La9
        L76:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> La9
            if (r2 == 0) goto Lb2
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> La9
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> La9
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> La9
            java.lang.Thread r3 = (java.lang.Thread) r3     // Catch: java.lang.Throwable -> La9
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> La9
            boolean r4 = r3.equals(r6)     // Catch: java.lang.Throwable -> La9
            if (r4 != 0) goto L9e
            boolean r4 = r3.startsWith(r6)     // Catch: java.lang.Throwable -> La9
            if (r4 != 0) goto L9e
            boolean r3 = r3.endsWith(r6)     // Catch: java.lang.Throwable -> La9
            if (r3 == 0) goto L76
        L9e:
            java.lang.Object r6 = r2.getValue()     // Catch: java.lang.Throwable -> La9
            java.lang.StackTraceElement[] r6 = (java.lang.StackTraceElement[]) r6     // Catch: java.lang.Throwable -> La9
            java.lang.String r6 = com.apm.insight.l.m.a(r6)     // Catch: java.lang.Throwable -> La9
            return r6
        La9:
            r6 = move-exception
            com.apm.insight.c.a()
            java.lang.String r0 = "NPTH_CATCH"
            com.apm.insight.runtime.k.a(r6, r0)
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.NativeCrashCollector.b(java.lang.String):java.lang.String");
    }

    @Keep
    public static void onNativeCrash(final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        com.apm.insight.a.a((Object) "[onNativeCrash] enter");
        try {
            com.apm.insight.k.b.a().b();
            final File e10 = j.e(new File(j.a(), e.f()));
            com.apm.insight.entity.a a10 = f.a().a(CrashType.NATIVE, new c.a() { // from class: com.apm.insight.nativecrash.NativeCrashCollector.1
                @Override // com.apm.insight.runtime.a.c.a
                public final com.apm.insight.entity.a a(int i10, com.apm.insight.entity.a aVar) {
                    String str2 = "true";
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                if (i10 == 4) {
                                    com.apm.insight.l.a.a(e.g(), aVar.c());
                                }
                            } else if (com.apm.insight.runtime.a.d()) {
                                aVar.a("all_thread_stacks", m.b(str));
                                aVar.a("has_all_thread_stack", "true");
                            }
                        } else {
                            JSONArray b10 = com.apm.insight.b.f.b().b();
                            long uptimeMillis = SystemClock.uptimeMillis();
                            JSONObject a11 = com.apm.insight.b.f.b().a(uptimeMillis).a();
                            JSONArray a12 = com.apm.insight.b.j.a(uptimeMillis);
                            aVar.a("history_message", (Object) b10);
                            aVar.a("current_message", a11);
                            aVar.a("pending_messages", (Object) a12);
                            aVar.a("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                            aVar.a("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.a()));
                        }
                    } else {
                        String str3 = str;
                        if (str3 != null && str3.length() != 0) {
                            aVar.a("java_data", (Object) NativeCrashCollector.b(str));
                        }
                        if (!Npth.hasCrashWhenNativeCrash()) {
                            str2 = TelemetryEventStrings.Value.FALSE;
                        }
                        aVar.a("crash_after_crash", str2);
                    }
                    return aVar;
                }

                @Override // com.apm.insight.runtime.a.c.a
                public final com.apm.insight.entity.a b(int i10, com.apm.insight.entity.a aVar) {
                    try {
                        JSONObject c10 = aVar.c();
                        if (c10.length() > 0) {
                            com.apm.insight.l.f.a(new File(e10.getAbsolutePath() + '.' + i10), c10);
                        }
                    } catch (IOException e11) {
                        com.apm.insight.c.a();
                        k.a(e11, "NPTH_CATCH");
                    }
                    if (i10 == 0) {
                        com.apm.insight.a.a.a();
                        com.apm.insight.a.a.a();
                        CrashType crashType = CrashType.LAUNCH;
                        e.f();
                    }
                    return aVar;
                }
            });
            JSONObject c10 = a10.c();
            if (c10 != null && c10.length() != 0) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j10 = currentTimeMillis2 - currentTimeMillis;
                try {
                    c10.put("java_end", currentTimeMillis2);
                    a10.b("crash_cost", String.valueOf(j10));
                    a10.a("crash_cost", String.valueOf(j10 / 1000));
                } catch (Throwable unused) {
                }
                File file = new File(e10.getAbsolutePath() + ".tmp");
                com.apm.insight.l.f.a(file, c10);
                file.renameTo(e10);
            }
        } catch (Throwable th2) {
            try {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
                try {
                    if (!com.apm.insight.runtime.m.a().d().isEmpty()) {
                        File file2 = new File(j.a(), e.f());
                        c cVar = new c(file2);
                        cVar.b(file2);
                        a(cVar.c(), cVar.a(), str);
                    }
                } catch (Throwable unused2) {
                    a("", null, str);
                }
            } finally {
                try {
                    if (!com.apm.insight.runtime.m.a().d().isEmpty()) {
                        File file3 = new File(j.a(), e.f());
                        c cVar2 = new c(file3);
                        cVar2.b(file3);
                        a(cVar2.c(), cVar2.a(), str);
                    }
                } catch (Throwable unused3) {
                    a("", null, str);
                }
            }
        }
    }

    private static void a(String str, String str2, String str3) {
        for (ICrashCallback iCrashCallback : com.apm.insight.runtime.m.a().d()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.NATIVE, str, str3, str2);
                } else {
                    iCrashCallback.onCrash(CrashType.NATIVE, str, null);
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
            }
        }
    }
}
