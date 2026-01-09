package com.bytedance.sdk.component.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class tU {
    private static Ry Ry;

    /* loaded from: classes.dex */
    public interface Ry {
        ExecutorService getAsyncStartActivityThreadPool();

        boolean isEnableAsyncStartActivity();
    }

    /* renamed from: com.bytedance.sdk.component.utils.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0213tU {
        void Ry();

        void Ry(Throwable th2);
    }

    public static void Ry(Ry ry) {
        Ry = ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zJ(Context context, Intent intent, InterfaceC0213tU interfaceC0213tU) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                if (interfaceC0213tU != null) {
                    interfaceC0213tU.Ry();
                    return true;
                }
                return true;
            } catch (Throwable th2) {
                if (interfaceC0213tU != null) {
                    interfaceC0213tU.Ry(th2);
                }
            }
        }
        return false;
    }

    public static boolean Ry(Context context, Intent intent, InterfaceC0213tU interfaceC0213tU) {
        return Ry(context, intent, interfaceC0213tU, false);
    }

    public static boolean Ry(final Context context, final Intent intent, final InterfaceC0213tU interfaceC0213tU, boolean z10) {
        Ry ry;
        ExecutorService asyncStartActivityThreadPool;
        if (z10 && (ry = Ry) != null && ry.isEnableAsyncStartActivity() && (asyncStartActivityThreadPool = Ry.getAsyncStartActivityThreadPool()) != null) {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.jC.jC("startAct") { // from class: com.bytedance.sdk.component.utils.tU.1
                @Override // java.lang.Runnable
                public void run() {
                    tU.zJ(context, intent, interfaceC0213tU);
                }
            });
            return true;
        }
        return zJ(context, intent, interfaceC0213tU);
    }

    public static Activity Ry(View view) {
        View findViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (findViewById = rootView.findViewById(16908290)) == null || (context = findViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
