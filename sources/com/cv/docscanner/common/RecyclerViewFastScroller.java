package com.cv.docscanner.common;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import kotlin.NoWhenBranchMatchedException;
import sk.g0;
import sk.h0;
import sk.o1;
import sk.p0;
import sk.u0;
import xj.e0;
/* compiled from: RecyclerViewFastScroller.kt */
/* loaded from: classes2.dex */
public final class RecyclerViewFastScroller extends RelativeLayout {

    /* renamed from: u  reason: collision with root package name */
    public static final a f11943u = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private int f11944a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11945b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f11946c;

    /* renamed from: d  reason: collision with root package name */
    private int f11947d;

    /* renamed from: e  reason: collision with root package name */
    private int f11948e;

    /* renamed from: f  reason: collision with root package name */
    private FastScrollDirection f11949f;

    /* renamed from: g  reason: collision with root package name */
    private int f11950g;

    /* renamed from: h  reason: collision with root package name */
    private int f11951h;

    /* renamed from: i  reason: collision with root package name */
    private int f11952i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11953j;

    /* renamed from: k  reason: collision with root package name */
    private AppCompatImageView f11954k;

    /* renamed from: l  reason: collision with root package name */
    private LinearLayout f11955l;

    /* renamed from: m  reason: collision with root package name */
    private RecyclerView f11956m;

    /* renamed from: n  reason: collision with root package name */
    private Runnable f11957n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f11958o;

    /* renamed from: p  reason: collision with root package name */
    private HandleStateListener f11959p;

    /* renamed from: q  reason: collision with root package name */
    private int f11960q;

    /* renamed from: r  reason: collision with root package name */
    private o1 f11961r;

    /* renamed from: s  reason: collision with root package name */
    private final xj.j f11962s;

    /* renamed from: t  reason: collision with root package name */
    private final xj.j<Object> f11963t;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    public static final class FastScrollDirection {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ FastScrollDirection[] $VALUES;
        public static final a Companion;
        public static final FastScrollDirection HORIZONTAL = new FastScrollDirection("HORIZONTAL", 0, 1);
        public static final FastScrollDirection VERTICAL = new FastScrollDirection("VERTICAL", 1, 0);
        private final int value;

        /* compiled from: RecyclerViewFastScroller.kt */
        /* loaded from: classes2.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }
        }

        private static final /* synthetic */ FastScrollDirection[] $values() {
            return new FastScrollDirection[]{HORIZONTAL, VERTICAL};
        }

        static {
            FastScrollDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
            Companion = new a(null);
        }

        private FastScrollDirection(String str, int i10, int i11) {
            this.value = i11;
        }

        public static dk.a<FastScrollDirection> getEntries() {
            return $ENTRIES;
        }

        public static FastScrollDirection valueOf(String str) {
            return (FastScrollDirection) Enum.valueOf(FastScrollDirection.class, str);
        }

        public static FastScrollDirection[] values() {
            return (FastScrollDirection[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    @Keep
    /* loaded from: classes2.dex */
    public interface HandleStateListener {
        void onDragged(float f10, int i10);

        void onEngaged();

        void onReleased();
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    @Keep
    /* loaded from: classes2.dex */
    public interface OnPopupTextUpdate {
        CharSequence onChange(int i10);
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    @Keep
    /* loaded from: classes2.dex */
    public interface OnPopupViewUpdate {
        void onUpdate(int i10, TextView textView);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    private static final class PopupPosition {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ PopupPosition[] $VALUES;
        public static final a Companion;
        private final int value;
        public static final PopupPosition BEFORE_TRACK = new PopupPosition("BEFORE_TRACK", 0, 0);
        public static final PopupPosition AFTER_TRACK = new PopupPosition("AFTER_TRACK", 1, 1);

        /* compiled from: RecyclerViewFastScroller.kt */
        /* loaded from: classes2.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }
        }

        private static final /* synthetic */ PopupPosition[] $values() {
            return new PopupPosition[]{BEFORE_TRACK, AFTER_TRACK};
        }

        static {
            PopupPosition[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
            Companion = new a(null);
        }

        private PopupPosition(String str, int i10, int i11) {
            this.value = i11;
        }

        public static dk.a<PopupPosition> getEntries() {
            return $ENTRIES;
        }

        public static PopupPosition valueOf(String str) {
            return (PopupPosition) Enum.valueOf(PopupPosition.class, str);
        }

        public static PopupPosition[] values() {
            return (PopupPosition[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11964a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f11965b;

        static {
            int[] iArr = new int[FastScrollDirection.values().length];
            try {
                iArr[FastScrollDirection.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FastScrollDirection.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11964a = iArr;
            int[] iArr2 = new int[PopupPosition.values().length];
            try {
                iArr2[PopupPosition.BEFORE_TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PopupPosition.AFTER_TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f11965b = iArr2;
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f11966a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f11967b;

        public c(View view, float f10) {
            this.f11966a = view;
            this.f11967b = f10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
            this.f11966a.animate().scaleX(this.f11967b).setDuration(100L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes2.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f11968a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f11969b;

        public d(View view, float f10) {
            this.f11968a = view;
            this.f11969b = f10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
            this.f11968a.animate().scaleY(this.f11969b).setDuration(100L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p02) {
            kotlin.jvm.internal.r.g(p02, "p0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclerViewFastScroller.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.docscanner.common.RecyclerViewFastScroller$moveHandle$2", f = "RecyclerViewFastScroller.kt", l = {644}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class e extends kotlin.coroutines.jvm.internal.l implements jk.p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f11970f;

        e(bk.e<? super e> eVar) {
            super(2, eVar);
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((e) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new e(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f11970f;
            if (i10 != 0) {
                if (i10 == 1) {
                    xj.q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                xj.q.b(obj);
                this.f11970f = 1;
                if (p0.a(RecyclerViewFastScroller.this.getHandleVisibilityDuration(), this) == f10) {
                    return f10;
                }
            }
            RecyclerViewFastScroller recyclerViewFastScroller = RecyclerViewFastScroller.this;
            AppCompatImageView appCompatImageView = recyclerViewFastScroller.f11954k;
            if (appCompatImageView == null) {
                kotlin.jvm.internal.r.x("handleImageView");
                appCompatImageView = null;
            }
            recyclerViewFastScroller.j(appCompatImageView, false);
            return e0.f54843a;
        }
    }

    private final void A() {
        LinearLayout linearLayout = this.f11955l;
        if (linearLayout == null) {
            kotlin.jvm.internal.r.x("trackView");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        kotlin.jvm.internal.r.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = b.f11964a[this.f11949f.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                marginLayoutParams.setMarginStart(this.f11947d);
                marginLayoutParams.setMarginEnd(this.f11948e);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        marginLayoutParams.setMargins(0, this.f11947d, 0, this.f11948e);
    }

    private final void B(int i10) {
        int i11;
        RecyclerView recyclerView = null;
        boolean z10 = false;
        if (i10 >= 0) {
            RecyclerView recyclerView2 = this.f11956m;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
                recyclerView2 = null;
            }
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 1;
            }
            if (i10 < i11) {
                z10 = true;
            }
        }
        if (!z10) {
            return;
        }
        RecyclerView recyclerView3 = this.f11956m;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.r.x("recyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            if (adapter2 instanceof OnPopupTextUpdate) {
                getPopupTextView().setText(((OnPopupTextUpdate) adapter2).onChange(i10).toString());
                return;
            } else if (adapter2 instanceof OnPopupViewUpdate) {
                ((OnPopupViewUpdate) adapter2).onUpdate(i10, getPopupTextView());
                return;
            } else {
                getPopupTextView().setVisibility(8);
                return;
            }
        }
        throw new IllegalAccessException("No adapter found, if you have an adapter then try placing if before calling the attachFastScrollerToRecyclerView() method");
    }

    private final o getEmptySpaceItemDecoration() {
        return (o) this.f11962s.getValue();
    }

    private final float getHandleLength() {
        int height;
        int i10 = b.f11964a[this.f11949f.ordinal()];
        AppCompatImageView appCompatImageView = null;
        if (i10 != 1) {
            if (i10 == 2) {
                AppCompatImageView appCompatImageView2 = this.f11954k;
                if (appCompatImageView2 == null) {
                    kotlin.jvm.internal.r.x("handleImageView");
                } else {
                    appCompatImageView = appCompatImageView2;
                }
                height = appCompatImageView.getWidth();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            AppCompatImageView appCompatImageView3 = this.f11954k;
            if (appCompatImageView3 == null) {
                kotlin.jvm.internal.r.x("handleImageView");
            } else {
                appCompatImageView = appCompatImageView3;
            }
            height = appCompatImageView.getHeight();
        }
        return height;
    }

    private final float getPopupLength() {
        int height;
        int i10 = b.f11964a[this.f11949f.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                height = getPopupTextView().getWidth();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            height = getPopupTextView().getHeight();
        }
        return height;
    }

    private final float getTrackLength() {
        int height;
        int i10 = b.f11964a[this.f11949f.ordinal()];
        LinearLayout linearLayout = null;
        if (i10 != 1) {
            if (i10 == 2) {
                LinearLayout linearLayout2 = this.f11955l;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.r.x("trackView");
                } else {
                    linearLayout = linearLayout2;
                }
                height = linearLayout.getWidth();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            LinearLayout linearLayout3 = this.f11955l;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.r.x("trackView");
            } else {
                linearLayout = linearLayout3;
            }
            height = linearLayout.getHeight();
        }
        return height;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v5 */
    private final void h() {
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.default_handle_padding);
        int i10 = b.f11964a[this.f11949f.ordinal()];
        LinearLayout linearLayout = 0;
        LinearLayout linearLayout2 = 0;
        if (i10 != 1) {
            if (i10 == 2) {
                AppCompatImageView appCompatImageView = this.f11954k;
                if (appCompatImageView == null) {
                    kotlin.jvm.internal.r.x("handleImageView");
                    appCompatImageView = null;
                }
                appCompatImageView.setPadding(0, dimensionPixelOffset, 0, dimensionPixelOffset);
                TextView popupTextView = getPopupTextView();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(8, R.id.trackView);
                popupTextView.setLayoutParams(layoutParams);
                LinearLayout linearLayout3 = this.f11955l;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.r.x("trackView");
                } else {
                    linearLayout2 = linearLayout3;
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(12);
                linearLayout2.setLayoutParams(layoutParams2);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.f11954k;
            if (appCompatImageView2 == null) {
                kotlin.jvm.internal.r.x("handleImageView");
                appCompatImageView2 = null;
            }
            appCompatImageView2.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            TextView popupTextView2 = getPopupTextView();
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(19, R.id.trackView);
            popupTextView2.setLayoutParams(layoutParams3);
            LinearLayout linearLayout4 = this.f11955l;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.r.x("trackView");
            } else {
                linearLayout = linearLayout4;
            }
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams4.addRule(21);
            linearLayout.setLayoutParams(layoutParams4);
        }
        post(new Runnable() { // from class: com.cv.docscanner.common.l
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerViewFastScroller.i(RecyclerViewFastScroller.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(RecyclerViewFastScroller recyclerViewFastScroller) {
        int i10 = b.f11964a[recyclerViewFastScroller.f11949f.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                AppCompatImageView appCompatImageView = recyclerViewFastScroller.f11954k;
                if (appCompatImageView == null) {
                    kotlin.jvm.internal.r.x("handleImageView");
                    appCompatImageView = null;
                }
                appCompatImageView.setY(0.0f);
                TextView popupTextView = recyclerViewFastScroller.getPopupTextView();
                LinearLayout linearLayout = recyclerViewFastScroller.f11955l;
                if (linearLayout == null) {
                    kotlin.jvm.internal.r.x("trackView");
                    linearLayout = null;
                }
                popupTextView.setY(linearLayout.getY() - recyclerViewFastScroller.getPopupTextView().getHeight());
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            AppCompatImageView appCompatImageView2 = recyclerViewFastScroller.f11954k;
            if (appCompatImageView2 == null) {
                kotlin.jvm.internal.r.x("handleImageView");
                appCompatImageView2 = null;
            }
            appCompatImageView2.setX(0.0f);
            TextView popupTextView2 = recyclerViewFastScroller.getPopupTextView();
            LinearLayout linearLayout2 = recyclerViewFastScroller.f11955l;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.r.x("trackView");
                linearLayout2 = null;
            }
            popupTextView2.setX(linearLayout2.getX() - recyclerViewFastScroller.getPopupTextView().getWidth());
        }
        if (recyclerViewFastScroller.f11956m == null) {
            kotlin.jvm.internal.r.x("recyclerView");
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(View view, boolean z10) {
        float f10;
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        ViewPropertyAnimator duration = view.animate().scaleX(f10).setDuration(100L);
        kotlin.jvm.internal.r.f(duration, "setDuration(...)");
        duration.setListener(new c(view, f10));
        ViewPropertyAnimator duration2 = view.animate().scaleY(f10).setDuration(100L);
        kotlin.jvm.internal.r.f(duration2, "setDuration(...)");
        duration2.setListener(new d(view, f10));
    }

    static /* synthetic */ void k(RecyclerViewFastScroller recyclerViewFastScroller, View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        recyclerViewFastScroller.j(view, z10);
    }

    private final int l(RecyclerView recyclerView, float f10) {
        int i10;
        int b10;
        int b11;
        int min;
        int b12;
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int i11 = 0;
        if (adapter != null) {
            i10 = adapter.getItemCount();
        } else {
            i10 = 0;
        }
        float trackLength = f10 / (getTrackLength() - getHandleLength());
        if (!(layoutManager instanceof LinearLayoutManager)) {
            b10 = lk.c.b(trackLength * i10);
            y(recyclerView, b10);
            return b10;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int n10 = n(linearLayoutManager);
        if (n10 == -1) {
            return -1;
        }
        this.f11960q = Math.max(this.f11960q, n10);
        if (linearLayoutManager.x2()) {
            b12 = lk.c.b(trackLength * (i10 - n10));
            min = Math.min(i10, Math.max(0, i10 - b12));
        } else {
            b11 = lk.c.b(trackLength * (i10 - n10));
            min = Math.min(i10, Math.max(0, b11));
        }
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            i11 = adapter2.getItemCount();
        }
        y(recyclerView, Math.min(i11 - (this.f11960q + 1), min));
        return min;
    }

    private final int n(LinearLayoutManager linearLayoutManager) {
        boolean z10;
        int i22;
        int l22;
        Integer valueOf = Integer.valueOf(linearLayoutManager.e2());
        boolean z11 = true;
        if (valueOf.intValue() != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        Integer num = null;
        if (!z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i22 = valueOf.intValue();
        } else {
            i22 = linearLayoutManager.i2();
        }
        Integer valueOf2 = Integer.valueOf(linearLayoutManager.j2());
        if (valueOf2.intValue() == -1) {
            z11 = false;
        }
        if (z11) {
            num = valueOf2;
        }
        if (num != null) {
            l22 = num.intValue();
        } else {
            l22 = linearLayoutManager.l2();
        }
        if (i22 == -1 || l22 == -1) {
            return -1;
        }
        return l22 - i22;
    }

    private final void o() {
        if (this.f11953j) {
            z();
        }
        x();
        RecyclerView recyclerView = this.f11956m;
        if (recyclerView == null) {
            kotlin.jvm.internal.r.x("recyclerView");
            recyclerView = null;
        }
        recyclerView.l(null);
    }

    private final void q(float f10) {
        o1 d10;
        post(new Runnable() { // from class: com.cv.docscanner.common.n
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerViewFastScroller.r(RecyclerViewFastScroller.this);
            }
        });
        AppCompatImageView appCompatImageView = null;
        if (this.f11952i > 0) {
            o1 o1Var = this.f11961r;
            if (o1Var != null) {
                o1.a.a(o1Var, null, 1, null);
            }
            d10 = sk.i.d(h0.a(u0.c()), null, null, new e(null), 3, null);
            this.f11961r = d10;
        }
        AppCompatImageView appCompatImageView2 = this.f11954k;
        if (appCompatImageView2 == null) {
            kotlin.jvm.internal.r.x("handleImageView");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        s(appCompatImageView, f10);
        s(getPopupTextView(), f10 - getPopupLength());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(RecyclerViewFastScroller recyclerViewFastScroller) {
        AppCompatImageView appCompatImageView = recyclerViewFastScroller.f11954k;
        AppCompatImageView appCompatImageView2 = null;
        if (appCompatImageView == null) {
            kotlin.jvm.internal.r.x("handleImageView");
            appCompatImageView = null;
        }
        appCompatImageView.setScaleX(1.0f);
        AppCompatImageView appCompatImageView3 = recyclerViewFastScroller.f11954k;
        if (appCompatImageView3 == null) {
            kotlin.jvm.internal.r.x("handleImageView");
        } else {
            appCompatImageView2 = appCompatImageView3;
        }
        appCompatImageView2.setScaleY(1.0f);
    }

    private final void s(View view, float f10) {
        int i10 = b.f11964a[this.f11949f.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                view.setX(Math.min(Math.max(f10, 0.0f), getTrackLength() - view.getWidth()));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        view.setY(Math.min(Math.max(f10, 0.0f), getTrackLength() - view.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final RecyclerViewFastScroller recyclerViewFastScroller) {
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.cv.docscanner.common.m
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean u10;
                u10 = RecyclerViewFastScroller.u(RecyclerViewFastScroller.this, view, motionEvent);
                return u10;
            }
        };
        AppCompatImageView appCompatImageView = recyclerViewFastScroller.f11954k;
        LinearLayout linearLayout = null;
        if (appCompatImageView == null) {
            kotlin.jvm.internal.r.x("handleImageView");
            appCompatImageView = null;
        }
        appCompatImageView.setOnTouchListener(onTouchListener);
        LinearLayout linearLayout2 = recyclerViewFastScroller.f11955l;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.r.x("trackView");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(RecyclerViewFastScroller recyclerViewFastScroller, View view, MotionEvent motionEvent) {
        float rawY;
        HandleStateListener handleStateListener;
        float y10;
        int[] iArr = new int[2];
        LinearLayout linearLayout = recyclerViewFastScroller.f11955l;
        RecyclerView recyclerView = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.r.x("trackView");
            linearLayout = null;
        }
        linearLayout.getLocationInWindow(iArr);
        int i10 = 0;
        xj.o oVar = new xj.o(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        int intValue = ((Number) oVar.a()).intValue();
        int intValue2 = ((Number) oVar.b()).intValue();
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        recyclerViewFastScroller.p("Touch Action: " + action);
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                }
            }
            recyclerViewFastScroller.f11958o = false;
            if (recyclerViewFastScroller.f11945b) {
                HandleStateListener handleStateListener2 = recyclerViewFastScroller.f11959p;
                if (handleStateListener2 != null) {
                    handleStateListener2.onReleased();
                }
                recyclerViewFastScroller.getHandler().postDelayed(recyclerViewFastScroller.f11957n, 200L);
            }
            return super.onTouchEvent(motionEvent);
        }
        recyclerViewFastScroller.requestDisallowInterceptTouchEvent(true);
        if (motionEvent.getAction() == 0) {
            if (!recyclerViewFastScroller.f11963t.isInitialized()) {
                recyclerViewFastScroller.x();
            }
            recyclerViewFastScroller.f11958o = true;
            if (recyclerViewFastScroller.f11945b) {
                HandleStateListener handleStateListener3 = recyclerViewFastScroller.f11959p;
                if (handleStateListener3 != null) {
                    handleStateListener3.onEngaged();
                }
                k(recyclerViewFastScroller, recyclerViewFastScroller.getPopupTextView(), false, 1, null);
            }
        }
        float handleLength = recyclerViewFastScroller.getHandleLength() / 2;
        FastScrollDirection fastScrollDirection = recyclerViewFastScroller.f11949f;
        int[] iArr2 = b.f11964a;
        int i11 = iArr2[fastScrollDirection.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                rawY = (motionEvent.getRawX() - intValue) - handleLength;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            rawY = (motionEvent.getRawY() - intValue2) - handleLength;
        }
        if (recyclerViewFastScroller.f11945b) {
            recyclerViewFastScroller.q(rawY);
            RecyclerView recyclerView2 = recyclerViewFastScroller.f11956m;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
                recyclerView2 = null;
            }
            int l10 = recyclerViewFastScroller.l(recyclerView2, rawY);
            if (motionEvent.getAction() == 2 && (handleStateListener = recyclerViewFastScroller.f11959p) != null) {
                int i12 = iArr2[recyclerViewFastScroller.f11949f.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2) {
                        AppCompatImageView appCompatImageView = recyclerViewFastScroller.f11954k;
                        if (appCompatImageView == null) {
                            kotlin.jvm.internal.r.x("handleImageView");
                            appCompatImageView = null;
                        }
                        y10 = appCompatImageView.getX();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    AppCompatImageView appCompatImageView2 = recyclerViewFastScroller.f11954k;
                    if (appCompatImageView2 == null) {
                        kotlin.jvm.internal.r.x("handleImageView");
                        appCompatImageView2 = null;
                    }
                    y10 = appCompatImageView2.getY();
                }
                handleStateListener.onDragged(y10, l10);
            }
            RecyclerView recyclerView3 = recyclerViewFastScroller.f11956m;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i10 = adapter.getItemCount();
            }
            recyclerViewFastScroller.B(Math.min(i10 - 1, l10));
        } else {
            RecyclerView recyclerView4 = recyclerViewFastScroller.f11956m;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
                recyclerView4 = null;
            }
            RecyclerView.o layoutManager = recyclerView4.getLayoutManager();
            kotlin.jvm.internal.r.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int w22 = ((LinearLayoutManager) layoutManager).w2();
            if (w22 != 0) {
                if (w22 == 1) {
                    RecyclerView recyclerView5 = recyclerViewFastScroller.f11956m;
                    if (recyclerView5 == null) {
                        kotlin.jvm.internal.r.x("recyclerView");
                    } else {
                        recyclerView = recyclerView5;
                    }
                    recyclerView.scrollBy(0, (int) rawY);
                }
            } else {
                RecyclerView recyclerView6 = recyclerViewFastScroller.f11956m;
                if (recyclerView6 == null) {
                    kotlin.jvm.internal.r.x("recyclerView");
                } else {
                    recyclerView = recyclerView6;
                }
                recyclerView.scrollBy((int) rawY, 0);
            }
        }
        return true;
    }

    private final void v(int i10) {
        if (i10 == -1) {
            AppCompatImageView appCompatImageView = this.f11954k;
            if (appCompatImageView == null) {
                kotlin.jvm.internal.r.x("handleImageView");
                appCompatImageView = null;
            }
            appCompatImageView.setLayoutParams(new LinearLayout.LayoutParams(this.f11950g, this.f11951h));
            return;
        }
        throw new xj.n("An operation is not implemented: @shahsurajk dynamic sizing of handle");
    }

    static /* synthetic */ void w(RecyclerViewFastScroller recyclerViewFastScroller, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        recyclerViewFastScroller.v(i10);
    }

    private final void x() {
        RecyclerView recyclerView = this.f11956m;
        if (recyclerView == null) {
            kotlin.jvm.internal.r.x("recyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver((RecyclerView.i) this.f11963t.getValue());
        }
    }

    private final void y(RecyclerView recyclerView, int i10) {
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).K2(i10, 0);
        } else if (layoutManager != null) {
            layoutManager.G1(i10);
        }
    }

    private final void z() {
        RecyclerView recyclerView = this.f11956m;
        if (recyclerView == null) {
            kotlin.jvm.internal.r.x("recyclerView");
            recyclerView = null;
        }
        recyclerView.h(getEmptySpaceItemDecoration());
    }

    @Keep
    public final void attachFastScrollerToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.r.g(recyclerView, "recyclerView");
        this.f11956m = recyclerView;
        o();
    }

    public final FastScrollDirection getFastScrollDirection() {
        return this.f11949f;
    }

    public final Drawable getHandleDrawable() {
        AppCompatImageView appCompatImageView = this.f11954k;
        if (appCompatImageView == null) {
            kotlin.jvm.internal.r.x("handleImageView");
            appCompatImageView = null;
        }
        return appCompatImageView.getDrawable();
    }

    public final int getHandleHeight() {
        return this.f11951h;
    }

    public final int getHandleVisibilityDuration() {
        return this.f11952i;
    }

    public final int getHandleWidth() {
        return this.f11950g;
    }

    public final Drawable getPopupDrawable() {
        return getPopupTextView().getBackground();
    }

    public final TextView getPopupTextView() {
        TextView textView = this.f11946c;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.r.x("popupTextView");
        return null;
    }

    public final int getTextStyle() {
        return this.f11944a;
    }

    public final Drawable getTrackDrawable() {
        LinearLayout linearLayout = this.f11955l;
        if (linearLayout == null) {
            kotlin.jvm.internal.r.x("trackView");
            linearLayout = null;
        }
        return linearLayout.getBackground();
    }

    public final int getTrackMarginEnd() {
        return this.f11948e;
    }

    public final int getTrackMarginStart() {
        return this.f11947d;
    }

    public final void m() {
        RecyclerView recyclerView = null;
        if (this.f11963t.isInitialized()) {
            RecyclerView recyclerView2 = this.f11956m;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
                recyclerView2 = null;
            }
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver((RecyclerView.i) this.f11963t.getValue());
            }
        }
        AppCompatImageView appCompatImageView = this.f11954k;
        if (appCompatImageView == null) {
            kotlin.jvm.internal.r.x("handleImageView");
            appCompatImageView = null;
        }
        appCompatImageView.setOnTouchListener(null);
        getPopupTextView().setOnTouchListener(null);
        RecyclerView recyclerView3 = this.f11956m;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.r.x("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.k1(null);
        if (this.f11953j) {
            RecyclerView recyclerView4 = this.f11956m;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.r.x("recyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.h1(getEmptySpaceItemDecoration());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 2) {
            int childCount = getChildCount();
            for (int i10 = 2; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof RecyclerView) {
                    removeView(childAt);
                    addView(childAt, 0);
                    attachFastScrollerToRecyclerView((RecyclerView) childAt);
                }
            }
        }
        post(new Runnable() { // from class: com.cv.docscanner.common.k
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerViewFastScroller.t(RecyclerViewFastScroller.this);
            }
        });
    }

    public final void setFastScrollDirection(FastScrollDirection value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f11949f = value;
        h();
    }

    public final void setFastScrollEnabled(boolean z10) {
        this.f11945b = z10;
    }

    public final void setHandleDrawable(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.f11954k;
        if (appCompatImageView == null) {
            kotlin.jvm.internal.r.x("handleImageView");
            appCompatImageView = null;
        }
        if (drawable != null) {
            appCompatImageView.setImageDrawable(drawable);
            return;
        }
        throw new IllegalArgumentException("No drawable found for the given ID".toString());
    }

    public final void setHandleHeight(int i10) {
        this.f11951h = i10;
        w(this, 0, 1, null);
    }

    public final void setHandleStateListener(HandleStateListener handleStateListener) {
        kotlin.jvm.internal.r.g(handleStateListener, "handleStateListener");
        this.f11959p = handleStateListener;
    }

    public final void setHandleVisibilityDuration(int i10) {
        this.f11952i = i10;
    }

    public final void setHandleWidth(int i10) {
        this.f11950g = i10;
        w(this, 0, 1, null);
    }

    public final void setPopupDrawable(Drawable drawable) {
        getPopupTextView().setBackground(drawable);
    }

    public final void setPopupTextView(TextView textView) {
        kotlin.jvm.internal.r.g(textView, "<set-?>");
        this.f11946c = textView;
    }

    public final void setTextStyle(int i10) {
        androidx.core.widget.n.o(getPopupTextView(), i10);
    }

    public final void setTrackDrawable(Drawable drawable) {
        LinearLayout linearLayout = this.f11955l;
        if (linearLayout == null) {
            kotlin.jvm.internal.r.x("trackView");
            linearLayout = null;
        }
        linearLayout.setBackground(drawable);
    }

    public final void setTrackMarginEnd(int i10) {
        this.f11948e = i10;
        A();
    }

    public final void setTrackMarginStart(int i10) {
        this.f11947d = i10;
        A();
    }

    private final void p(String str) {
    }
}
