package q3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t3.k;
/* compiled from: ViewTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class i<T extends View, Z> extends q3.a<Z> {

    /* renamed from: f  reason: collision with root package name */
    private static boolean f50904f;

    /* renamed from: g  reason: collision with root package name */
    private static int f50905g = R$id.glide_custom_view_target_tag;

    /* renamed from: a  reason: collision with root package name */
    protected final T f50906a;

    /* renamed from: b  reason: collision with root package name */
    private final a f50907b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnAttachStateChangeListener f50908c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50909d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50910e;

    /* compiled from: ViewTarget.java */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: e  reason: collision with root package name */
        static Integer f50911e;

        /* renamed from: a  reason: collision with root package name */
        private final View f50912a;

        /* renamed from: b  reason: collision with root package name */
        private final List<g> f50913b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f50914c;

        /* renamed from: d  reason: collision with root package name */
        private ViewTreeObserver$OnPreDrawListenerC0675a f50915d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* renamed from: q3.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC0675a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference<a> f50916a;

            ViewTreeObserver$OnPreDrawListenerC0675a(a aVar) {
                this.f50916a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f50916a.get();
                if (aVar != null) {
                    aVar.a();
                    return true;
                }
                return true;
            }
        }

        a(View view) {
            this.f50912a = view;
        }

        private static int c(Context context) {
            if (f50911e == null) {
                Display defaultDisplay = ((WindowManager) k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f50911e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f50911e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f50914c && this.f50912a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f50912a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f50912a.getContext());
        }

        private int f() {
            int i10;
            int paddingTop = this.f50912a.getPaddingTop() + this.f50912a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f50912a.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.height;
            } else {
                i10 = 0;
            }
            return e(this.f50912a.getHeight(), i10, paddingTop);
        }

        private int g() {
            int i10;
            int paddingLeft = this.f50912a.getPaddingLeft() + this.f50912a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f50912a.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.width;
            } else {
                i10 = 0;
            }
            return e(this.f50912a.getWidth(), i10, paddingLeft);
        }

        private boolean h(int i10) {
            if (i10 <= 0 && i10 != Integer.MIN_VALUE) {
                return false;
            }
            return true;
        }

        private boolean i(int i10, int i11) {
            if (h(i10) && h(i11)) {
                return true;
            }
            return false;
        }

        private void j(int i10, int i11) {
            Iterator it2 = new ArrayList(this.f50913b).iterator();
            while (it2.hasNext()) {
                ((g) it2.next()).e(i10, i11);
            }
        }

        void a() {
            if (this.f50913b.isEmpty()) {
                return;
            }
            int g10 = g();
            int f10 = f();
            if (!i(g10, f10)) {
                return;
            }
            j(g10, f10);
            b();
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f50912a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f50915d);
            }
            this.f50915d = null;
            this.f50913b.clear();
        }

        void d(g gVar) {
            int g10 = g();
            int f10 = f();
            if (i(g10, f10)) {
                gVar.e(g10, f10);
                return;
            }
            if (!this.f50913b.contains(gVar)) {
                this.f50913b.add(gVar);
            }
            if (this.f50915d == null) {
                ViewTreeObserver viewTreeObserver = this.f50912a.getViewTreeObserver();
                ViewTreeObserver$OnPreDrawListenerC0675a viewTreeObserver$OnPreDrawListenerC0675a = new ViewTreeObserver$OnPreDrawListenerC0675a(this);
                this.f50915d = viewTreeObserver$OnPreDrawListenerC0675a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC0675a);
            }
        }

        void k(g gVar) {
            this.f50913b.remove(gVar);
        }
    }

    public i(T t10) {
        this.f50906a = (T) k.d(t10);
        this.f50907b = new a(t10);
    }

    private Object k() {
        return this.f50906a.getTag(f50905g);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f50908c;
        if (onAttachStateChangeListener != null && !this.f50910e) {
            this.f50906a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f50910e = true;
        }
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f50908c;
        if (onAttachStateChangeListener != null && this.f50910e) {
            this.f50906a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f50910e = false;
        }
    }

    private void n(Object obj) {
        f50904f = true;
        this.f50906a.setTag(f50905g, obj);
    }

    @Override // q3.a, q3.h
    public void d(Drawable drawable) {
        super.d(drawable);
        l();
    }

    @Override // q3.h
    public com.bumptech.glide.request.e e() {
        Object k10 = k();
        if (k10 != null) {
            if (k10 instanceof com.bumptech.glide.request.e) {
                return (com.bumptech.glide.request.e) k10;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // q3.a, q3.h
    public void f(Drawable drawable) {
        super.f(drawable);
        this.f50907b.b();
        if (!this.f50909d) {
            m();
        }
    }

    @Override // q3.h
    public void g(g gVar) {
        this.f50907b.k(gVar);
    }

    public T getView() {
        return this.f50906a;
    }

    @Override // q3.h
    public void h(com.bumptech.glide.request.e eVar) {
        n(eVar);
    }

    @Override // q3.h
    public void j(g gVar) {
        this.f50907b.d(gVar);
    }

    public String toString() {
        return "Target for: " + this.f50906a;
    }
}
