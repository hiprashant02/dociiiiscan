package ei;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.g1;
import com.tapadoo.alerter.R$id;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: Alerter.kt */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static WeakReference<ViewGroup> f42094b;

    /* renamed from: c  reason: collision with root package name */
    public static final a f42095c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private ei.b f42096a;

    /* compiled from: Alerter.kt */
    /* loaded from: classes3.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Alerter.kt */
        /* renamed from: ei.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class RunnableC0521a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ei.b f42097a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ e f42098b;

            RunnableC0521a(ei.b bVar, e eVar) {
                this.f42097a = bVar;
                this.f42098b = eVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ei.b bVar = this.f42097a;
                if (bVar != null) {
                    ViewParent parent = bVar.getParent();
                    if (!(parent instanceof ViewGroup)) {
                        parent = null;
                    }
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f42097a);
                    }
                }
                e eVar = this.f42098b;
                if (eVar != null) {
                    eVar.a();
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Activity activity, Dialog dialog, e eVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                eVar = null;
            }
            aVar.a(activity, dialog, eVar);
        }

        private final d d(Activity activity, Dialog dialog, int i10) {
            ei.b bVar;
            Window window;
            Window it2;
            ei.b bVar2 = null;
            d dVar = new d(null);
            b(this, activity, dialog, null, 4, null);
            if (dialog != null && (it2 = dialog.getWindow()) != null) {
                r.f(it2, "it");
                View decorView = it2.getDecorView();
                if (decorView != null) {
                    d.f42094b = new WeakReference((ViewGroup) decorView);
                    View decorView2 = it2.getDecorView();
                    r.f(decorView2, "it.decorView");
                    Context context = decorView2.getContext();
                    r.f(context, "it.decorView.context");
                    bVar = new ei.b(context, i10, null, 0, 12, null);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            } else {
                if (activity != null && (window = activity.getWindow()) != null) {
                    View decorView3 = window.getDecorView();
                    if (decorView3 != null) {
                        d.f42094b = new WeakReference((ViewGroup) decorView3);
                        View decorView4 = window.getDecorView();
                        r.f(decorView4, "it.decorView");
                        Context context2 = decorView4.getContext();
                        r.f(context2, "it.decorView.context");
                        bVar2 = new ei.b(context2, i10, null, 0, 12, null);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                }
                bVar = bVar2;
            }
            dVar.f42096a = bVar;
            return dVar;
        }

        private final Runnable e(ei.b bVar, e eVar) {
            return new RunnableC0521a(bVar, eVar);
        }

        public static /* synthetic */ void g(a aVar, e eVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = null;
            }
            aVar.f(eVar);
        }

        private final void i(ViewGroup viewGroup, e eVar) {
            ei.b bVar;
            int childCount = viewGroup.getChildCount();
            if (childCount >= 0) {
                int i10 = 0;
                while (true) {
                    if (viewGroup.getChildAt(i10) instanceof ei.b) {
                        View childAt = viewGroup.getChildAt(i10);
                        if (childAt != null) {
                            bVar = (ei.b) childAt;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.tapadoo.alerter.Alert");
                        }
                    } else {
                        bVar = null;
                    }
                    if (bVar != null && bVar.getWindowToken() != null) {
                        g1.e(bVar).b(0.0f).o(e(bVar, eVar));
                    }
                    if (i10 != childCount) {
                        i10++;
                    } else {
                        return;
                    }
                }
            }
        }

        public final void a(Activity activity, Dialog dialog, e eVar) {
            View view;
            Window window;
            View view2;
            ViewGroup viewGroup = null;
            if (dialog != null) {
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    view2 = window2.getDecorView();
                } else {
                    view2 = null;
                }
                if (!(view2 instanceof ViewGroup)) {
                    view2 = null;
                }
                ViewGroup viewGroup2 = (ViewGroup) view2;
                if (viewGroup2 != null) {
                    viewGroup = viewGroup2;
                    if (viewGroup == null && eVar != null) {
                        eVar.a();
                        e0 e0Var = e0.f54843a;
                    }
                    return;
                }
            }
            if (activity != null && (window = activity.getWindow()) != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (!(view instanceof ViewGroup)) {
                view = null;
            }
            ViewGroup viewGroup3 = (ViewGroup) view;
            if (viewGroup3 != null) {
                d.f42095c.i(viewGroup3, eVar);
                viewGroup = viewGroup3;
            }
            if (viewGroup == null) {
                eVar.a();
                e0 e0Var2 = e0.f54843a;
            }
        }

        public final d c(Activity activity, int i10) {
            r.g(activity, "activity");
            return d(activity, null, i10);
        }

        public final void f(e eVar) {
            ViewGroup it2;
            WeakReference weakReference = d.f42094b;
            if (weakReference != null && (it2 = (ViewGroup) weakReference.get()) != null) {
                a aVar = d.f42095c;
                r.f(it2, "it");
                aVar.i(it2, eVar);
            } else if (eVar != null) {
                eVar.a();
            }
        }

        public final boolean h() {
            ViewGroup viewGroup;
            WeakReference weakReference = d.f42094b;
            if (weakReference == null || (viewGroup = (ViewGroup) weakReference.get()) == null || viewGroup.findViewById(R$id.llAlertBackground) == null) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Alerter.kt */
    /* loaded from: classes3.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f42099a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f42100b;

        b(ViewGroup viewGroup, d dVar) {
            this.f42099a = viewGroup;
            this.f42100b = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f42099a.addView(this.f42100b.f42096a);
        }
    }

    private d() {
    }

    public /* synthetic */ d(j jVar) {
        this();
    }

    public static final d e(Activity activity, int i10) {
        return f42095c.c(activity, i10);
    }

    public static final void j() {
        a.g(f42095c, null, 1, null);
    }

    public static final boolean k() {
        return f42095c.h();
    }

    public final d f(boolean z10) {
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.setEnableInfiniteDuration(z10);
        }
        return this;
    }

    public final d g() {
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.i();
        }
        return this;
    }

    public final d h(boolean z10) {
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.setVibrationEnabled(z10);
        }
        return this;
    }

    public final View i() {
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            return bVar.getLayoutContainer();
        }
        return null;
    }

    public final d l(int i10) {
        ViewGroup it2;
        ei.b bVar;
        WeakReference<ViewGroup> weakReference = f42094b;
        if (weakReference != null && (it2 = weakReference.get()) != null && (bVar = this.f42096a) != null) {
            r.f(it2, "it");
            Context context = it2.getContext();
            r.f(context, "it.context");
            bVar.setAlertBackgroundColor(androidx.core.content.b.getColor(context.getApplicationContext(), i10));
        }
        return this;
    }

    public final d m(boolean z10) {
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.setDismissible(z10);
        }
        return this;
    }

    public final d n(f listener) {
        r.g(listener, "listener");
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.setOnShowListener(listener);
        }
        return this;
    }

    public final d o(CharSequence title) {
        r.g(title, "title");
        ei.b bVar = this.f42096a;
        if (bVar != null) {
            bVar.setTitle(title);
        }
        return this;
    }

    public final ei.b p() {
        ViewGroup viewGroup;
        WeakReference<ViewGroup> weakReference = f42094b;
        if (weakReference != null && (viewGroup = weakReference.get()) != null) {
            new Handler(Looper.getMainLooper()).post(new b(viewGroup, this));
        }
        return this.f42096a;
    }
}
