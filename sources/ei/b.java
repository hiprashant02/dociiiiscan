package ei;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.g1;
import com.tapadoo.alerter.R$anim;
import com.tapadoo.alerter.R$dimen;
import com.tapadoo.alerter.R$id;
import com.tapadoo.alerter.R$layout;
import ei.g;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
import xj.j;
import xj.l;
/* compiled from: Alert.kt */
/* loaded from: classes3.dex */
public final class b extends FrameLayout implements View.OnClickListener, Animation.AnimationListener, g.a {

    /* renamed from: y  reason: collision with root package name */
    public static final a f42062y = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private ei.f f42063a;

    /* renamed from: b  reason: collision with root package name */
    private ei.e f42064b;

    /* renamed from: c  reason: collision with root package name */
    private Animation f42065c;

    /* renamed from: d  reason: collision with root package name */
    private Animation f42066d;

    /* renamed from: e  reason: collision with root package name */
    private long f42067e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f42068f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f42069g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f42070h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f42071i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f42072j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f42073k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f42074l;

    /* renamed from: m  reason: collision with root package name */
    private Runnable f42075m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f42076n;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<Button> f42077o;

    /* renamed from: p  reason: collision with root package name */
    private Typeface f42078p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f42079q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f42080r;

    /* renamed from: s  reason: collision with root package name */
    private Uri f42081s;

    /* renamed from: t  reason: collision with root package name */
    private int f42082t;

    /* renamed from: u  reason: collision with root package name */
    private final j f42083u;

    /* renamed from: v  reason: collision with root package name */
    private final j f42084v;

    /* renamed from: w  reason: collision with root package name */
    private final j f42085w;

    /* renamed from: x  reason: collision with root package name */
    private HashMap f42086x;

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: Alert.kt */
    /* renamed from: ei.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static final class C0520b extends s implements jk.a<Display> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Context f42087e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0520b(Context context) {
            super(0);
            this.f42087e = context;
        }

        @Override // jk.a
        /* renamed from: b */
        public final Display invoke() {
            Display display;
            if (Build.VERSION.SDK_INT >= 30) {
                display = this.f42087e.getDisplay();
                return display;
            }
            Object systemService = this.f42087e.getApplicationContext().getSystemService("window");
            if (systemService != null) {
                return ((WindowManager) systemService).getDefaultDisplay();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
    }

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    public static final class c implements g.a {
        c() {
        }

        @Override // ei.g.a
        public void a(View view) {
            r.g(view, "view");
            b.this.k();
        }

        @Override // ei.g.a
        public void b(View view, boolean z10) {
            r.g(view, "view");
        }

        @Override // ei.g.a
        public boolean c() {
            return true;
        }
    }

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    public static final class d implements Animation.AnimationListener {
        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            r.g(animation, "animation");
            b.this.k();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            r.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            r.g(animation, "animation");
            b bVar = b.this;
            int i10 = R$id.llAlertBackground;
            LinearLayout linearLayout = (LinearLayout) bVar.d(i10);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(null);
            }
            LinearLayout linearLayout2 = (LinearLayout) b.this.d(i10);
            if (linearLayout2 != null) {
                linearLayout2.setClickable(false);
            }
        }
    }

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    static final class e extends s implements jk.a<View> {
        e() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final View invoke() {
            return b.this.findViewById(R$id.vAlertContentContainer);
        }
    }

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    static final class f extends s implements jk.a<Integer> {
        f() {
            super(0);
        }

        public final int b() {
            return (b.this.getPhysicalScreenHeight() - b.this.getUsableScreenHeight()) - b.this.getCutoutsHeight();
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(b());
        }
    }

    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    public static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (b.this.getParent() != null) {
                    try {
                        ViewParent parent = b.this.getParent();
                        if (parent != null) {
                            ((ViewGroup) parent).removeView(b.this);
                            ei.e onHideListener$alerter_release = b.this.getOnHideListener$alerter_release();
                            if (onHideListener$alerter_release != null) {
                                onHideListener$alerter_release.a();
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    } catch (Exception unused) {
                        Log.e(g.class.getSimpleName(), "Cannot remove from parent layout");
                    }
                }
            } catch (Exception e10) {
                Log.e(g.class.getSimpleName(), Log.getStackTraceString(e10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Alert.kt */
    /* loaded from: classes3.dex */
    public static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.j();
        }
    }

    public /* synthetic */ b(Context context, int i10, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.j jVar) {
        this(context, i10, (i12 & 4) != 0 ? null : attributeSet, (i12 & 8) != 0 ? 0 : i11);
    }

    private final Display getCurrentDisplay() {
        return (Display) this.f42084v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        r0 = r0.getDisplayCutout();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
        r0 = r0.getCutout();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getCutoutsHeight() {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L1e
            android.view.Display r0 = r3.getCurrentDisplay()
            if (r0 == 0) goto L37
            android.view.DisplayCutout r0 = ei.a.a(r0)
            if (r0 == 0) goto L37
            int r1 = androidx.core.view.t.a(r0)
            int r0 = androidx.core.view.r.a(r0)
        L1b:
            int r2 = r1 + r0
            goto L37
        L1e:
            r1 = 28
            if (r0 < r1) goto L37
            android.view.WindowInsets r0 = r3.getRootWindowInsets()
            if (r0 == 0) goto L37
            android.view.DisplayCutout r0 = androidx.core.view.e4.a(r0)
            if (r0 == 0) goto L37
            int r1 = androidx.core.view.t.a(r0)
            int r0 = androidx.core.view.r.a(r0)
            goto L1b
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ei.b.getCutoutsHeight():int");
    }

    private final int getNavigationBarHeight() {
        return ((Number) this.f42085w.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPhysicalScreenHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display currentDisplay = getCurrentDisplay();
        if (currentDisplay != null) {
            currentDisplay.getRealMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getUsableScreenHeight() {
        Resources system = Resources.getSystem();
        r.f(system, "Resources.getSystem()");
        return system.getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        try {
            this.f42066d.setAnimationListener(new d());
            startAnimation(this.f42066d);
        } catch (Exception e10) {
            Log.e(b.class.getSimpleName(), Log.getStackTraceString(e10));
        }
    }

    private final void l() {
        if (!this.f42070h) {
            h hVar = new h();
            this.f42075m = hVar;
            postDelayed(hVar, this.f42067e);
        }
    }

    @Override // ei.g.a
    public void a(View view) {
        r.g(view, "view");
        FrameLayout frameLayout = (FrameLayout) d(R$id.flClickShield);
        if (frameLayout != null) {
            frameLayout.removeView((LinearLayout) d(R$id.llAlertBackground));
        }
    }

    @Override // ei.g.a
    public void b(View view, boolean z10) {
        r.g(view, "view");
        if (z10) {
            removeCallbacks(this.f42075m);
        } else {
            l();
        }
    }

    @Override // ei.g.a
    public boolean c() {
        return this.f42076n;
    }

    public View d(int i10) {
        if (this.f42086x == null) {
            this.f42086x = new HashMap();
        }
        View view = (View) this.f42086x.get(Integer.valueOf(i10));
        if (view == null) {
            View findViewById = findViewById(i10);
            this.f42086x.put(Integer.valueOf(i10), findViewById);
            return findViewById;
        }
        return view;
    }

    public final Typeface getButtonTypeFace() {
        return this.f42078p;
    }

    public final int getContentGravity() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = (LinearLayout) d(R$id.llAlertBackground);
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    public final long getDuration$alerter_release() {
        return this.f42067e;
    }

    public final Animation getEnterAnimation$alerter_release() {
        return this.f42065c;
    }

    public final Animation getExitAnimation$alerter_release() {
        return this.f42066d;
    }

    public final View getLayoutContainer() {
        return (View) this.f42083u.getValue();
    }

    public final int getLayoutGravity() {
        return this.f42082t;
    }

    public final ei.e getOnHideListener$alerter_release() {
        return this.f42064b;
    }

    public final TextView getText() {
        AppCompatTextView tvText = (AppCompatTextView) d(R$id.tvText);
        r.f(tvText, "tvText");
        return tvText;
    }

    public final TextView getTitle() {
        AppCompatTextView tvTitle = (AppCompatTextView) d(R$id.tvTitle);
        r.f(tvTitle, "tvTitle");
        return tvTitle;
    }

    public final void i() {
        LinearLayout it2 = (LinearLayout) d(R$id.llAlertBackground);
        r.f(it2, "it");
        it2.setOnTouchListener(new ei.g(it2, new c()));
    }

    public final void k() {
        clearAnimation();
        setVisibility(8);
        postDelayed(new g(), 100);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        r.g(animation, "animation");
        ei.f fVar = this.f42063a;
        if (fVar != null) {
            fVar.a();
        }
        l();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        r.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        r.g(animation, "animation");
        if (!isInEditMode()) {
            setVisibility(0);
            if (this.f42080r) {
                performHapticFeedback(1);
            }
            if (this.f42081s != null) {
                RingtoneManager.getRingtone(getContext(), this.f42081s).play();
            }
            if (this.f42071i) {
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) d(R$id.ivIcon);
                if (appCompatImageView3 != null) {
                    appCompatImageView3.setVisibility(4);
                }
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) d(R$id.ivRightIcon);
                if (appCompatImageView4 != null) {
                    appCompatImageView4.setVisibility(4);
                }
                ProgressBar progressBar = (ProgressBar) d(R$id.pbProgress);
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.f42068f) {
                int i10 = R$id.ivIcon;
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) d(i10);
                if (appCompatImageView5 != null) {
                    appCompatImageView5.setVisibility(0);
                }
                if (this.f42069g && (appCompatImageView2 = (AppCompatImageView) d(i10)) != null) {
                    appCompatImageView2.startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.alerter_pulse));
                }
            } else {
                FrameLayout frameLayout = (FrameLayout) d(R$id.flIconContainer);
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
            if (this.f42072j) {
                int i11 = R$id.ivRightIcon;
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) d(i11);
                if (appCompatImageView6 != null) {
                    appCompatImageView6.setVisibility(0);
                }
                if (this.f42074l && (appCompatImageView = (AppCompatImageView) d(i11)) != null) {
                    appCompatImageView.startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.alerter_pulse));
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = (FrameLayout) d(R$id.flRightIconContainer);
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Drawable b10;
        super.onAttachedToWindow();
        LinearLayout linearLayout = (LinearLayout) d(R$id.llAlertBackground);
        if (!this.f42073k) {
            b10 = null;
        } else {
            Context context = linearLayout.getContext();
            r.f(context, "context");
            b10 = fi.a.b(context);
        }
        linearLayout.setForeground(b10);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            int i10 = this.f42082t;
            ((FrameLayout.LayoutParams) layoutParams).gravity = i10;
            if (i10 != 48) {
                linearLayout.setPadding(linearLayout.getPaddingLeft(), fi.a.a(this, R$dimen.alerter_padding_default), linearLayout.getPaddingRight(), fi.a.a(this, R$dimen.alerter_alert_padding));
            }
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (this.f42082t != 48) {
                    marginLayoutParams.bottomMargin = getNavigationBarHeight();
                }
                this.f42065c.setAnimationListener(this);
                setAnimation(this.f42065c);
                for (Button button : this.f42077o) {
                    Typeface typeface = this.f42078p;
                    if (typeface != null) {
                        button.setTypeface(typeface);
                    }
                    ((LinearLayout) d(R$id.llButtonContainer)).addView(button);
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        r.g(v10, "v");
        if (this.f42076n) {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f42065c.setAnimationListener(null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (!this.f42079q) {
            this.f42079q = true;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = fi.a.a(this, R$dimen.alerter_alert_negative_margin_top);
                if (Build.VERSION.SDK_INT >= 28) {
                    LinearLayout linearLayout = (LinearLayout) d(R$id.llAlertBackground);
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop() + (fi.a.c(this) / 2), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        r.g(event, "event");
        super.performClick();
        return super.onTouchEvent(event);
    }

    public final void setAlertBackgroundColor(int i10) {
        ((LinearLayout) d(R$id.llAlertBackground)).setBackgroundColor(i10);
    }

    public final void setAlertBackgroundDrawable(Drawable drawable) {
        r.g(drawable, "drawable");
        g1.t0((LinearLayout) d(R$id.llAlertBackground), drawable);
    }

    public final void setAlertBackgroundResource(int i10) {
        ((LinearLayout) d(R$id.llAlertBackground)).setBackgroundResource(i10);
    }

    public final void setBackgroundElevation(float f10) {
        LinearLayout llAlertBackground = (LinearLayout) d(R$id.llAlertBackground);
        r.f(llAlertBackground, "llAlertBackground");
        llAlertBackground.setElevation(f10);
    }

    public final void setButtonTypeFace(Typeface typeface) {
        this.f42078p = typeface;
    }

    public final void setContentGravity(int i10) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(R$id.tvTitle);
        LinearLayout.LayoutParams layoutParams3 = null;
        if (appCompatTextView != null) {
            layoutParams = appCompatTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams4 != null) {
            layoutParams4.gravity = i10;
        }
        int i11 = R$id.tvText;
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) d(i11);
        if (appCompatTextView2 != null) {
            layoutParams2 = appCompatTextView2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams3 = layoutParams2;
        }
        LinearLayout.LayoutParams layoutParams5 = layoutParams3;
        if (layoutParams5 != null) {
            layoutParams5.gravity = i10;
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) d(i11);
        if (appCompatTextView3 != null) {
            appCompatTextView3.setLayoutParams(layoutParams5);
        }
    }

    public final void setDismissible(boolean z10) {
        this.f42076n = z10;
    }

    public final void setDuration$alerter_release(long j10) {
        this.f42067e = j10;
    }

    public final void setEnableInfiniteDuration(boolean z10) {
        this.f42070h = z10;
    }

    public final void setEnableProgress(boolean z10) {
        this.f42071i = z10;
    }

    public final void setEnterAnimation$alerter_release(Animation animation) {
        r.g(animation, "<set-?>");
        this.f42065c = animation;
    }

    public final void setExitAnimation$alerter_release(Animation animation) {
        r.g(animation, "<set-?>");
        this.f42066d = animation;
    }

    public final void setIcon(int i10) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(g.a.b(getContext(), i10));
        }
    }

    public final void setIconColorFilter(int i10) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(i10);
        }
    }

    public final void setIconPixelSize(int i10) {
        int i11 = R$id.ivIcon;
        AppCompatImageView ivIcon = (AppCompatImageView) d(i11);
        r.f(ivIcon, "ivIcon");
        AppCompatImageView ivIcon2 = (AppCompatImageView) d(i11);
        r.f(ivIcon2, "ivIcon");
        ViewGroup.LayoutParams layoutParams = ivIcon2.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        setMinimumWidth(i10);
        setMinimumHeight(i10);
        e0 e0Var = e0.f54843a;
        ivIcon.setLayoutParams(layoutParams);
    }

    public final void setIconSize(int i10) {
        setIconPixelSize(fi.a.a(this, i10));
    }

    public final void setLayoutGravity(int i10) {
        if (i10 != 48) {
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.alerter_slide_in_from_bottom);
            r.f(loadAnimation, "AnimationUtils.loadAnima…ter_slide_in_from_bottom)");
            this.f42065c = loadAnimation;
            Animation loadAnimation2 = AnimationUtils.loadAnimation(getContext(), R$anim.alerter_slide_out_to_bottom);
            r.f(loadAnimation2, "AnimationUtils.loadAnima…rter_slide_out_to_bottom)");
            this.f42066d = loadAnimation2;
        }
        this.f42082t = i10;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        ((LinearLayout) d(R$id.llAlertBackground)).setOnClickListener(onClickListener);
    }

    public final void setOnHideListener$alerter_release(ei.e eVar) {
        this.f42064b = eVar;
    }

    public final void setOnShowListener(ei.f listener) {
        r.g(listener, "listener");
        this.f42063a = listener;
    }

    public final void setProgressColorInt(int i10) {
        Drawable progressDrawable;
        ProgressBar progressBar = (ProgressBar) d(R$id.pbProgress);
        if (progressBar != null && (progressDrawable = progressBar.getProgressDrawable()) != null) {
            progressDrawable.setColorFilter(new LightingColorFilter(-16777216, i10));
        }
    }

    public final void setProgressColorRes(int i10) {
        Drawable progressDrawable;
        ProgressBar progressBar = (ProgressBar) d(R$id.pbProgress);
        if (progressBar != null && (progressDrawable = progressBar.getProgressDrawable()) != null) {
            progressDrawable.setColorFilter(new LightingColorFilter(-16777216, androidx.core.content.b.getColor(getContext(), i10)));
        }
    }

    public final void setRightIcon(int i10) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivRightIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(g.a.b(getContext(), i10));
        }
    }

    public final void setRightIconColorFilter(int i10) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivRightIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(i10);
        }
    }

    public final void setRightIconPixelSize(int i10) {
        int i11 = R$id.ivRightIcon;
        AppCompatImageView ivRightIcon = (AppCompatImageView) d(i11);
        r.f(ivRightIcon, "ivRightIcon");
        AppCompatImageView ivRightIcon2 = (AppCompatImageView) d(i11);
        r.f(ivRightIcon2, "ivRightIcon");
        ViewGroup.LayoutParams layoutParams = ivRightIcon2.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        setMinimumWidth(i10);
        setMinimumHeight(i10);
        e0 e0Var = e0.f54843a;
        ivRightIcon.setLayoutParams(layoutParams);
    }

    public final void setRightIconPosition(int i10) {
        if (i10 == 48 || i10 == 17 || i10 == 16 || i10 == 80) {
            int i11 = R$id.flRightIconContainer;
            FrameLayout flRightIconContainer = (FrameLayout) d(i11);
            r.f(flRightIconContainer, "flRightIconContainer");
            FrameLayout flRightIconContainer2 = (FrameLayout) d(i11);
            r.f(flRightIconContainer2, "flRightIconContainer");
            ViewGroup.LayoutParams layoutParams = flRightIconContainer2.getLayoutParams();
            if (layoutParams != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = i10;
                e0 e0Var = e0.f54843a;
                flRightIconContainer.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
    }

    public final void setRightIconSize(int i10) {
        Context context = getContext();
        r.f(context, "context");
        setRightIconPixelSize(context.getResources().getDimensionPixelSize(i10));
    }

    public final void setSound(Uri uri) {
        this.f42081s = uri;
    }

    public final void setText(int i10) {
        String string = getContext().getString(i10);
        r.f(string, "context.getString(textId)");
        setText(string);
    }

    public final void setTextAppearance(int i10) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(R$id.tvText);
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public final void setTextTypeface(Typeface typeface) {
        r.g(typeface, "typeface");
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(R$id.tvText);
        if (appCompatTextView != null) {
            appCompatTextView.setTypeface(typeface);
        }
    }

    public final void setTitle(int i10) {
        String string = getContext().getString(i10);
        r.f(string, "context.getString(titleId)");
        setTitle(string);
    }

    public final void setTitleAppearance(int i10) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(R$id.tvTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i10);
        }
    }

    public final void setTitleTypeface(Typeface typeface) {
        r.g(typeface, "typeface");
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(R$id.tvTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setTypeface(typeface);
        }
    }

    public final void setVibrationEnabled(boolean z10) {
        this.f42080r = z10;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            r.f(childAt, "getChildAt(i)");
            childAt.setVisibility(i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, int i10, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j a10;
        j a11;
        j a12;
        r.g(context, "context");
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R$anim.alerter_slide_in_from_top);
        r.f(loadAnimation, "AnimationUtils.loadAnima…lerter_slide_in_from_top)");
        this.f42065c = loadAnimation;
        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R$anim.alerter_slide_out_to_top);
        r.f(loadAnimation2, "AnimationUtils.loadAnima…alerter_slide_out_to_top)");
        this.f42066d = loadAnimation2;
        this.f42067e = 3000L;
        this.f42068f = true;
        this.f42069g = true;
        this.f42073k = true;
        this.f42074l = true;
        this.f42076n = true;
        this.f42077o = new ArrayList<>();
        this.f42080r = true;
        this.f42082t = 48;
        a10 = l.a(new e());
        this.f42083u = a10;
        a11 = l.a(new C0520b(context));
        this.f42084v = a11;
        a12 = l.a(new f());
        this.f42085w = a12;
        View.inflate(context, R$layout.alerter_alert_view, this);
        int i12 = R$id.vAlertContentContainer;
        ViewStub vAlertContentContainer = (ViewStub) findViewById(i12);
        r.f(vAlertContentContainer, "vAlertContentContainer");
        vAlertContentContainer.setLayoutResource(i10);
        ((ViewStub) findViewById(i12)).inflate();
        setHapticFeedbackEnabled(true);
        g1.K0(this, Integer.MAX_VALUE);
        ((LinearLayout) d(R$id.llAlertBackground)).setOnClickListener(this);
    }

    public final void setIcon(Bitmap bitmap) {
        r.g(bitmap, "bitmap");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageBitmap(bitmap);
        }
    }

    public final void setIconColorFilter(ColorFilter colorFilter) {
        r.g(colorFilter, "colorFilter");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(colorFilter);
        }
    }

    public final void setRightIcon(Bitmap bitmap) {
        r.g(bitmap, "bitmap");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivRightIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageBitmap(bitmap);
        }
    }

    public final void setRightIconColorFilter(ColorFilter colorFilter) {
        r.g(colorFilter, "colorFilter");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivRightIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(colorFilter);
        }
    }

    public final void setText(CharSequence text) {
        r.g(text, "text");
        if (TextUtils.isEmpty(text)) {
            return;
        }
        int i10 = R$id.tvText;
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(i10);
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) d(i10);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(text);
        }
    }

    public final void setTitle(CharSequence title) {
        r.g(title, "title");
        if (TextUtils.isEmpty(title)) {
            return;
        }
        int i10 = R$id.tvTitle;
        AppCompatTextView appCompatTextView = (AppCompatTextView) d(i10);
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) d(i10);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(title);
        }
    }

    public final void setIcon(Drawable drawable) {
        r.g(drawable, "drawable");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setRightIcon(Drawable drawable) {
        r.g(drawable, "drawable");
        AppCompatImageView appCompatImageView = (AppCompatImageView) d(R$id.ivRightIcon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }
}
