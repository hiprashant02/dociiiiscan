package com.ironsource;
/* loaded from: classes4.dex */
public abstract class ir implements Runnable {
    public abstract void a();

    public void a(Throwable t10) {
        kotlin.jvm.internal.r.g(t10, "t");
        wt.a(t10);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Throwable th2) {
            o9.d().a(th2);
            try {
                a(th2);
            } catch (Throwable th3) {
                o9.d().a(th3);
            }
        }
    }
}
