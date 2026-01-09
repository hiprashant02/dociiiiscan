package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicsStore.java */
/* loaded from: classes2.dex */
public final class y0 {

    /* renamed from: d  reason: collision with root package name */
    private static WeakReference<y0> f19660d;

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f19661a;

    /* renamed from: b  reason: collision with root package name */
    private u0 f19662b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f19663c;

    private y0(SharedPreferences sharedPreferences, Executor executor) {
        this.f19663c = executor;
        this.f19661a = sharedPreferences;
    }

    public static synchronized y0 b(Context context, Executor executor) {
        y0 y0Var;
        synchronized (y0.class) {
            WeakReference<y0> weakReference = f19660d;
            if (weakReference != null) {
                y0Var = weakReference.get();
            } else {
                y0Var = null;
            }
            if (y0Var == null) {
                y0Var = new y0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                y0Var.d();
                f19660d = new WeakReference<>(y0Var);
            }
        }
        return y0Var;
    }

    private synchronized void d() {
        this.f19662b = u0.d(this.f19661a, "topic_operation_queue", SchemaConstants.SEPARATOR_COMMA, this.f19663c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(x0 x0Var) {
        return this.f19662b.b(x0Var.e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized x0 c() {
        return x0.a(this.f19662b.f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean e(x0 x0Var) {
        return this.f19662b.g(x0Var.e());
    }
}
