package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.pjf.tU;
import com.bytedance.sdk.openadsdk.pjf.tU.Ry;
import java.lang.reflect.Method;
import java.util.List;
/* loaded from: classes.dex */
public class BusMonitorDependWrapper implements tU {
    private tU Ry;
    private Handler tU;

    public BusMonitorDependWrapper(tU tUVar) {
        this.Ry = tUVar;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object invoke = method.invoke(null, new Object[0]);
            return (Application) invoke.getClass().getMethod("getApplication", new Class[0]).invoke(invoke, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public Context getContext() {
        tU tUVar = this.Ry;
        if (tUVar != null && tUVar.getContext() != null) {
            return this.Ry.getContext();
        }
        return getReflectContext();
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public Handler getHandler() {
        tU tUVar = this.Ry;
        if (tUVar != null && tUVar.getHandler() != null) {
            return this.Ry.getHandler();
        }
        if (this.tU == null) {
            HandlerThread handlerThread = new HandlerThread("pag_monitor");
            handlerThread.start();
            this.tU = new Handler(handlerThread.getLooper());
        }
        return this.tU;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public int getOnceLogCount() {
        tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public int getOnceLogInterval() {
        tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        tU tUVar = this.Ry;
        if (tUVar == null || (uploadIntervalTime = tUVar.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public boolean isMonitorOpen() {
        tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.pjf.tU
    public void onMonitorUpload(List<Ry> list) {
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.onMonitorUpload(list);
        }
    }
}
