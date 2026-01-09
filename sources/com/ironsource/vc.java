package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class vc extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, qo> f28068a;

    public vc(Looper looper) {
        super(looper);
        this.f28068a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, qo qoVar) {
        if (str == null || qoVar == null) {
            return;
        }
        this.f28068a.put(str, qoVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            oh ohVar = (oh) message.obj;
            String path = ohVar.getPath();
            qo qoVar = this.f28068a.get(path);
            if (qoVar == null) {
                return;
            }
            if (a(message.what)) {
                qoVar.a(ohVar);
            } else {
                int i10 = message.what;
                qoVar.a(ohVar, new gh(i10, nv.a(i10)));
            }
            this.f28068a.remove(path);
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.INTERNAL.error(th2.toString());
        }
    }

    private boolean a(int i10) {
        return i10 == 1016 || i10 == 1015;
    }
}
