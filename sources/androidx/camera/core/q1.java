package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.f0;
import androidx.camera.core.impl.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: MetadataImageReader.java */
/* loaded from: classes.dex */
public class q1 implements androidx.camera.core.impl.y0, f0.a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3286a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.camera.core.impl.m f3287b;

    /* renamed from: c  reason: collision with root package name */
    private int f3288c;

    /* renamed from: d  reason: collision with root package name */
    private y0.a f3289d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3290e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.core.impl.y0 f3291f;

    /* renamed from: g  reason: collision with root package name */
    y0.a f3292g;

    /* renamed from: h  reason: collision with root package name */
    private Executor f3293h;

    /* renamed from: i  reason: collision with root package name */
    private final LongSparseArray<e1> f3294i;

    /* renamed from: j  reason: collision with root package name */
    private final LongSparseArray<i1> f3295j;

    /* renamed from: k  reason: collision with root package name */
    private int f3296k;

    /* renamed from: l  reason: collision with root package name */
    private final List<i1> f3297l;

    /* renamed from: m  reason: collision with root package name */
    private final List<i1> f3298m;

    /* compiled from: MetadataImageReader.java */
    /* loaded from: classes.dex */
    class a extends androidx.camera.core.impl.m {
        a() {
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, androidx.camera.core.impl.o oVar) {
            super.b(i10, oVar);
            q1.this.t(oVar);
        }
    }

    public q1(int i10, int i11, int i12, int i13) {
        this(k(i10, i11, i12, i13));
    }

    private static androidx.camera.core.impl.y0 k(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void l(i1 i1Var) {
        synchronized (this.f3286a) {
            int indexOf = this.f3297l.indexOf(i1Var);
            if (indexOf >= 0) {
                this.f3297l.remove(indexOf);
                int i10 = this.f3296k;
                if (indexOf <= i10) {
                    this.f3296k = i10 - 1;
                }
            }
            this.f3298m.remove(i1Var);
            if (this.f3288c > 0) {
                o(this.f3291f);
            }
        }
    }

    private void m(g2 g2Var) {
        final y0.a aVar;
        Executor executor;
        synchronized (this.f3286a) {
            if (this.f3297l.size() < f()) {
                g2Var.b(this);
                this.f3297l.add(g2Var);
                aVar = this.f3292g;
                executor = this.f3293h;
            } else {
                n1.a("TAG", "Maximum image number reached.");
                g2Var.close();
                aVar = null;
                executor = null;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        q1.this.p(aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(y0.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(androidx.camera.core.impl.y0 y0Var) {
        synchronized (this.f3286a) {
            this.f3288c++;
        }
        o(y0Var);
    }

    private void r() {
        synchronized (this.f3286a) {
            for (int size = this.f3294i.size() - 1; size >= 0; size--) {
                e1 valueAt = this.f3294i.valueAt(size);
                long a10 = valueAt.a();
                i1 i1Var = this.f3295j.get(a10);
                if (i1Var != null) {
                    this.f3295j.remove(a10);
                    this.f3294i.removeAt(size);
                    m(new g2(i1Var, valueAt));
                }
            }
            s();
        }
    }

    private void s() {
        synchronized (this.f3286a) {
            if (this.f3295j.size() != 0 && this.f3294i.size() != 0) {
                boolean z10 = false;
                Long valueOf = Long.valueOf(this.f3295j.keyAt(0));
                Long valueOf2 = Long.valueOf(this.f3294i.keyAt(0));
                if (!valueOf2.equals(valueOf)) {
                    z10 = true;
                }
                androidx.core.util.i.a(z10);
                if (valueOf2.longValue() > valueOf.longValue()) {
                    for (int size = this.f3295j.size() - 1; size >= 0; size--) {
                        if (this.f3295j.keyAt(size) < valueOf2.longValue()) {
                            this.f3295j.valueAt(size).close();
                            this.f3295j.removeAt(size);
                        }
                    }
                } else {
                    for (int size2 = this.f3294i.size() - 1; size2 >= 0; size2--) {
                        if (this.f3294i.keyAt(size2) < valueOf.longValue()) {
                            this.f3294i.removeAt(size2);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.camera.core.impl.y0
    public Surface a() {
        Surface a10;
        synchronized (this.f3286a) {
            a10 = this.f3291f.a();
        }
        return a10;
    }

    @Override // androidx.camera.core.f0.a
    public void b(i1 i1Var) {
        synchronized (this.f3286a) {
            l(i1Var);
        }
    }

    @Override // androidx.camera.core.impl.y0
    public i1 c() {
        synchronized (this.f3286a) {
            if (this.f3297l.isEmpty()) {
                return null;
            }
            if (this.f3296k < this.f3297l.size()) {
                ArrayList<i1> arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f3297l.size() - 1; i10++) {
                    if (!this.f3298m.contains(this.f3297l.get(i10))) {
                        arrayList.add(this.f3297l.get(i10));
                    }
                }
                for (i1 i1Var : arrayList) {
                    i1Var.close();
                }
                int size = this.f3297l.size() - 1;
                List<i1> list = this.f3297l;
                this.f3296k = size + 1;
                i1 i1Var2 = list.get(size);
                this.f3298m.add(i1Var2);
                return i1Var2;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    @Override // androidx.camera.core.impl.y0
    public void close() {
        synchronized (this.f3286a) {
            if (this.f3290e) {
                return;
            }
            for (i1 i1Var : new ArrayList(this.f3297l)) {
                i1Var.close();
            }
            this.f3297l.clear();
            this.f3291f.close();
            this.f3290e = true;
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int d() {
        int d10;
        synchronized (this.f3286a) {
            d10 = this.f3291f.d();
        }
        return d10;
    }

    @Override // androidx.camera.core.impl.y0
    public void e() {
        synchronized (this.f3286a) {
            this.f3291f.e();
            this.f3292g = null;
            this.f3293h = null;
            this.f3288c = 0;
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int f() {
        int f10;
        synchronized (this.f3286a) {
            f10 = this.f3291f.f();
        }
        return f10;
    }

    @Override // androidx.camera.core.impl.y0
    public void g(y0.a aVar, Executor executor) {
        synchronized (this.f3286a) {
            this.f3292g = (y0.a) androidx.core.util.i.g(aVar);
            this.f3293h = (Executor) androidx.core.util.i.g(executor);
            this.f3291f.g(this.f3289d, executor);
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int getHeight() {
        int height;
        synchronized (this.f3286a) {
            height = this.f3291f.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.y0
    public int getWidth() {
        int width;
        synchronized (this.f3286a) {
            width = this.f3291f.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.y0
    public i1 h() {
        synchronized (this.f3286a) {
            if (this.f3297l.isEmpty()) {
                return null;
            }
            if (this.f3296k < this.f3297l.size()) {
                List<i1> list = this.f3297l;
                int i10 = this.f3296k;
                this.f3296k = i10 + 1;
                i1 i1Var = list.get(i10);
                this.f3298m.add(i1Var);
                return i1Var;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    public androidx.camera.core.impl.m n() {
        return this.f3287b;
    }

    void o(androidx.camera.core.impl.y0 y0Var) {
        i1 i1Var;
        synchronized (this.f3286a) {
            if (this.f3290e) {
                return;
            }
            int size = this.f3295j.size() + this.f3297l.size();
            if (size >= y0Var.f()) {
                n1.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                return;
            }
            do {
                try {
                    i1Var = y0Var.h();
                    if (i1Var != null) {
                        this.f3288c--;
                        size++;
                        this.f3295j.put(i1Var.Q0().a(), i1Var);
                        r();
                    }
                } catch (IllegalStateException e10) {
                    n1.b("MetadataImageReader", "Failed to acquire next image.", e10);
                    i1Var = null;
                }
                if (i1Var == null || this.f3288c <= 0) {
                    break;
                }
            } while (size < y0Var.f());
        }
    }

    void t(androidx.camera.core.impl.o oVar) {
        synchronized (this.f3286a) {
            if (this.f3290e) {
                return;
            }
            this.f3294i.put(oVar.a(), new a0.b(oVar));
            r();
        }
    }

    q1(androidx.camera.core.impl.y0 y0Var) {
        this.f3286a = new Object();
        this.f3287b = new a();
        this.f3288c = 0;
        this.f3289d = new y0.a() { // from class: androidx.camera.core.p1
            @Override // androidx.camera.core.impl.y0.a
            public final void a(androidx.camera.core.impl.y0 y0Var2) {
                q1.this.q(y0Var2);
            }
        };
        this.f3290e = false;
        this.f3294i = new LongSparseArray<>();
        this.f3295j = new LongSparseArray<>();
        this.f3298m = new ArrayList();
        this.f3291f = y0Var;
        this.f3296k = 0;
        this.f3297l = new ArrayList(f());
    }
}
