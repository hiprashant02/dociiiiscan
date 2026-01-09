package j6;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.cv.docscanner.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
/* compiled from: CustomMenuBottomSheetDialog.java */
/* loaded from: classes2.dex */
public class a extends com.google.android.material.bottomsheet.a implements k6.a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f46965a;

    /* renamed from: b  reason: collision with root package name */
    BottomSheetBehavior.f f46966b;

    /* renamed from: c  reason: collision with root package name */
    BottomSheetBehavior f46967c;

    /* renamed from: d  reason: collision with root package name */
    private k6.a f46968d;

    /* renamed from: e  reason: collision with root package name */
    private AppBarLayout f46969e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46970f;

    /* renamed from: g  reason: collision with root package name */
    boolean f46971g;

    /* renamed from: h  reason: collision with root package name */
    boolean f46972h;

    /* renamed from: i  reason: collision with root package name */
    boolean f46973i;

    /* renamed from: j  reason: collision with root package name */
    boolean f46974j;

    /* renamed from: k  reason: collision with root package name */
    DialogInterface.OnCancelListener f46975k;

    /* renamed from: l  reason: collision with root package name */
    CoordinatorLayout f46976l;

    /* renamed from: m  reason: collision with root package name */
    FrameLayout f46977m;

    /* renamed from: n  reason: collision with root package name */
    private BottomSheetBehavior.f f46978n;

    /* compiled from: CustomMenuBottomSheetDialog.java */
    /* renamed from: j6.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class ViewTreeObserver$OnGlobalLayoutListenerC0596a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0596a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a aVar = a.this;
            aVar.e(aVar.f46977m);
        }
    }

    /* compiled from: CustomMenuBottomSheetDialog.java */
    /* loaded from: classes2.dex */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.f46967c.n0(3);
            if (a.this.f46967c.L() == 2) {
                a aVar = a.this;
                if (aVar.f46971g) {
                    aVar.f46977m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
            a.this.f46971g = true;
        }
    }

    /* compiled from: CustomMenuBottomSheetDialog.java */
    /* loaded from: classes2.dex */
    class c extends BottomSheetBehavior.f {

        /* renamed from: a  reason: collision with root package name */
        int f46981a;

        c() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            BottomSheetBehavior.f fVar = a.this.f46966b;
            if (fVar != null) {
                fVar.b(view, f10);
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            DialogInterface.OnCancelListener onCancelListener;
            this.f46981a = i10;
            BottomSheetBehavior.f fVar = a.this.f46966b;
            if (fVar != null) {
                fVar.c(view, i10);
            }
            if (i10 == 5) {
                a.this.f46967c.Z(null);
                try {
                    a.super.dismiss();
                } catch (Exception unused) {
                }
                a aVar = a.this;
                if (!aVar.f46972h && !aVar.f46974j && !aVar.f46973i && (onCancelListener = aVar.f46975k) != null) {
                    onCancelListener.onCancel(aVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomMenuBottomSheetDialog.java */
    /* loaded from: classes2.dex */
    public class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f46983a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f46984b;

        d(View view, int i10) {
            this.f46983a = view;
            this.f46984b = i10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.f46983a.getHeight() > 0) {
                this.f46983a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                a.this.f46967c.i0(Math.max(this.f46983a.getHeight() / 2, this.f46984b));
            }
        }
    }

    public a(Context context, int i10) {
        super(context, i10);
        this.f46978n = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) fVar).topMargin = this.f46969e.getHeight();
        view.setLayoutParams(fVar);
    }

    private void g(View view) {
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R.dimen.bottomsheet_landscape_peek);
        if (view.getHeight() != 0) {
            this.f46967c.i0(Math.max(view.getHeight() / 2, dimensionPixelOffset));
        } else {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new d(view, dimensionPixelOffset));
        }
    }

    @Override // k6.a
    public void a(MenuItem menuItem) {
        if (!this.f46972h) {
            BottomSheetBehavior bottomSheetBehavior = this.f46967c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.n0(5);
            }
            k6.a aVar = this.f46968d;
            if (aVar != null) {
                aVar.a(menuItem);
            }
            this.f46972h = true;
        }
    }

    @Override // com.google.android.material.bottomsheet.a, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        this.f46973i = true;
        super.cancel();
    }

    @Override // androidx.appcompat.app.p, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f46974j = true;
        if (this.f46973i) {
            f();
        } else {
            super.dismiss();
        }
    }

    public void f() {
        BottomSheetBehavior bottomSheetBehavior = this.f46967c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.n0(5);
        }
    }

    @Override // com.google.android.material.bottomsheet.a
    public BottomSheetBehavior getBehavior() {
        return this.f46967c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.bottomsheet.a, androidx.activity.g, android.app.Dialog
    public void onStart() {
        super.onStart();
        this.f46977m = (FrameLayout) findViewById(R.id.design_bottom_sheet);
        if (findViewById(R.id.coordinator) != null) {
            this.f46976l = (CoordinatorLayout) findViewById(R.id.coordinator);
        }
        FrameLayout frameLayout = this.f46977m;
        if (frameLayout != null) {
            BottomSheetBehavior G = BottomSheetBehavior.G(frameLayout);
            this.f46967c = G;
            G.u(this.f46978n);
            try {
                if (this.f46965a) {
                    this.f46967c.n0(3);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            if (getContext().getResources().getBoolean(R.bool.tablet_landscape)) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) this.f46977m.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) fVar).width = getContext().getResources().getDimensionPixelSize(R.dimen.bottomsheet_width);
                this.f46977m.setLayoutParams(fVar);
            }
            AppBarLayout appBarLayout = this.f46969e;
            if (appBarLayout != null) {
                if (appBarLayout.getHeight() == 0) {
                    this.f46969e.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0596a());
                } else {
                    e(this.f46977m);
                }
            }
            if (this.f46970f) {
                this.f46977m.getViewTreeObserver().addOnGlobalLayoutListener(new b());
            } else if (getContext().getResources().getBoolean(R.bool.landscape)) {
                g(this.f46977m);
            }
        }
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
        this.f46975k = onCancelListener;
    }
}
