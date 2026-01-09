package com.ironsource;

import android.util.Log;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class js {

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24968a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f24969b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f24970c;

        a(String str, boolean z10, int i10) {
            this.f24968a = str;
            this.f24969b = z10;
            this.f24970c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            js.c(this.f24968a, this.f24969b, this.f24970c);
        }
    }

    public static void b(String str, boolean z10, int i10) {
        Thread thread = new Thread(new a(str, z10, i10), "callAsyncRequestURL");
        thread.setUncaughtExceptionHandler(new com.ironsource.mediationsdk.logger.d());
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, boolean z10, int i10) {
        try {
            new JSONObject(HttpFunctions.getStringFromURL(ServerURL.getRequestURL(str, z10, i10)));
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NETWORK;
            logger.log(ironSourceTag, "callRequestURL(reqUrl:" + str + ", hit:" + z10 + ")", 1);
        } catch (Throwable th2) {
            o9.d().a(th2);
            StringBuilder sb2 = new StringBuilder("callRequestURL(reqUrl:");
            if (str == null) {
                str = "null";
            }
            sb2.append(str);
            sb2.append(", hit:");
            sb2.append(z10);
            sb2.append(")");
            IronSourceLoggerManager logger2 = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.NETWORK;
            logger2.log(ironSourceTag2, sb2.toString() + ", e:" + Log.getStackTraceString(th2), 0);
        }
    }
}
