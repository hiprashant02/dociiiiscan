package l7;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.FileFilter;
import java.util.Date;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
/* compiled from: ThreadUtils.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    public static final int f48366b;

    /* renamed from: c  reason: collision with root package name */
    private static final int f48367c;

    /* renamed from: d  reason: collision with root package name */
    private static final Looper f48368d;

    /* renamed from: e  reason: collision with root package name */
    private static final Handler f48369e;

    /* renamed from: f  reason: collision with root package name */
    private static i f48370f;

    /* renamed from: g  reason: collision with root package name */
    private static int f48371g;

    /* renamed from: h  reason: collision with root package name */
    private static HashMap<String, Integer> f48372h;

    /* renamed from: i  reason: collision with root package name */
    private static Queue<Integer> f48373i;

    /* renamed from: a  reason: collision with root package name */
    private c f48374a = new c();

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    class a implements FileFilter {
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static abstract class b extends d {
        public b() {
            super(null);
        }

        @Override // java.lang.Runnable
        public abstract void run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static class c extends f {

        /* renamed from: d  reason: collision with root package name */
        private final SparseArray<Queue<d>> f48375d;

        /* renamed from: e  reason: collision with root package name */
        private final e[] f48376e;

        /* renamed from: f  reason: collision with root package name */
        private final b7.d f48377f;

        public c() {
            super("Supervisor-" + new Date().getTime(), 10);
            this.f48375d = new SparseArray<>();
            this.f48376e = new e[i.f48367c];
            int i10 = 0;
            while (true) {
                e[] eVarArr = this.f48376e;
                if (i10 < eVarArr.length) {
                    eVarArr[i10] = new e("WorkerThread-" + i10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + System.currentTimeMillis());
                    i10++;
                } else {
                    this.f48377f = new b7.d();
                    return;
                }
            }
        }

        private void h(int i10, int i11, d dVar) {
            e[] eVarArr;
            Queue<d> i12 = i(i11);
            boolean z10 = true;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return;
                    }
                    if (i12.size() > 0) {
                        i12.clear();
                        z10 = false;
                    }
                    i12.add(dVar);
                } else {
                    i12.add(dVar);
                }
            } else {
                d peek = i12.peek();
                if (peek != null) {
                    for (e eVar : this.f48376e) {
                        if (eVar.f48378d) {
                            i12.remove();
                            eVar.f(0, i11, peek);
                            return;
                        }
                    }
                }
            }
            if (z10) {
                j(0, i11, null);
            }
        }

        private Queue<d> i(int i10) {
            Queue<d> queue = this.f48375d.get(i10);
            if (queue == null) {
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                this.f48375d.put(i10, concurrentLinkedQueue);
                return concurrentLinkedQueue;
            }
            return queue;
        }

        @Override // l7.i.f
        protected void c(int i10, int i11, Object obj) {
            try {
                h(i10, i11, (d) obj);
            } catch (ClassCastException unused) {
            }
        }

        @Override // l7.i.f
        public void d() {
            this.f48375d.clear();
            super.d();
        }

        public void j(int i10, int i11, d dVar) {
            super.f(i10, i11, dVar);
        }

        @Override // android.os.HandlerThread
        public boolean quit() {
            this.f48377f.d();
            for (e eVar : this.f48376e) {
                eVar.d();
            }
            return super.quit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static abstract class d implements Runnable {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static abstract class f extends HandlerThread implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Handler f48379a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f48380b;

        /* renamed from: c  reason: collision with root package name */
        private Runnable f48381c;

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!f.this.f48380b) {
                    f.this.e();
                } else {
                    f.this.quit();
                }
            }
        }

        public f(String str) {
            this(str, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            this.f48380b = true;
            new Handler().postDelayed(this.f48381c, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
        }

        protected abstract void c(int i10, int i11, Object obj);

        public void d() {
            f(-2147483647, 0, this);
        }

        public void f(int i10, int i11, Object obj) {
            Message obtainMessage = this.f48379a.obtainMessage();
            obtainMessage.obj = obj;
            obtainMessage.arg1 = i11;
            obtainMessage.what = i10;
            try {
                if (this.f48379a.getLooper().getThread().isAlive()) {
                    this.f48379a.sendMessage(obtainMessage);
                }
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            int i11 = message.arg1;
            Object obj = message.obj;
            if (i10 != Integer.MIN_VALUE) {
                this.f48380b = false;
                c(i10, i11, obj);
            } else {
                e();
            }
            return false;
        }

        public f(String str, int i10) {
            super(str, i10);
            this.f48380b = false;
            this.f48381c = new a();
            start();
            this.f48379a = new Handler(getLooper(), this);
        }
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static abstract class g extends d {
        public g() {
            super(null);
        }
    }

    static {
        int d10 = d();
        f48366b = d10;
        f48367c = d10 + 1;
        Looper mainLooper = Looper.getMainLooper();
        f48368d = mainLooper;
        f48369e = new Handler(mainLooper);
        f48371g = -2147483647;
        f48372h = new HashMap<>();
        f48373i = new ConcurrentLinkedQueue();
    }

    public static synchronized int c(String str) {
        int intValue;
        synchronized (i.class) {
            Integer num = f48372h.get(str);
            if (num == null) {
                num = f48373i.poll();
            }
            if (num == null) {
                int i10 = f48371g;
                f48371g = i10 + 1;
                num = Integer.valueOf(i10);
                f48372h.put(str, num);
            }
            intValue = num.intValue();
        }
        return intValue;
    }

    private static int d() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static i e() {
        i iVar = f48370f;
        if (iVar == null) {
            i iVar2 = new i();
            iVar2.l();
            f48370f = iVar2;
            return iVar2;
        }
        return iVar;
    }

    private void g() {
        c cVar = this.f48374a;
        if (cVar != null) {
            cVar.d();
        }
    }

    public static void h(b bVar) {
        f48369e.post(bVar);
    }

    public static synchronized void i(String str) {
        synchronized (i.class) {
            Integer remove = f48372h.remove(str);
            if (remove != null) {
                f48373i.add(remove);
            }
        }
    }

    public static void k(b bVar) {
        if (n()) {
            bVar.run();
        } else {
            f48369e.post(bVar);
        }
    }

    public static void m() {
        i iVar = f48370f;
        f48370f = null;
        if (iVar != null) {
            iVar.g();
        }
    }

    public static boolean n() {
        if (Looper.myLooper() == f48368d) {
            return true;
        }
        return false;
    }

    public void b(int i10, g gVar) {
        this.f48374a.j(1, i10, gVar);
    }

    public synchronized void f(EGL10 egl10, EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) {
        this.f48374a.f48377f.h(egl10, eGLContext, eGLDisplay, eGLConfig, i10);
    }

    protected void finalize() {
        g();
        super.finalize();
    }

    public void j(int i10, g gVar) {
        this.f48374a.j(2, i10, gVar);
    }

    public synchronized void l() {
        if (this.f48374a == null) {
            try {
                new c().start();
            } catch (IllegalThreadStateException e10) {
                o6.a.h(e10);
            }
        }
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes2.dex */
    public static class e extends f {

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f48378d;

        public e(String str) {
            super(str);
            this.f48378d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // l7.i.f
        public void c(int i10, int i11, Object obj) {
            ((d) obj).run();
            this.f48378d = true;
        }

        @Override // l7.i.f
        public /* bridge */ /* synthetic */ void d() {
            super.d();
        }

        @Override // l7.i.f
        public void f(int i10, int i11, Object obj) {
            this.f48378d = false;
            super.f(i10, i11, obj);
        }

        public e(String str, int i10) {
            super(str, i10);
            this.f48378d = true;
        }
    }
}
