package io.grpc.internal;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: LogExceptionRunnable.java */
/* loaded from: classes5.dex */
public final class y0 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f46203b = Logger.getLogger(y0.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f46204a;

    public y0(Runnable runnable) {
        this.f46204a = (Runnable) com.google.common.base.o.o(runnable, "task");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f46204a.run();
        } catch (Throwable th2) {
            Logger logger = f46203b;
            Level level = Level.SEVERE;
            logger.log(level, "Exception while executing runnable " + this.f46204a, th2);
            com.google.common.base.v.f(th2);
            throw new AssertionError(th2);
        }
    }

    public String toString() {
        return "LogExceptionRunnable(" + this.f46204a + ")";
    }
}
