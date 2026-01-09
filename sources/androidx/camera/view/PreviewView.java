package androidx.camera.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.core.d1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.n1;
import androidx.camera.core.s1;
import androidx.camera.core.t2;
import androidx.camera.core.u2;
import androidx.camera.core.z1;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.camera.view.m;
import androidx.core.view.g1;
import androidx.lifecycle.LiveData;
import com.ironsource.b9;
import java.util.concurrent.atomic.AtomicReference;
import n0.a;
/* loaded from: classes.dex */
public final class PreviewView extends FrameLayout {

    /* renamed from: o  reason: collision with root package name */
    private static final ImplementationMode f3479o = ImplementationMode.PERFORMANCE;

    /* renamed from: a  reason: collision with root package name */
    ImplementationMode f3480a;

    /* renamed from: b  reason: collision with root package name */
    m f3481b;

    /* renamed from: c  reason: collision with root package name */
    final q f3482c;

    /* renamed from: d  reason: collision with root package name */
    final f f3483d;

    /* renamed from: e  reason: collision with root package name */
    boolean f3484e;

    /* renamed from: f  reason: collision with root package name */
    final androidx.lifecycle.t<StreamState> f3485f;

    /* renamed from: g  reason: collision with root package name */
    final AtomicReference<e> f3486g;

    /* renamed from: h  reason: collision with root package name */
    n f3487h;

    /* renamed from: i  reason: collision with root package name */
    private final n0.a f3488i;

    /* renamed from: j  reason: collision with root package name */
    androidx.camera.core.impl.w f3489j;

    /* renamed from: k  reason: collision with root package name */
    private MotionEvent f3490k;

    /* renamed from: l  reason: collision with root package name */
    private final b f3491l;

    /* renamed from: m  reason: collision with root package name */
    private final View.OnLayoutChangeListener f3492m;

    /* renamed from: n  reason: collision with root package name */
    final z1.c f3493n;

    /* loaded from: classes.dex */
    public enum ImplementationMode {
        PERFORMANCE(0),
        COMPATIBLE(1);
        
        private final int mId;

        ImplementationMode(int i10) {
            this.mId = i10;
        }

        static ImplementationMode fromId(int i10) {
            ImplementationMode[] values;
            for (ImplementationMode implementationMode : values()) {
                if (implementationMode.mId == i10) {
                    return implementationMode;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        int getId() {
            return this.mId;
        }
    }

    /* loaded from: classes.dex */
    public enum ScaleType {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);
        
        private final int mId;

        ScaleType(int i10) {
            this.mId = i10;
        }

        static ScaleType fromId(int i10) {
            ScaleType[] values;
            for (ScaleType scaleType : values()) {
                if (scaleType.mId == i10) {
                    return scaleType;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        int getId() {
            return this.mId;
        }
    }

    /* loaded from: classes.dex */
    public enum StreamState {
        IDLE,
        STREAMING
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements z1.c {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(t2 t2Var) {
            PreviewView.this.f3493n.a(t2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(CameraInternal cameraInternal, t2 t2Var, t2.h hVar) {
            boolean z10;
            PreviewView previewView;
            m mVar;
            n1.a("PreviewView", "Preview transformation info updated. " + hVar);
            Integer valueOf = Integer.valueOf(cameraInternal.j().d());
            if (valueOf == null) {
                n1.l("PreviewView", "The lens facing is null, probably an external.");
            } else if (valueOf.intValue() != 0) {
                z10 = false;
                PreviewView.this.f3483d.r(hVar, t2Var.o(), z10);
                if (hVar.d() == -1 && ((mVar = (previewView = PreviewView.this).f3481b) == null || !(mVar instanceof u))) {
                    previewView.f3484e = false;
                } else {
                    PreviewView.this.f3484e = true;
                }
                PreviewView.this.e();
            }
            z10 = true;
            PreviewView.this.f3483d.r(hVar, t2Var.o(), z10);
            if (hVar.d() == -1) {
            }
            PreviewView.this.f3484e = true;
            PreviewView.this.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(e eVar, CameraInternal cameraInternal) {
            if (i.a(PreviewView.this.f3486g, eVar, null)) {
                eVar.l(StreamState.IDLE);
            }
            eVar.f();
            cameraInternal.n().b(eVar);
        }

        @Override // androidx.camera.core.z1.c
        public void a(final t2 t2Var) {
            m uVar;
            if (!y.l.c()) {
                androidx.core.content.b.getMainExecutor(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.a.this.e(t2Var);
                    }
                });
                return;
            }
            n1.a("PreviewView", "Surface requested by Preview.");
            final CameraInternal l10 = t2Var.l();
            PreviewView.this.f3489j = l10.j();
            PreviewView.this.f3487h.e(l10.e().d());
            t2Var.C(androidx.core.content.b.getMainExecutor(PreviewView.this.getContext()), new t2.i() { // from class: androidx.camera.view.k
                @Override // androidx.camera.core.t2.i
                public final void a(t2.h hVar) {
                    PreviewView.a.this.f(l10, t2Var, hVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.f(previewView.f3481b, t2Var, previewView.f3480a)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.g(t2Var, previewView2.f3480a)) {
                    PreviewView previewView3 = PreviewView.this;
                    uVar = new b0(previewView3, previewView3.f3483d);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    uVar = new u(previewView4, previewView4.f3483d);
                }
                previewView2.f3481b = uVar;
            }
            androidx.camera.core.impl.w j10 = l10.j();
            PreviewView previewView5 = PreviewView.this;
            final e eVar = new e(j10, previewView5.f3485f, previewView5.f3481b);
            PreviewView.this.f3486g.set(eVar);
            l10.n().a(androidx.core.content.b.getMainExecutor(PreviewView.this.getContext()), eVar);
            PreviewView.this.f3481b.g(t2Var, new m.a() { // from class: androidx.camera.view.l
                @Override // androidx.camera.view.m.a
                public final void a() {
                    PreviewView.a.this.g(eVar, l10);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.f3482c) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.f3482c);
            }
            PreviewView.this.getClass();
        }
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(boolean z10) {
        y.l.a();
        getViewPort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean z10;
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            e();
            b(true);
        }
    }

    static boolean f(m mVar, t2 t2Var, ImplementationMode implementationMode) {
        if ((mVar instanceof u) && !g(t2Var, implementationMode)) {
            return true;
        }
        return false;
    }

    static boolean g(t2 t2Var, ImplementationMode implementationMode) {
        boolean z10;
        boolean equals = t2Var.l().j().j().equals("androidx.camera.camera2.legacy");
        if (androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (Build.VERSION.SDK_INT <= 24 || equals || z10) {
            return true;
        }
        int ordinal = implementationMode.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + implementationMode);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService(b9.h.f23614d);
    }

    private d1.i getScreenFlashInternal() {
        return this.f3482c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int ordinal = getScaleType().ordinal();
        if (ordinal != 0) {
            int i10 = 1;
            if (ordinal != 1) {
                i10 = 2;
                if (ordinal != 2) {
                    i10 = 3;
                    if (ordinal != 3 && ordinal != 4 && ordinal != 5) {
                        throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                    }
                }
            }
            return i10;
        }
        return 0;
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f3491l, new Handler(Looper.getMainLooper()));
    }

    private void i() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f3491l);
    }

    private void setScreenFlashUiInfo(d1.i iVar) {
        n1.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public u2 c(int i10) {
        y.l.a();
        if (getWidth() != 0 && getHeight() != 0) {
            return new u2.a(new Rational(getWidth(), getHeight()), i10).c(getViewPortScaleType()).b(getLayoutDirection()).a();
        }
        return null;
    }

    void e() {
        y.l.a();
        if (this.f3481b != null) {
            j();
            this.f3481b.h();
        }
        this.f3487h.d(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public Bitmap getBitmap() {
        y.l.a();
        m mVar = this.f3481b;
        if (mVar == null) {
            return null;
        }
        return mVar.a();
    }

    public androidx.camera.view.a getController() {
        y.l.a();
        return null;
    }

    public ImplementationMode getImplementationMode() {
        y.l.a();
        return this.f3480a;
    }

    public s1 getMeteringPointFactory() {
        y.l.a();
        return this.f3487h;
    }

    public p0.a getOutputTransform() {
        Matrix matrix;
        y.l.a();
        try {
            matrix = this.f3483d.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrix = null;
        }
        Rect i10 = this.f3483d.i();
        if (matrix != null && i10 != null) {
            matrix.preConcat(y.m.b(i10));
            if (this.f3481b instanceof b0) {
                matrix.postConcat(getMatrix());
            } else if (!getMatrix().isIdentity()) {
                n1.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
            }
            return new p0.a(matrix, new Size(i10.width(), i10.height()));
        }
        n1.a("PreviewView", "Transform info is not ready");
        return null;
    }

    public LiveData<StreamState> getPreviewStreamState() {
        return this.f3485f;
    }

    public ScaleType getScaleType() {
        y.l.a();
        return this.f3483d.g();
    }

    public d1.i getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        y.l.a();
        if (getWidth() != 0 && getHeight() != 0) {
            return this.f3483d.h(new Size(getWidth(), getHeight()), getLayoutDirection());
        }
        return null;
    }

    public z1.c getSurfaceProvider() {
        y.l.a();
        return this.f3493n;
    }

    public u2 getViewPort() {
        y.l.a();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    void j() {
        Display display;
        androidx.camera.core.impl.w wVar;
        if (this.f3484e && (display = getDisplay()) != null && (wVar = this.f3489j) != null) {
            this.f3483d.o(wVar.k(display.getRotation()), display.getRotation());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
        addOnLayoutChangeListener(this.f3492m);
        m mVar = this.f3481b;
        if (mVar != null) {
            mVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f3492m);
        m mVar = this.f3481b;
        if (mVar != null) {
            mVar.e();
        }
        i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.f3490k = null;
        return super.performClick();
    }

    public void setController(androidx.camera.view.a aVar) {
        y.l.a();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(ImplementationMode implementationMode) {
        y.l.a();
        this.f3480a = implementationMode;
        ImplementationMode implementationMode2 = ImplementationMode.PERFORMANCE;
    }

    public void setScaleType(ScaleType scaleType) {
        y.l.a();
        this.f3483d.q(scaleType);
        e();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.f3482c.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        y.l.a();
        this.f3482c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        ImplementationMode implementationMode = f3479o;
        this.f3480a = implementationMode;
        f fVar = new f();
        this.f3483d = fVar;
        this.f3484e = true;
        this.f3485f = new androidx.lifecycle.t<>(StreamState.IDLE);
        this.f3486g = new AtomicReference<>();
        this.f3487h = new n(fVar);
        this.f3491l = new b();
        this.f3492m = new View.OnLayoutChangeListener() { // from class: androidx.camera.view.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                PreviewView.this.d(view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f3493n = new a();
        y.l.a();
        Resources.Theme theme = context.getTheme();
        int[] iArr = R$styleable.PreviewView;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        g1.n0(this, context, iArr, attributeSet, obtainStyledAttributes, i10, i11);
        try {
            setScaleType(ScaleType.fromId(obtainStyledAttributes.getInteger(R$styleable.PreviewView_scaleType, fVar.g().getId())));
            setImplementationMode(ImplementationMode.fromId(obtainStyledAttributes.getInteger(R$styleable.PreviewView_implementationMode, implementationMode.getId())));
            obtainStyledAttributes.recycle();
            this.f3488i = new n0.a(context, new a.b() { // from class: androidx.camera.view.h
            });
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.b.getColor(getContext(), 17170444));
            }
            q qVar = new q(context);
            this.f3482c = qVar;
            qVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements DisplayManager.DisplayListener {
        b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            Display display = PreviewView.this.getDisplay();
            if (display != null && display.getDisplayId() == i10) {
                PreviewView.this.e();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
