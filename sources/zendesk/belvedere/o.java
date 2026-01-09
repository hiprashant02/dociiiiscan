package zendesk.belvedere;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.b;
import zendesk.belvedere.f;
import zendesk.belvedere.q;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageStreamUi.java */
/* loaded from: classes5.dex */
public class o extends PopupWindow implements l {

    /* renamed from: a  reason: collision with root package name */
    private final m f55986a;

    /* renamed from: b  reason: collision with root package name */
    private final zendesk.belvedere.f f55987b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f55988c;

    /* renamed from: d  reason: collision with root package name */
    private q f55989d;

    /* renamed from: e  reason: collision with root package name */
    private View f55990e;

    /* renamed from: f  reason: collision with root package name */
    private View f55991f;

    /* renamed from: g  reason: collision with root package name */
    private View f55992g;

    /* renamed from: h  reason: collision with root package name */
    private View f55993h;

    /* renamed from: i  reason: collision with root package name */
    private FloatingActionMenu f55994i;

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView f55995j;

    /* renamed from: k  reason: collision with root package name */
    private Toolbar f55996k;

    /* renamed from: l  reason: collision with root package name */
    private BottomSheetBehavior<View> f55997l;

    /* renamed from: m  reason: collision with root package name */
    private Activity f55998m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f55999a;

        a(boolean z10) {
            this.f55999a = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.f55999a) {
                o.this.f55997l.n0(4);
            } else {
                o.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class c implements q.d {
        c() {
        }

        @Override // zendesk.belvedere.q.d
        public void a(int i10) {
            if (i10 != o.this.f55997l.K()) {
                o.this.f55997l.i0(o.this.f55990e.getPaddingTop() + o.this.f55989d.getKeyboardHeight());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.this.f55986a.o();
            o.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class e implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56004a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f56005b;

        e(List list, Activity activity) {
            this.f56004a = list;
            this.f56005b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            boolean z12;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Iterator it2 = this.f56004a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    View findViewById = this.f56005b.findViewById(((Integer) it2.next()).intValue());
                    if (findViewById != null) {
                        Rect rect = new Rect();
                        findViewById.getGlobalVisibleRect(rect);
                        z10 = false;
                        if (rawX >= rect.left && rawX <= rect.right) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (rawY >= rect.top && rawY <= rect.bottom) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z11 && z12) {
                            this.f56005b.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
                            break;
                        }
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                o.this.dismiss();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Window f56007a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ValueAnimator f56008b;

        f(Window window, ValueAnimator valueAnimator) {
            this.f56007a = window;
            this.f56008b = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f56007a.setStatusBarColor(((Integer) this.f56008b.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class g extends CoordinatorLayout.c<View> {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f56010a;

        /* synthetic */ g(o oVar, boolean z10, a aVar) {
            this(z10);
        }

        private void a(int i10, float f10, int i11, View view) {
            float f11 = i10;
            float f12 = f11 - (f10 * f11);
            float f13 = i11;
            if (f12 <= f13) {
                z.g(o.this.getContentView(), true);
                view.setAlpha(1.0f - (f12 / f13));
                view.setY(f12);
            } else {
                z.g(o.this.getContentView(), false);
            }
            o.this.w(f10);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2.getId() == zendesk.belvedere.ui.R$id.bottom_sheet) {
                return true;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int height = coordinatorLayout.getHeight() - o.this.f55997l.K();
            float height2 = ((coordinatorLayout.getHeight() - view2.getY()) - o.this.f55997l.K()) / height;
            a(height, height2, g1.C(o.this.f55996k), view);
            if (this.f56010a) {
                o.this.f55986a.k(coordinatorLayout.getHeight(), height, height2);
                return true;
            }
            return true;
        }

        private g(boolean z10) {
            this.f56010a = z10;
        }
    }

    private o(Activity activity, View view, zendesk.belvedere.e eVar, b.c cVar) {
        super(view, -1, -1, false);
        setInputMethodMode(2);
        setFocusable(true);
        setTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOutsideTouchable(true);
        p(view);
        this.f55998m = activity;
        this.f55987b = new zendesk.belvedere.f();
        this.f55989d = eVar.t();
        this.f55988c = cVar.h();
        m mVar = new m(new j(view.getContext(), cVar), this, eVar);
        this.f55986a = mVar;
        mVar.i();
    }

    private void p(View view) {
        this.f55990e = view.findViewById(zendesk.belvedere.ui.R$id.bottom_sheet);
        this.f55991f = view.findViewById(zendesk.belvedere.ui.R$id.dismiss_area);
        this.f55995j = (RecyclerView) view.findViewById(zendesk.belvedere.ui.R$id.image_list);
        this.f55996k = (Toolbar) view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar);
        this.f55992g = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar_container);
        this.f55993h = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_compat_shadow);
        this.f55994i = (FloatingActionMenu) view.findViewById(zendesk.belvedere.ui.R$id.floating_action_menu);
    }

    private void q(boolean z10) {
        g1.x0(this.f55995j, this.f55990e.getContext().getResources().getDimensionPixelSize(zendesk.belvedere.ui.R$dimen.belvedere_bottom_sheet_elevation));
        BottomSheetBehavior<View> G = BottomSheetBehavior.G(this.f55990e);
        this.f55997l = G;
        G.u(new b());
        z.g(getContentView(), false);
        if (!z10) {
            this.f55997l.i0(this.f55990e.getPaddingTop() + this.f55989d.getKeyboardHeight());
            this.f55997l.n0(4);
            this.f55989d.setKeyboardHeightListener(new c());
        } else {
            this.f55997l.m0(true);
            this.f55997l.n0(3);
            q.k(this.f55998m);
        }
        this.f55995j.setClickable(true);
        this.f55990e.setVisibility(0);
    }

    private void r(FloatingActionMenu floatingActionMenu) {
        floatingActionMenu.setOnSendClickListener(new d());
    }

    private void s(Activity activity, List<Integer> list) {
        this.f55991f.setOnTouchListener(new e(list, activity));
    }

    private void t(zendesk.belvedere.f fVar) {
        this.f55995j.setLayoutManager(new StaggeredGridLayoutManager(this.f55990e.getContext().getResources().getInteger(zendesk.belvedere.ui.R$integer.belvedere_image_stream_column_count), 1));
        this.f55995j.setHasFixedSize(true);
        this.f55995j.setDrawingCacheEnabled(true);
        this.f55995j.setDrawingCacheQuality(1048576);
        androidx.recyclerview.widget.g gVar = new androidx.recyclerview.widget.g();
        gVar.setSupportsChangeAnimations(false);
        this.f55995j.setItemAnimator(gVar);
        this.f55995j.setAdapter(fVar);
    }

    private void u(boolean z10) {
        this.f55996k.setNavigationIcon(zendesk.belvedere.ui.R$drawable.belvedere_ic_close);
        this.f55996k.setNavigationContentDescription(zendesk.belvedere.ui.R$string.belvedere_toolbar_desc_collapse);
        this.f55996k.setBackgroundColor(-1);
        this.f55996k.setNavigationOnClickListener(new a(z10));
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) this.f55992g.getLayoutParams();
        if (fVar != null) {
            fVar.o(new g(this, !z10, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o v(Activity activity, ViewGroup viewGroup, zendesk.belvedere.e eVar, b.c cVar) {
        o oVar = new o(activity, LayoutInflater.from(activity).inflate(zendesk.belvedere.ui.R$layout.belvedere_image_stream, viewGroup, false), eVar, cVar);
        oVar.showAtLocation(viewGroup, 48, 0, 0);
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(float f10) {
        boolean z10;
        int color = this.f55996k.getResources().getColor(zendesk.belvedere.ui.R$color.belvedere_image_stream_status_bar_color);
        int a10 = z.a(this.f55996k.getContext(), zendesk.belvedere.ui.R$attr.colorPrimaryDark);
        if (f10 == 1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        Window window = this.f55998m.getWindow();
        if (z10) {
            if (window.getStatusBarColor() == a10) {
                ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(a10), Integer.valueOf(color));
                ofObject.setDuration(100L);
                ofObject.addUpdateListener(new f(window, ofObject));
                ofObject.start();
            }
        } else {
            window.setStatusBarColor(a10);
        }
        View decorView = window.getDecorView();
        if (z10) {
            decorView.setSystemUiVisibility(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        } else {
            decorView.setSystemUiVisibility(0);
        }
    }

    @Override // zendesk.belvedere.l
    public void a(int i10) {
        if (i10 == 0) {
            this.f55994i.g();
        } else {
            this.f55994i.l();
        }
    }

    @Override // zendesk.belvedere.l
    public void b(List<t> list, List<t> list2, boolean z10, boolean z11, f.b bVar) {
        if (!z10) {
            q.o(this.f55989d.getInputTrap());
        }
        ViewGroup.LayoutParams layoutParams = this.f55990e.getLayoutParams();
        layoutParams.height = -1;
        this.f55990e.setLayoutParams(layoutParams);
        if (z11) {
            this.f55987b.j(i.a(bVar));
        }
        this.f55987b.k(i.b(list, bVar, this.f55990e.getContext()));
        this.f55987b.l(list2);
        this.f55987b.notifyDataSetChanged();
    }

    @Override // zendesk.belvedere.l
    public void c(View.OnClickListener onClickListener) {
        FloatingActionMenu floatingActionMenu = this.f55994i;
        if (floatingActionMenu != null) {
            floatingActionMenu.c(zendesk.belvedere.ui.R$drawable.belvedere_ic_file, zendesk.belvedere.ui.R$id.belvedere_fam_item_documents, zendesk.belvedere.ui.R$string.belvedere_fam_desc_open_gallery, onClickListener);
        }
    }

    @Override // zendesk.belvedere.l
    public void d(View.OnClickListener onClickListener) {
        FloatingActionMenu floatingActionMenu = this.f55994i;
        if (floatingActionMenu != null) {
            floatingActionMenu.c(zendesk.belvedere.ui.R$drawable.belvedere_ic_collections, zendesk.belvedere.ui.R$id.belvedere_fam_item_google_photos, zendesk.belvedere.ui.R$string.belvedere_fam_desc_open_google_photos, onClickListener);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        w(0.0f);
        this.f55986a.g();
    }

    @Override // zendesk.belvedere.l
    public void e(int i10) {
        Toast.makeText(this.f55998m, i10, 0).show();
    }

    @Override // zendesk.belvedere.l
    public boolean f() {
        boolean z10;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        if (this.f55998m.isInMultiWindowMode() || this.f55998m.isInPictureInPictureMode()) {
            return true;
        }
        if (this.f55998m.getResources().getConfiguration().keyboard != 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f55998m.getSystemService("accessibility");
        if (accessibilityManager != null && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(47)) != null && enabledAccessibilityServiceList.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // zendesk.belvedere.l
    public void g(boolean z10) {
        t(this.f55987b);
        u(z10);
        q(z10);
        s(this.f55998m, this.f55988c);
        r(this.f55994i);
    }

    @Override // zendesk.belvedere.l
    public void h(s sVar, zendesk.belvedere.e eVar) {
        sVar.i(eVar);
    }

    @Override // zendesk.belvedere.l
    public void i(int i10) {
        if (i10 > 0) {
            this.f55996k.setTitle(String.format(Locale.getDefault(), "%s (%d)", this.f55998m.getString(zendesk.belvedere.ui.R$string.belvedere_image_stream_title), Integer.valueOf(i10)));
            return;
        }
        this.f55996k.setTitle(zendesk.belvedere.ui.R$string.belvedere_image_stream_title);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamUi.java */
    /* loaded from: classes5.dex */
    public class b extends BottomSheetBehavior.f {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            if (i10 == 5) {
                o.this.dismiss();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
        }
    }
}
