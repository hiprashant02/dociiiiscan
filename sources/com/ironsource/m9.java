package com.ironsource;

import java.lang.Thread;
/* loaded from: classes4.dex */
public class m9 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f25329a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m9(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f25329a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        n9 n9Var = new n9(th2);
        if (n9Var.d()) {
            String b10 = n9Var.b();
            new lc(b10, "" + System.currentTimeMillis(), "Crash").a();
        }
        this.f25329a.uncaughtException(thread, th2);
    }
}
