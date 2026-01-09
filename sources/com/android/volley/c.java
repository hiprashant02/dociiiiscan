package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;
/* compiled from: ExecutorDelivery.java */
/* loaded from: classes.dex */
public class c implements t2.e {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f8701a;

    /* compiled from: ExecutorDelivery.java */
    /* loaded from: classes.dex */
    class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f8702a;

        a(Handler handler) {
            this.f8702a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f8702a.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExecutorDelivery.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Request f8704a;

        /* renamed from: b  reason: collision with root package name */
        private final f f8705b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f8706c;

        public b(Request request, f fVar, Runnable runnable) {
            this.f8704a = request;
            this.f8705b = fVar;
            this.f8706c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8704a.A()) {
                this.f8704a.i("canceled-at-delivery");
                return;
            }
            if (this.f8705b.b()) {
                this.f8704a.f(this.f8705b.f8723a);
            } else {
                this.f8704a.e(this.f8705b.f8725c);
            }
            if (this.f8705b.f8726d) {
                this.f8704a.b("intermediate-response");
            } else {
                this.f8704a.i("done");
            }
            Runnable runnable = this.f8706c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public c(Handler handler) {
        this.f8701a = new a(handler);
    }

    @Override // t2.e
    public void a(Request<?> request, f<?> fVar) {
        b(request, fVar, null);
    }

    @Override // t2.e
    public void b(Request<?> request, f<?> fVar, Runnable runnable) {
        request.B();
        request.b("post-response");
        this.f8701a.execute(new b(request, fVar, runnable));
    }

    @Override // t2.e
    public void c(Request<?> request, VolleyError volleyError) {
        request.b("post-error");
        this.f8701a.execute(new b(request, f.a(volleyError), null));
    }
}
