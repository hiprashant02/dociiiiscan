package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
/* loaded from: classes4.dex */
public class fb extends Handler {

    /* renamed from: b  reason: collision with root package name */
    private static final String f24340b = "DownloadHandler";

    /* renamed from: a  reason: collision with root package name */
    qo f24341a;

    public fb(Looper looper) {
        super(looper);
    }

    public void a() {
        this.f24341a = null;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        qo qoVar = this.f24341a;
        if (qoVar == null) {
            Logger.i(f24340b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i10 = message.what;
            if (i10 != 1016) {
                this.f24341a.a((oh) message.obj, new gh(i10, nv.a(i10)));
                return;
            }
            qoVar.a((oh) message.obj);
        } catch (Throwable th2) {
            o9.d().a(th2);
            Logger.i(f24340b, "handleMessage | Got exception: " + th2.getMessage());
            IronLog.INTERNAL.error(th2.toString());
        }
    }

    public void a(qo qoVar) {
        if (qoVar == null) {
            throw new IllegalArgumentException();
        }
        this.f24341a = qoVar;
    }
}
