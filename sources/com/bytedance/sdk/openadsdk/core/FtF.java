package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class FtF {
    private static volatile Context Ry = null;
    private static volatile vv<com.bytedance.sdk.openadsdk.LbE.Ry> tU = null;
    private static int zJ = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static volatile Application Ry;

        static {
            try {
                Object tU = tU();
                Ry = (Application) tU.getClass().getMethod("getApplication", new Class[0]).invoke(tU, new Object[0]);
                com.bytedance.sdk.component.utils.AC.Ry("MyApplication", "application get success");
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("MyApplication", "application get failed", th2);
            }
        }

        public static Application Ry() {
            return Ry;
        }

        private static Object tU() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th2);
                return null;
            }
        }
    }

    public static com.bytedance.sdk.openadsdk.core.settings.KN LbE() {
        return com.bytedance.sdk.openadsdk.core.settings.pjf.vIB();
    }

    public static com.bytedance.sdk.openadsdk.fzd.zJ.tU QlQ() {
        if (!com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            return com.bytedance.sdk.openadsdk.fzd.zJ.zJ.Ry();
        }
        return com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry();
    }

    public static Context Ry() {
        if (Ry == null) {
            tU(null);
        }
        return Ry;
    }

    public static void tU(Context context) {
        if (Ry == null) {
            synchronized (FtF.class) {
                if (Ry == null) {
                    if (context != null) {
                        Ry = context;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            Ry = applicationContext;
                        }
                        return;
                    }
                    try {
                        Application Ry2 = Ry.Ry();
                        if (Ry2 != null) {
                            Ry = Ry2;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static vv<com.bytedance.sdk.openadsdk.LbE.Ry> zJ() {
        if (tU == null) {
            synchronized (FtF.class) {
                if (tU == null) {
                    tU = new ri(Ry);
                }
            }
        }
        return tU;
    }

    public static Context Ry(Context context) {
        if (context == null) {
            context = Ry();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int tU() {
        Context Ry2;
        if (zJ < 0 && (Ry2 = Ry()) != null) {
            zJ = ViewConfiguration.get(Ry2).getScaledTouchSlop();
        }
        return zJ;
    }
}
