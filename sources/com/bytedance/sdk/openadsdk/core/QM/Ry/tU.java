package com.bytedance.sdk.openadsdk.core.QM.Ry;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.b9;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static volatile tU Ry;
    private final ArrayList<String> tU = new ArrayList<>();
    private final AtomicBoolean zJ = new AtomicBoolean(false);
    private long LbE = System.currentTimeMillis();
    private long QlQ = 0;
    private long KN = 0;
    private String ISU = "";
    private String jC = "";
    private String QM = "";
    private boolean BOt = false;
    private boolean jOT = false;

    public static tU Ry(Application application) {
        if (Ry == null) {
            synchronized (tU.class) {
                if (Ry == null) {
                    tU tUVar = new tU();
                    Ry = tUVar;
                    tUVar.BOt = Ry((Context) application);
                    Ry.jOT = Ry(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                    Ry.Ry();
                }
            }
        }
        return Ry;
    }

    public void tU(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.tU.contains(localClassName)) {
            this.tU.remove(localClassName);
        }
        if (this.tU.size() == 0) {
            this.LbE = System.currentTimeMillis();
            this.zJ.set(true);
            this.jC = localClassName;
        }
    }

    private static int Ry(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static boolean Ry(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    public void Ry(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.tU.size() == 0) {
            this.ISU = localClassName;
            this.QlQ = System.currentTimeMillis();
            this.KN = System.currentTimeMillis() - this.LbE;
            this.zJ.set(false);
        }
        if (!this.tU.contains(localClassName)) {
            this.tU.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.QM = localClassName;
    }

    private void Ry() {
        int size;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(invoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField(b9.h.f23623h0);
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i10 = 0; i10 < size; i10++) {
                    Object valueAt = arrayMap.valueAt(i10);
                    if (!((Boolean) declaredField2.get(valueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(valueAt)).getLocalClassName();
                        if (!this.tU.contains(localClassName)) {
                            this.tU.add(localClassName);
                        }
                    }
                }
                this.zJ.set(this.tU.size() <= 0);
            }
        } catch (Throwable unused) {
        }
    }

    public String Ry(String str, long j10, int i10) {
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = currentTimeMillis - this.QlQ;
        long j12 = currentTimeMillis - j10;
        int i11 = j12 < 500 ? 1 : 0;
        if (this.zJ.get() && this.jOT) {
            i11 |= 2;
        }
        if (!this.zJ.get() && this.KN >= TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL && j11 < 1000) {
            i11 = this.jC.equals(this.QM) ? i11 | 4 : i11 | 8;
        }
        try {
            str2 = new JSONObject().put("rst", i11).put("adtag", str).put("bakdur", this.KN).put("rit", i10).put("poptime", j11).put("unlocktime", j12).put("bakground", this.zJ).put("alert", this.jOT).put("sys", this.BOt).put("actsize", this.tU.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.tU.zJ()).toString();
        } catch (JSONException unused) {
            str2 = "";
        }
        this.ISU = "";
        this.KN = 0L;
        this.QlQ = 0L;
        this.LbE = System.currentTimeMillis();
        return str2;
    }
}
