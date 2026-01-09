package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import dh.a;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class iy implements Thread.UncaughtExceptionHandler {
    public static volatile boolean Ry;
    private final Thread.UncaughtExceptionHandler tU = Thread.getDefaultUncaughtExceptionHandler();
    private String zJ;

    private iy() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        tU();
    }

    public static iy Ry() {
        return new iy();
    }

    private void tU() {
        Context Ry2 = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        if (Ry2 == null) {
            return;
        }
        try {
            File file = new File(Ry2.getFilesDir(), "TTCache");
            file.mkdirs();
            this.zJ = file.getPath();
        } catch (Throwable unused) {
        }
    }

    private void zJ() {
        try {
            Method Ry2 = com.bytedance.sdk.component.utils.pIU.Ry("com.bytedance.sdk.openadsdk.TTC2Proxy", a.f41463a, Context.class);
            if (Ry2 != null) {
                Ry2.invoke(null, com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }
        } catch (Throwable unused) {
        }
        try {
            Method Ry3 = com.bytedance.sdk.component.utils.pIU.Ry("com.bytedance.sdk.openadsdk.TTC3Proxy", a.f41463a, Context.class);
            if (Ry3 != null) {
                Ry3.invoke(null, com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.Ry.tU.tU.tU();
        } catch (Throwable unused4) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        Ry = true;
        boolean z10 = false;
        com.bytedance.sdk.component.jC.KN.Ry(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                z10 = stringWriter2.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (z10) {
            Ry(thread, th2);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.tU;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(java.lang.Thread r17, java.lang.Throwable r18) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.iy.Ry(java.lang.Thread, java.lang.Throwable):void");
    }
}
