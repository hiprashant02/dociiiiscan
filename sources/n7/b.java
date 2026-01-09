package n7;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.bb;
import n.a;
import n7.a;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import to.l;
import u6.j0;
import u6.k0;
import w7.j;
/* compiled from: AbstractMainComponentView.java */
/* loaded from: classes2.dex */
public abstract class b<ToolClass extends n7.a> {

    /* renamed from: a  reason: collision with root package name */
    protected ViewGroup f49118a;

    /* renamed from: b  reason: collision with root package name */
    protected c f49119b;

    /* renamed from: c  reason: collision with root package name */
    protected float f49120c;

    /* renamed from: d  reason: collision with root package name */
    private Animator f49121d;

    /* renamed from: e  reason: collision with root package name */
    private ToolClass f49122e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49123f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f49124g = false;

    /* renamed from: h  reason: collision with root package name */
    private n f49125h;

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f49126i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbstractMainComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            if (bVar.f49118a != null && !bVar.f49123f) {
                b bVar2 = b.this;
                bVar2.f49118a.removeView(bVar2.f49119b);
            }
            b bVar3 = b.this;
            bVar3.f49118a = null;
            bVar3.f49119b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbstractMainComponentView.java */
    /* renamed from: n7.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0639b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f49128a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f49129b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Exception f49130c;

        /* compiled from: AbstractMainComponentView.java */
        /* renamed from: n7.b$b$a */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Animator animator = b.this.f49121d;
                if (animator != null) {
                    animator.cancel();
                }
                RunnableC0639b runnableC0639b = RunnableC0639b.this;
                Animator n10 = b.this.n(runnableC0639b.f49128a);
                RunnableC0639b.this.f49128a.setVisibility(0);
                n10.start();
                b.this.f49121d = n10;
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = b.this.f49126i;
                if (bVar != null) {
                    bVar.j(b.this);
                }
            }
        }

        RunnableC0639b(View view, Context context, Exception exc) {
            this.f49128a = view;
            this.f49129b = context;
            this.f49130c = exc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f49128a.setVisibility(8);
                b bVar = b.this;
                bVar.v(this.f49129b, this.f49128a, bVar.f49122e);
                b.this.f49122e.C();
                b.this.f49124g = true;
                b.this.A();
                this.f49128a.post(new a());
            } catch (Exception e10) {
                o6.a.h(this.f49130c.initCause(e10));
                to.c.d().m(new j("Unable to create bottom panel"));
            }
        }
    }

    /* compiled from: AbstractMainComponentView.java */
    /* loaded from: classes2.dex */
    public static class c extends RelativeLayout implements a.e {

        /* renamed from: a  reason: collision with root package name */
        private final b f49133a;

        public c(b bVar, Context context, int i10) {
            super(context);
            this.f49133a = bVar;
            new n.a(getContext()).a(i10, this, this);
        }

        @Override // n.a.e
        public void a(View view, int i10, ViewGroup viewGroup) {
            viewGroup.addView(view);
            this.f49133a.l(getContext(), this);
        }

        public n7.a getTool() {
            return this.f49133a.f49122e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.f49133a.x();
            b bVar = this.f49133a;
            bVar.f49119b = null;
            bVar.f49118a = null;
        }
    }

    public void B(View view, String str) {
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_view_container);
        ImageView imageView = (ImageView) view.findViewById(R.id.component_help_button);
        if (imageView != null) {
            imageView.setImageDrawable(k2.o(CommunityMaterial.Icon2.cmd_help_circle, 28).k(com.lufick.globalappsmodule.theme.b.f30222f));
            bb.g((Activity) imageView.getContext(), str, null, imageView, null);
            if (imageView.getVisibility() == 0 && shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
        }
    }

    public void D(int i10) {
        n nVar = this.f49125h;
        if (nVar != null) {
            nVar.X(i10);
        }
    }

    public final View k(ViewGroup viewGroup) {
        this.f49126i = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(viewGroup.getContext());
        this.f49120c = viewGroup.getResources().getDisplayMetrics().density;
        this.f49123f = true;
        this.f49118a = viewGroup;
        if (this.f49119b == null) {
            this.f49119b = new c(this, viewGroup.getContext(), r());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            this.f49119b.setLayoutParams(layoutParams);
        }
        if (this.f49119b.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f49119b.getParent()).removeView(this.f49119b);
        }
        viewGroup.addView(this.f49119b);
        this.f49119b.setVisibility(4);
        return this.f49119b;
    }

    protected final void l(Context context, View view) {
        view.post(new RunnableC0639b(view, context, new Exception("Unable to attach panel " + p().toString())));
    }

    protected abstract Animator m(View view);

    protected abstract Animator n(View view);

    public final void o(boolean z10) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = this.f49126i;
        if (bVar != null) {
            bVar.l(this);
        }
        this.f49123f = false;
        if (this.f49118a != null) {
            this.f49119b.postDelayed(new a(), w(this.f49119b, z10));
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onMassageEvent(k0 k0Var) {
        z();
    }

    public JSONObject p() {
        String name;
        String name2;
        try {
            JSONObject jSONObject = new JSONObject();
            ViewGroup viewGroup = this.f49118a;
            String str = "null";
            if (viewGroup == null) {
                name = "null";
            } else {
                name = viewGroup.getClass().getName();
            }
            jSONObject.put("parentView", name);
            c cVar = this.f49119b;
            if (cVar == null) {
                name2 = "null";
            } else {
                name2 = cVar.getClass().getName();
            }
            jSONObject.put("toolView", name2);
            ToolClass toolclass = this.f49122e;
            if (toolclass != null) {
                str = toolclass.getClass().getName();
            }
            jSONObject.put("tool", str);
            jSONObject.put("isActivated", this.f49123f);
            jSONObject.put("isInited", this.f49124g);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("AbstractMainComponentView", jSONObject);
            return jSONObject2;
        } catch (Exception e10) {
            o6.a.h(e10);
            return new JSONObject();
        }
    }

    public to.c q() {
        return this.f49126i.c();
    }

    protected abstract int r();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void s(ToolClass toolclass) {
        this.f49122e = toolclass;
    }

    public boolean t() {
        if (this.f49119b != null && this.f49123f) {
            return true;
        }
        return false;
    }

    public boolean u() {
        if (this.f49119b != null && this.f49124g) {
            return true;
        }
        return false;
    }

    protected int w(View view, boolean z10) {
        if (!z10) {
            this.f49122e.G();
        }
        D(-1);
        Animator animator = this.f49121d;
        if (animator != null) {
            animator.cancel();
        }
        if (this.f49124g) {
            try {
                animator = m(view);
                animator.start();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        this.f49121d = animator;
        this.f49124g = false;
        if (animator == null) {
            return 0;
        }
        return (int) animator.getDuration();
    }

    protected abstract void x();

    @l(threadMode = ThreadMode.MAIN)
    public void onMassageEvent(j0 j0Var) {
        y();
    }

    public void A() {
    }

    public void y() {
    }

    public void z() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(Context context, View view, ToolClass toolclass) {
    }
}
