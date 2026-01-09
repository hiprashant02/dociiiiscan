package io.grpc;

import io.grpc.Context;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThreadLocalContextStorage.java */
/* loaded from: classes5.dex */
public final class z0 extends Context.c {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f46600a = Logger.getLogger(z0.class.getName());

    /* renamed from: b  reason: collision with root package name */
    static final ThreadLocal<Context> f46601b = new ThreadLocal<>();

    @Override // io.grpc.Context.c
    public Context b() {
        Context context = f46601b.get();
        if (context == null) {
            return Context.f45201c;
        }
        return context;
    }

    @Override // io.grpc.Context.c
    public void c(Context context, Context context2) {
        if (b() != context) {
            f46600a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (context2 != Context.f45201c) {
            f46601b.set(context2);
        } else {
            f46601b.set(null);
        }
    }

    @Override // io.grpc.Context.c
    public Context d(Context context) {
        Context b10 = b();
        f46601b.set(context);
        return b10;
    }
}
