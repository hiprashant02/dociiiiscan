package j2;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.WorkManager;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
/* compiled from: ProcessUtils.kt */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private static final String f46908a;

    static {
        String i10 = androidx.work.n.i("ProcessUtils");
        kotlin.jvm.internal.r.f(i10, "tagWithPrefix(\"ProcessUtils\")");
        f46908a = i10;
    }

    private static final String a(Context context) {
        Object obj;
        boolean z10;
        if (Build.VERSION.SDK_INT >= 28) {
            return b.f46850a.a();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, WorkManager.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            kotlin.jvm.internal.r.d(invoke);
            if (invoke instanceof String) {
                return (String) invoke;
            }
        } catch (Throwable th2) {
            androidx.work.n.e().b(f46908a, "Unable to check ActivityThread for processName", th2);
        }
        int myPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        Iterator<T> it2 = runningAppProcesses.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((ActivityManager.RunningAppProcessInfo) obj).pid == myPid) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
        if (runningAppProcessInfo == null) {
            return null;
        }
        return runningAppProcessInfo.processName;
    }

    public static final boolean b(Context context, androidx.work.b configuration) {
        boolean z10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(configuration, "configuration");
        String a10 = a(context);
        String c10 = configuration.c();
        if (c10 != null && c10.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return kotlin.jvm.internal.r.b(a10, configuration.c());
        }
        return kotlin.jvm.internal.r.b(a10, context.getApplicationInfo().processName);
    }
}
