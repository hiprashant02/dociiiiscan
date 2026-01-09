package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import xj.e0;
/* compiled from: ThreadUtil.kt */
/* loaded from: classes5.dex */
public final class w {
    public static final w INSTANCE = new w();
    private static final Handler UI_HANDLER = new Handler(Looper.getMainLooper());
    private static Executor uiExecutor;

    private w() {
    }

    /* renamed from: runOnUiThread$lambda-0 */
    public static final void m102runOnUiThread$lambda0(jk.a tmp0) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* renamed from: runOnUiThread$lambda-1 */
    public static final void m103runOnUiThread$lambda1(jk.a tmp0) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final Executor getUiExecutor$vungle_ads_release() {
        return uiExecutor;
    }

    public final boolean isMainThread() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }

    public final void runOnUiThread(jk.a<e0> block) {
        kotlin.jvm.internal.r.g(block, "block");
        if (isMainThread()) {
            block.invoke();
            return;
        }
        Executor executor = uiExecutor;
        if (executor != null) {
            if (executor != null) {
                executor.execute(new u(block));
                return;
            }
            return;
        }
        UI_HANDLER.post(new v(block));
    }

    public final void setUiExecutor$vungle_ads_release(Executor executor) {
        uiExecutor = executor;
    }

    public static /* synthetic */ void getUiExecutor$vungle_ads_release$annotations() {
    }
}
