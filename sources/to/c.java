package to;

import com.ironsource.b9;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: EventBus.java */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: s  reason: collision with root package name */
    static volatile c f53170s;

    /* renamed from: t  reason: collision with root package name */
    private static final d f53171t = new d();

    /* renamed from: u  reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f53172u = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<p>> f53173a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f53174b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, Object> f53175c;

    /* renamed from: d  reason: collision with root package name */
    private final ThreadLocal<C0710c> f53176d;

    /* renamed from: e  reason: collision with root package name */
    private final g f53177e;

    /* renamed from: f  reason: collision with root package name */
    private final k f53178f;

    /* renamed from: g  reason: collision with root package name */
    private final to.b f53179g;

    /* renamed from: h  reason: collision with root package name */
    private final to.a f53180h;

    /* renamed from: i  reason: collision with root package name */
    private final o f53181i;

    /* renamed from: j  reason: collision with root package name */
    private final ExecutorService f53182j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f53183k;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f53184l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f53185m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f53186n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f53187o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f53188p;

    /* renamed from: q  reason: collision with root package name */
    private final int f53189q;

    /* renamed from: r  reason: collision with root package name */
    private final f f53190r;

    /* compiled from: EventBus.java */
    /* loaded from: classes5.dex */
    class a extends ThreadLocal<C0710c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public C0710c initialValue() {
            return new C0710c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventBus.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f53192a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f53192a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53192a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53192a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53192a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f53192a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventBus.java */
    /* renamed from: to.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0710c {

        /* renamed from: a  reason: collision with root package name */
        final List<Object> f53193a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        boolean f53194b;

        /* renamed from: c  reason: collision with root package name */
        boolean f53195c;

        /* renamed from: d  reason: collision with root package name */
        p f53196d;

        /* renamed from: e  reason: collision with root package name */
        Object f53197e;

        /* renamed from: f  reason: collision with root package name */
        boolean f53198f;

        C0710c() {
        }
    }

    public c() {
        this(f53171t);
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    private void c(p pVar, Object obj) {
        if (obj != null) {
            q(pVar, obj, j());
        }
    }

    public static c d() {
        if (f53170s == null) {
            synchronized (c.class) {
                if (f53170s == null) {
                    f53170s = new c();
                }
            }
        }
        return f53170s;
    }

    private void g(p pVar, Object obj, Throwable th2) {
        if (obj instanceof m) {
            if (this.f53184l) {
                f fVar = this.f53190r;
                Level level = Level.SEVERE;
                fVar.a(level, "SubscriberExceptionEvent subscriber " + pVar.f53249a.getClass() + " threw an exception", th2);
                m mVar = (m) obj;
                f fVar2 = this.f53190r;
                fVar2.a(level, "Initial event " + mVar.f53229c + " caused exception in " + mVar.f53230d, mVar.f53228b);
            }
        } else if (!this.f53183k) {
            if (this.f53184l) {
                f fVar3 = this.f53190r;
                Level level2 = Level.SEVERE;
                fVar3.a(level2, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f53249a.getClass(), th2);
            }
            if (this.f53186n) {
                m(new m(this, th2, obj, pVar.f53249a));
            }
        } else {
            throw new EventBusException("Invoking subscriber failed", th2);
        }
    }

    private boolean j() {
        g gVar = this.f53177e;
        if (gVar != null) {
            return gVar.a();
        }
        return true;
    }

    private static List<Class<?>> l(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f53172u;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, cls2.getInterfaces());
                }
                f53172u.put(cls, list);
            }
        }
        return list;
    }

    private void n(Object obj, C0710c c0710c) {
        boolean o10;
        Class<?> cls = obj.getClass();
        if (this.f53188p) {
            List<Class<?>> l10 = l(cls);
            int size = l10.size();
            o10 = false;
            for (int i10 = 0; i10 < size; i10++) {
                o10 |= o(obj, c0710c, l10.get(i10));
            }
        } else {
            o10 = o(obj, c0710c, cls);
        }
        if (!o10) {
            if (this.f53185m) {
                this.f53190r.b(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (this.f53187o && cls != h.class && cls != m.class) {
                m(new h(this, obj));
            }
        }
    }

    private boolean o(Object obj, C0710c c0710c, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f53173a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<p> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            p next = it2.next();
            c0710c.f53197e = obj;
            c0710c.f53196d = next;
            try {
                q(next, obj, c0710c.f53195c);
                if (c0710c.f53198f) {
                    return true;
                }
            } finally {
                c0710c.f53197e = null;
                c0710c.f53196d = null;
                c0710c.f53198f = false;
            }
        }
        return true;
    }

    private void q(p pVar, Object obj, boolean z10) {
        int i10 = b.f53192a[pVar.f53250b.f53232b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            this.f53180h.a(pVar, obj);
                            return;
                        }
                        throw new IllegalStateException("Unknown thread mode: " + pVar.f53250b.f53232b);
                    } else if (z10) {
                        this.f53179g.a(pVar, obj);
                        return;
                    } else {
                        i(pVar, obj);
                        return;
                    }
                }
                k kVar = this.f53178f;
                if (kVar != null) {
                    kVar.a(pVar, obj);
                    return;
                } else {
                    i(pVar, obj);
                    return;
                }
            } else if (z10) {
                i(pVar, obj);
                return;
            } else {
                this.f53178f.a(pVar, obj);
                return;
            }
        }
        i(pVar, obj);
    }

    private void v(Object obj, n nVar) {
        Class<?> cls = nVar.f53233c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f53173a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f53173a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || nVar.f53234d > copyOnWriteArrayList.get(i10).f53250b.f53234d) {
                copyOnWriteArrayList.add(i10, pVar);
                break;
            }
        }
        List<Class<?>> list = this.f53174b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f53174b.put(obj, list);
        }
        list.add(cls);
        if (nVar.f53235e) {
            if (this.f53188p) {
                for (Map.Entry<Class<?>, Object> entry : this.f53175c.entrySet()) {
                    if (cls.isAssignableFrom(entry.getKey())) {
                        c(pVar, entry.getValue());
                    }
                }
                return;
            }
            c(pVar, this.f53175c.get(cls));
        }
    }

    private void x(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f53173a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i10 = 0;
            while (i10 < size) {
                p pVar = copyOnWriteArrayList.get(i10);
                if (pVar.f53249a == obj) {
                    pVar.f53251c = false;
                    copyOnWriteArrayList.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExecutorService e() {
        return this.f53182j;
    }

    public f f() {
        return this.f53190r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(i iVar) {
        Object obj = iVar.f53222a;
        p pVar = iVar.f53223b;
        i.b(iVar);
        if (pVar.f53251c) {
            i(pVar, obj);
        }
    }

    void i(p pVar, Object obj) {
        try {
            pVar.f53250b.f53231a.invoke(pVar.f53249a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            g(pVar, obj, e11.getCause());
        }
    }

    public synchronized boolean k(Object obj) {
        return this.f53174b.containsKey(obj);
    }

    public void m(Object obj) {
        C0710c c0710c = this.f53176d.get();
        List<Object> list = c0710c.f53193a;
        list.add(obj);
        if (!c0710c.f53194b) {
            c0710c.f53195c = j();
            c0710c.f53194b = true;
            if (c0710c.f53198f) {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
            while (true) {
                try {
                    if (!list.isEmpty()) {
                        n(list.remove(0), c0710c);
                    } else {
                        return;
                    }
                } finally {
                    c0710c.f53194b = false;
                    c0710c.f53195c = false;
                }
            }
        }
    }

    public void p(Object obj) {
        synchronized (this.f53175c) {
            this.f53175c.put(obj.getClass(), obj);
        }
        m(obj);
    }

    public void r(Object obj) {
        List<n> a10 = this.f53181i.a(obj.getClass());
        synchronized (this) {
            for (n nVar : a10) {
                v(obj, nVar);
            }
        }
    }

    public void s() {
        synchronized (this.f53175c) {
            this.f53175c.clear();
        }
    }

    public <T> T t(Class<T> cls) {
        T cast;
        synchronized (this.f53175c) {
            cast = cls.cast(this.f53175c.remove(cls));
        }
        return cast;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f53189q + ", eventInheritance=" + this.f53188p + b9.i.f23668e;
    }

    public boolean u(Object obj) {
        synchronized (this.f53175c) {
            Class<?> cls = obj.getClass();
            if (obj.equals(this.f53175c.get(cls))) {
                this.f53175c.remove(cls);
                return true;
            }
            return false;
        }
    }

    public synchronized void w(Object obj) {
        List<Class<?>> list = this.f53174b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                x(obj, cls);
            }
            this.f53174b.remove(obj);
        } else {
            f fVar = this.f53190r;
            Level level = Level.WARNING;
            fVar.b(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        this.f53176d = new a();
        this.f53190r = dVar.d();
        this.f53173a = new HashMap();
        this.f53174b = new HashMap();
        this.f53175c = new ConcurrentHashMap();
        g e10 = dVar.e();
        this.f53177e = e10;
        this.f53178f = e10 != null ? e10.b(this) : null;
        this.f53179g = new to.b(this);
        this.f53180h = new to.a(this);
        List<uo.b> list = dVar.f53209j;
        this.f53189q = list != null ? list.size() : 0;
        this.f53181i = new o(dVar.f53209j, dVar.f53207h, dVar.f53206g);
        this.f53184l = dVar.f53200a;
        this.f53185m = dVar.f53201b;
        this.f53186n = dVar.f53202c;
        this.f53187o = dVar.f53203d;
        this.f53183k = dVar.f53204e;
        this.f53188p = dVar.f53205f;
        this.f53182j = dVar.f53208i;
    }
}
