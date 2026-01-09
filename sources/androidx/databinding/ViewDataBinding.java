package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.library.R$id;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.v;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a {

    /* renamed from: n  reason: collision with root package name */
    private static final int f5074n = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f5083a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5084b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5085c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.databinding.g[] f5086d;

    /* renamed from: e  reason: collision with root package name */
    private final View f5087e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5088f;

    /* renamed from: g  reason: collision with root package name */
    private Choreographer f5089g;

    /* renamed from: h  reason: collision with root package name */
    private final Choreographer.FrameCallback f5090h;

    /* renamed from: i  reason: collision with root package name */
    private Handler f5091i;

    /* renamed from: j  reason: collision with root package name */
    protected final androidx.databinding.e f5092j;

    /* renamed from: k  reason: collision with root package name */
    private ViewDataBinding f5093k;

    /* renamed from: l  reason: collision with root package name */
    private l f5094l;

    /* renamed from: m  reason: collision with root package name */
    static int f5073m = Build.VERSION.SDK_INT;

    /* renamed from: o  reason: collision with root package name */
    private static final boolean f5075o = true;

    /* renamed from: p  reason: collision with root package name */
    private static final androidx.databinding.c f5076p = new a();

    /* renamed from: q  reason: collision with root package name */
    private static final androidx.databinding.c f5077q = new b();

    /* renamed from: r  reason: collision with root package name */
    private static final androidx.databinding.c f5078r = new c();

    /* renamed from: s  reason: collision with root package name */
    private static final androidx.databinding.c f5079s = new d();

    /* renamed from: t  reason: collision with root package name */
    private static final androidx.databinding.b<Object, ViewDataBinding, Void> f5080t = new e();

    /* renamed from: u  reason: collision with root package name */
    private static final ReferenceQueue<ViewDataBinding> f5081u = new ReferenceQueue<>();

    /* renamed from: v  reason: collision with root package name */
    private static final View.OnAttachStateChangeListener f5082v = new f();

    /* loaded from: classes.dex */
    static class OnStartListener implements k {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<ViewDataBinding> f5095a;

        @v(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f5095a.get();
            if (viewDataBinding != null) {
                viewDataBinding.i();
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements androidx.databinding.c {
        a() {
        }
    }

    /* loaded from: classes.dex */
    class b implements androidx.databinding.c {
        b() {
        }
    }

    /* loaded from: classes.dex */
    class c implements androidx.databinding.c {
        c() {
        }
    }

    /* loaded from: classes.dex */
    class d implements androidx.databinding.c {
        d() {
        }
    }

    /* loaded from: classes.dex */
    class e extends androidx.databinding.b<Object, ViewDataBinding, Void> {
        e() {
        }
    }

    /* loaded from: classes.dex */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                ViewDataBinding.this.f5084b = false;
            }
            ViewDataBinding.p();
            if (!ViewDataBinding.this.f5087e.isAttachedToWindow()) {
                ViewDataBinding.this.f5087e.removeOnAttachStateChangeListener(ViewDataBinding.f5082v);
                ViewDataBinding.this.f5087e.addOnAttachStateChangeListener(ViewDataBinding.f5082v);
                return;
            }
            ViewDataBinding.this.i();
        }
    }

    /* loaded from: classes.dex */
    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            ViewDataBinding.this.f5083a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class i {
    }

    protected ViewDataBinding(androidx.databinding.e eVar, View view, int i10) {
        this.f5083a = new g();
        this.f5084b = false;
        this.f5085c = false;
        this.f5092j = eVar;
        this.f5086d = new androidx.databinding.g[i10];
        this.f5087e = view;
        if (Looper.myLooper() != null) {
            if (f5075o) {
                this.f5089g = Choreographer.getInstance();
                this.f5090h = new h();
                return;
            }
            this.f5090h = null;
            this.f5091i = new Handler(Looper.myLooper());
            return;
        }
        throw new IllegalStateException("DataBinding must be created in view's UI Thread");
    }

    private static androidx.databinding.e f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof androidx.databinding.e) {
            return (androidx.databinding.e) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void h() {
        if (this.f5088f) {
            q();
        } else if (!k()) {
        } else {
            this.f5088f = true;
            this.f5085c = false;
            g();
            this.f5088f = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ViewDataBinding j(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R$id.dataBinding);
        }
        return null;
    }

    private static boolean l(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return false;
        }
        while (i10 < length) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private static void m(androidx.databinding.e eVar, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z10) {
        String str;
        int id2;
        int i10;
        if (j(view) != null) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        boolean z11 = true;
        if (z10 && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i11 = lastIndexOf + 1;
                if (l(str, i11)) {
                    int o10 = o(str, i11);
                    if (objArr[o10] == null) {
                        objArr[o10] = view;
                    }
                }
            }
            z11 = false;
        } else {
            if (str != null && str.startsWith("binding_")) {
                int o11 = o(str, f5074n);
                if (objArr[o11] == null) {
                    objArr[o11] = view;
                }
            }
            z11 = false;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray != null && (i10 = sparseIntArray.get(id2, -1)) >= 0 && objArr[i10] == null) {
            objArr[i10] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                m(eVar, viewGroup.getChildAt(i12), objArr, iVar, sparseIntArray, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object[] n(androidx.databinding.e eVar, View view, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        m(eVar, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    private static int o(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            i11 = (i11 * 10) + (str.charAt(i10) - '0');
            i10++;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p() {
        while (true) {
            Reference<? extends ViewDataBinding> poll = f5081u.poll();
            if (poll != null) {
                if (poll instanceof androidx.databinding.g) {
                    ((androidx.databinding.g) poll).a();
                }
            } else {
                return;
            }
        }
    }

    protected abstract void g();

    public void i() {
        ViewDataBinding viewDataBinding = this.f5093k;
        if (viewDataBinding == null) {
            h();
        } else {
            viewDataBinding.i();
        }
    }

    public abstract boolean k();

    /* JADX INFO: Access modifiers changed from: protected */
    public void q() {
        ViewDataBinding viewDataBinding = this.f5093k;
        if (viewDataBinding != null) {
            viewDataBinding.q();
            return;
        }
        l lVar = this.f5094l;
        if (lVar != null && !lVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            return;
        }
        synchronized (this) {
            if (this.f5084b) {
                return;
            }
            this.f5084b = true;
            if (f5075o) {
                this.f5089g.postFrameCallback(this.f5090h);
            } else {
                this.f5091i.post(this.f5083a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(View view) {
        view.setTag(R$id.dataBinding, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ViewDataBinding(Object obj, View view, int i10) {
        this(f(obj), view, i10);
    }

    /* loaded from: classes.dex */
    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.j(view).f5083a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
