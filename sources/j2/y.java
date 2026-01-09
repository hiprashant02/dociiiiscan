package j2;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: WakeLocks.kt */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    private static final String f46922a;

    static {
        String i10 = androidx.work.n.i("WakeLocks");
        kotlin.jvm.internal.r.f(i10, "tagWithPrefix(\"WakeLocks\")");
        f46922a = i10;
    }

    public static final void a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        z zVar = z.f46923a;
        synchronized (zVar) {
            linkedHashMap.putAll(zVar.a());
            xj.e0 e0Var = xj.e0.f54843a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            boolean z10 = false;
            if (wakeLock != null && wakeLock.isHeld()) {
                z10 = true;
            }
            if (z10) {
                androidx.work.n.e().k(f46922a, "WakeLock held for " + str);
            }
        }
    }

    public static final PowerManager.WakeLock b(Context context, String tag) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        z zVar = z.f46923a;
        synchronized (zVar) {
            zVar.a().put(wakeLock, str);
        }
        kotlin.jvm.internal.r.f(wakeLock, "wakeLock");
        return wakeLock;
    }
}
