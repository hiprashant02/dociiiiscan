package com.bytedance.sdk.openadsdk.eJ;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ implements LbE {
    Handler Ry = null;
    private LbE tU;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QlQ(LbE lbE) {
        this.tU = lbE;
    }

    private Context jC() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object invoke = method.invoke(null, new Object[0]);
            return (Application) invoke.getClass().getMethod("getApplication", new Class[0]).invoke(invoke, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public Map<String, String> ISU() {
        LbE lbE = this.tU;
        if (lbE != null && lbE.ISU() != null) {
            return this.tU.ISU();
        }
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public JSONObject KN() {
        LbE lbE = this.tU;
        if (lbE != null) {
            return lbE.KN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public Handler LbE() {
        LbE lbE = this.tU;
        if (lbE != null && lbE.ISU() != null) {
            return this.tU.LbE();
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.Ry = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public String QlQ() {
        LbE lbE = this.tU;
        if (lbE != null) {
            return lbE.QlQ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public ExecutorService Ry() {
        LbE lbE = this.tU;
        if (lbE != null && lbE.Ry() != null) {
            return this.tU.Ry();
        }
        return Executors.newCachedThreadPool();
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public Context tU() {
        LbE lbE = this.tU;
        if (lbE != null && lbE.tU() != null) {
            return this.tU.tU();
        }
        return jC();
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public String zJ() {
        LbE lbE = this.tU;
        if (lbE != null && !TextUtils.isEmpty(lbE.zJ())) {
            return this.tU.zJ();
        }
        return "null";
    }

    @Override // com.bytedance.sdk.openadsdk.eJ.LbE
    public JSONObject Ry(JSONObject jSONObject) {
        LbE lbE = this.tU;
        return lbE != null ? lbE.Ry(jSONObject) : jSONObject;
    }
}
