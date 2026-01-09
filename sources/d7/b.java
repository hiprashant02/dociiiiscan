package d7;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.cv.lufick.editor.helper.Native;
import java.util.HashMap;
import java.util.Iterator;
import l7.f;
/* compiled from: GDLBaseObject.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<Thread, C0502b> f41359b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static RectF f41360c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    private static Matrix f41361d = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    private Thread f41362a;

    /* compiled from: GDLBaseObject.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GDLBaseObject.java */
    /* renamed from: d7.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0502b extends f<b> {

        /* renamed from: d  reason: collision with root package name */
        private b7.c f41364d;

        /* renamed from: e  reason: collision with root package name */
        private int f41365e = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f41366f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f41367g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f41368h = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GDLBaseObject.java */
        /* renamed from: d7.b$b$a */
        /* loaded from: classes2.dex */
        public class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<b> it2 = C0502b.this.iterator();
                while (it2.hasNext()) {
                    it2.next().d();
                }
            }
        }

        public C0502b(b7.c cVar) {
            this.f41364d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            Native.J(this.f41365e, this.f41366f, this.f41367g, this.f41368h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i10, int i11, int i12, int i13) {
            this.f41365e = i10;
            this.f41366f = i11;
            this.f41367g = i12;
            this.f41368h = i13;
            f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            this.f41364d.a(new a());
        }

        @Override // l7.f
        public synchronized void clear() {
            super.clear();
            this.f41364d = null;
        }

        public void g(Runnable runnable) {
            this.f41364d.a(runnable);
        }
    }

    public b() {
        Thread currentThread = Thread.currentThread();
        this.f41362a = currentThread;
        C0502b c0502b = f41359b.get(currentThread);
        if (c0502b != null) {
            c0502b.b(this);
        }
    }

    public static synchronized void a(b7.c cVar) {
        synchronized (b.class) {
            C0502b put = f41359b.put(Thread.currentThread(), new C0502b(cVar));
            if (put != null) {
                put.release();
                put.clear();
            }
        }
    }

    public static synchronized void b() {
        synchronized (b.class) {
            Thread currentThread = Thread.currentThread();
            C0502b c0502b = f41359b.get(currentThread);
            if (c0502b != null) {
                c0502b.release();
                c0502b.clear();
                f41359b.remove(currentThread);
            }
        }
    }

    public static void e() {
        C0502b c0502b = f41359b.get(Thread.currentThread());
        if (c0502b != null) {
            c0502b.f();
        }
    }

    public static void f(int i10, int i11, int i12, int i13) {
        C0502b c0502b = f41359b.get(Thread.currentThread());
        if (c0502b != null) {
            c0502b.h(i10, i11, i12, i13);
        }
    }

    protected abstract void c();

    public final void d() {
        C0502b c0502b;
        Thread thread = this.f41362a;
        if (thread != null) {
            c0502b = f41359b.get(thread);
        } else {
            c0502b = null;
        }
        if (c0502b != null) {
            if (c0502b.remove(this)) {
                c();
            }
            this.f41362a = null;
        }
    }

    protected void finalize() {
        C0502b c0502b;
        super.finalize();
        Thread thread = this.f41362a;
        if (thread != null) {
            c0502b = f41359b.get(thread);
        } else {
            c0502b = null;
        }
        if (c0502b != null) {
            c0502b.g(new a());
        }
    }
}
