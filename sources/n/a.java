package n;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.h;
import java.util.concurrent.ArrayBlockingQueue;
/* compiled from: AsyncLayoutInflater.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    LayoutInflater f48979a;

    /* renamed from: d  reason: collision with root package name */
    private Handler.Callback f48982d = new C0634a();

    /* renamed from: b  reason: collision with root package name */
    Handler f48980b = new Handler(this.f48982d);

    /* renamed from: c  reason: collision with root package name */
    d f48981c = d.b();

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0634a implements Handler.Callback {
        C0634a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f48988d == null) {
                cVar.f48988d = a.this.f48979a.inflate(cVar.f48987c, cVar.f48986b, false);
            }
            cVar.f48989e.a(cVar.f48988d, cVar.f48987c, cVar.f48986b);
            a.this.f48981c.d(cVar);
            return true;
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    private static class b extends LayoutInflater {

        /* renamed from: a  reason: collision with root package name */
        private static final String[] f48984a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) {
            View createView;
            for (String str2 : f48984a) {
                try {
                    createView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (createView != null) {
                    return createView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        a f48985a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f48986b;

        /* renamed from: c  reason: collision with root package name */
        int f48987c;

        /* renamed from: d  reason: collision with root package name */
        View f48988d;

        /* renamed from: e  reason: collision with root package name */
        e f48989e;

        c() {
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    private static class d extends Thread {

        /* renamed from: c  reason: collision with root package name */
        private static final d f48990c;

        /* renamed from: a  reason: collision with root package name */
        private ArrayBlockingQueue<c> f48991a = new ArrayBlockingQueue<>(10);

        /* renamed from: b  reason: collision with root package name */
        private h<c> f48992b = new h<>(10);

        static {
            d dVar = new d();
            f48990c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f48990c;
        }

        public void a(c cVar) {
            try {
                this.f48991a.put(cVar);
            } catch (InterruptedException e10) {
                throw new RuntimeException("Failed to enqueue async inflate request", e10);
            }
        }

        public c c() {
            c b10 = this.f48992b.b();
            if (b10 == null) {
                return new c();
            }
            return b10;
        }

        public void d(c cVar) {
            cVar.f48989e = null;
            cVar.f48985a = null;
            cVar.f48986b = null;
            cVar.f48987c = 0;
            cVar.f48988d = null;
            this.f48992b.a(cVar);
        }

        public void e() {
            try {
                c take = this.f48991a.take();
                try {
                    take.f48988d = take.f48985a.f48979a.inflate(take.f48987c, take.f48986b, false);
                } catch (RuntimeException e10) {
                    Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e10);
                }
                Message.obtain(take.f48985a.f48980b, 0, take).sendToTarget();
            } catch (InterruptedException e11) {
                Log.w("AsyncLayoutInflater", e11);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                e();
            }
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(View view, int i10, ViewGroup viewGroup);
    }

    public a(Context context) {
        this.f48979a = new b(context);
    }

    public void a(int i10, ViewGroup viewGroup, e eVar) {
        if (eVar != null) {
            c c10 = this.f48981c.c();
            c10.f48985a = this;
            c10.f48987c = i10;
            c10.f48986b = viewGroup;
            c10.f48989e = eVar;
            this.f48981c.a(c10);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }
}
