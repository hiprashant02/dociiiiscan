package com.ironsource.mediationsdk.logger;

import com.ironsource.ll;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public class IronSourceLoggerManager extends IronSourceLogger implements LogListener {

    /* renamed from: d  reason: collision with root package name */
    private static IronSourceLoggerManager f25763d;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<IronSourceLogger> f25764c;

    private IronSourceLoggerManager(String str) {
        super(str);
        this.f25764c = new ArrayList<>();
        c();
    }

    private IronSourceLogger a(String str) {
        Iterator<IronSourceLogger> it2 = this.f25764c.iterator();
        while (it2.hasNext()) {
            IronSourceLogger next = it2.next();
            if (next.b().equals(str)) {
                return next;
            }
        }
        return null;
    }

    private void c() {
        this.f25764c.add(new a(0));
    }

    public static synchronized IronSourceLoggerManager getLogger() {
        IronSourceLoggerManager ironSourceLoggerManager;
        synchronized (IronSourceLoggerManager.class) {
            if (f25763d == null) {
                f25763d = new IronSourceLoggerManager(IronSourceLoggerManager.class.getSimpleName());
            }
            ironSourceLoggerManager = f25763d;
        }
        return ironSourceLoggerManager;
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.f25764c.add(ironSourceLogger);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    @Deprecated(forRemoval = true, since = "8.3.0")
    public synchronized void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        if (a(i10)) {
            return;
        }
        a(ironSourceTag, str, i10);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public synchronized void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th2) {
        if (th2 == null) {
            Iterator<IronSourceLogger> it2 = this.f25764c.iterator();
            while (it2.hasNext()) {
                it2.next().log(ironSourceTag, str, 3);
            }
        } else {
            Iterator<IronSourceLogger> it3 = this.f25764c.iterator();
            while (it3.hasNext()) {
                it3.next().logException(ironSourceTag, str, th2);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.logger.LogListener
    public synchronized void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        log(ironSourceTag, str, i10);
    }

    public void setLoggerDebugLevel(String str, int i10) {
        if (str == null) {
            return;
        }
        IronSourceLogger a10 = a(str);
        if (a10 != null) {
            if (i10 >= 0 && i10 <= 3) {
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                log(ironSourceTag, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i10 + ")", 0);
                a10.setDebugLevel(i10);
                return;
            }
            this.f25764c.remove(a10);
            return;
        }
        IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.NATIVE;
        log(ironSourceTag2, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i10 + ")", 0);
    }

    private IronSourceLoggerManager(String str, int i10) {
        super(str, i10);
        this.f25764c = new ArrayList<>();
        c();
    }

    public static synchronized IronSourceLoggerManager getLogger(int i10) {
        IronSourceLoggerManager ironSourceLoggerManager;
        synchronized (IronSourceLoggerManager.class) {
            IronSourceLoggerManager ironSourceLoggerManager2 = f25763d;
            if (ironSourceLoggerManager2 == null) {
                f25763d = new IronSourceLoggerManager(IronSourceLoggerManager.class.getSimpleName());
            } else {
                ironSourceLoggerManager2.f25759a = i10;
            }
            ironSourceLoggerManager = f25763d;
        }
        return ironSourceLoggerManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(IronSourceLogger.IronSourceTag ironSourceTag, ll llVar) {
        if (a(llVar.a())) {
            return;
        }
        a(ironSourceTag, llVar.c(), llVar.a());
    }

    private void a(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        Iterator<IronSourceLogger> it2 = this.f25764c.iterator();
        while (it2.hasNext()) {
            IronSourceLogger next = it2.next();
            if (next.a() <= i10) {
                next.log(ironSourceTag, str, i10);
            }
        }
    }

    private boolean a(int i10) {
        return i10 < this.f25759a;
    }
}
