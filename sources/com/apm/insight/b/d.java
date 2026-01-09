package com.apm.insight.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.b.h;
import com.apm.insight.l.m;
import com.apm.insight.runtime.k;
import com.inmobi.commons.core.configs.TelemetryConfig;
import org.json.JSONObject;
/* compiled from: ANRUtils.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static String f8788a = null;

    /* renamed from: b  reason: collision with root package name */
    private static long f8789b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f8790c = false;

    /* renamed from: d  reason: collision with root package name */
    private static FileObserver f8791d;

    /* renamed from: e  reason: collision with root package name */
    private static ActivityManager.ProcessErrorStateInfo f8792e;

    public static boolean b() {
        return f8790c;
    }

    public static void c() {
        f8792e = null;
    }

    public static void a(final String str, final h.a aVar) {
        FileObserver fileObserver = f8791d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        FileObserver fileObserver2 = new FileObserver(str) { // from class: com.apm.insight.b.d.1
            @Override // android.os.FileObserver
            public final void onEvent(int i10, String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        String unused = d.f8788a = aVar.a();
                    } catch (Throwable th2) {
                        com.apm.insight.c.a();
                        k.a(th2, "NPTH_CATCH");
                    }
                }
            }
        };
        f8791d = fileObserver2;
        fileObserver2.startWatching();
    }

    public static JSONObject a() {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", m.a(stackTrace));
            return jSONObject;
        } catch (Throwable th2) {
            com.apm.insight.c.a();
            k.a(th2, "NPTH_CATCH");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context) {
        if (SystemClock.uptimeMillis() - f8789b < TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo b10 = com.apm.insight.l.a.b(context);
            if (b10 != null && Process.myPid() == b10.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = f8792e;
                if (processErrorStateInfo != null) {
                    if (String.valueOf(processErrorStateInfo.condition).equals(String.valueOf(b10.condition)) && String.valueOf(processErrorStateInfo.processName).equals(String.valueOf(b10.processName)) && String.valueOf(processErrorStateInfo.pid).equals(String.valueOf(b10.pid)) && String.valueOf(processErrorStateInfo.uid).equals(String.valueOf(b10.uid)) && String.valueOf(processErrorStateInfo.tag).equals(String.valueOf(b10.tag)) && String.valueOf(processErrorStateInfo.shortMsg).equals(String.valueOf(b10.shortMsg)) && String.valueOf(processErrorStateInfo.longMsg).equals(String.valueOf(b10.longMsg))) {
                        return null;
                    }
                }
                f8792e = b10;
                f8788a = null;
                f8789b = SystemClock.uptimeMillis();
                f8790c = false;
                if (com.apm.insight.e.t()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("|------------- processErrorStateInfo--------------|\n");
                    sb2.append("condition: " + b10.condition + "\n");
                    sb2.append("processName: " + b10.processName + "\n");
                    sb2.append("pid: " + b10.pid + "\n");
                    sb2.append("uid: " + b10.uid + "\n");
                    sb2.append("tag: " + b10.tag + "\n");
                    sb2.append("shortMsg : " + b10.shortMsg + "\n");
                    sb2.append("longMsg : " + b10.longMsg + "\n");
                    sb2.append("-----------------------end----------------------------");
                    return sb2.toString();
                }
                return "|------------- processErrorStateInfo--------------|\ndisable anr info\n\"-----------------------end----------------------------\"";
            }
        } catch (Throwable unused) {
        }
        String str = f8788a;
        if (str != null) {
            f8790c = true;
            f8788a = null;
            f8789b = SystemClock.uptimeMillis();
            return str;
        }
        return null;
    }
}
