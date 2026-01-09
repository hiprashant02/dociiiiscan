package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.a1;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.t3;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: f0  reason: collision with root package name */
    static final int[] f6789f0 = {16842931};

    /* renamed from: g0  reason: collision with root package name */
    private static final Comparator<f> f6790g0 = new a();

    /* renamed from: h0  reason: collision with root package name */
    private static final Interpolator f6791h0 = new b();

    /* renamed from: i0  reason: collision with root package name */
    private static final m f6792i0 = new m();
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H;
    private VelocityTracker I;
    private int J;
    private int K;
    private int L;
    private int M;
    private boolean N;
    private EdgeEffect O;
    private EdgeEffect P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private int T;
    private List<j> U;
    private j V;
    private j W;

    /* renamed from: a  reason: collision with root package name */
    private int f6793a;

    /* renamed from: a0  reason: collision with root package name */
    private List<i> f6794a0;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<f> f6795b;

    /* renamed from: b0  reason: collision with root package name */
    private int f6796b0;

    /* renamed from: c  reason: collision with root package name */
    private final f f6797c;

    /* renamed from: c0  reason: collision with root package name */
    private ArrayList<View> f6798c0;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f6799d;

    /* renamed from: d0  reason: collision with root package name */
    private final Runnable f6800d0;

    /* renamed from: e  reason: collision with root package name */
    androidx.viewpager.widget.a f6801e;

    /* renamed from: e0  reason: collision with root package name */
    private int f6802e0;

    /* renamed from: f  reason: collision with root package name */
    int f6803f;

    /* renamed from: g  reason: collision with root package name */
    private int f6804g;

    /* renamed from: h  reason: collision with root package name */
    private Parcelable f6805h;

    /* renamed from: i  reason: collision with root package name */
    private ClassLoader f6806i;

    /* renamed from: j  reason: collision with root package name */
    private Scroller f6807j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f6808k;

    /* renamed from: l  reason: collision with root package name */
    private k f6809l;

    /* renamed from: m  reason: collision with root package name */
    private int f6810m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f6811n;

    /* renamed from: o  reason: collision with root package name */
    private int f6812o;

    /* renamed from: p  reason: collision with root package name */
    private int f6813p;

    /* renamed from: q  reason: collision with root package name */
    private float f6814q;

    /* renamed from: r  reason: collision with root package name */
    private float f6815r;

    /* renamed from: s  reason: collision with root package name */
    private int f6816s;

    /* renamed from: t  reason: collision with root package name */
    private int f6817t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f6818u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6819v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f6820w;

    /* renamed from: x  reason: collision with root package name */
    private int f6821x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f6822y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f6823z;

    /* loaded from: classes.dex */
    static class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(f fVar, f fVar2) {
            return fVar.f6828b - fVar2.f6828b;
        }
    }

    /* loaded from: classes.dex */
    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f6825a = new Rect();

        d() {
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            t3 b02 = g1.b0(view, t3Var);
            if (b02.o()) {
                return b02;
            }
            Rect rect = this.f6825a;
            rect.left = b02.j();
            rect.top = b02.l();
            rect.right = b02.k();
            rect.bottom = b02.i();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                t3 g10 = g1.g(ViewPager.this.getChildAt(i10), b02);
                rect.left = Math.min(g10.j(), rect.left);
                rect.top = Math.min(g10.l(), rect.top);
                rect.right = Math.min(g10.k(), rect.right);
                rect.bottom = Math.min(g10.i(), rect.bottom);
            }
            return b02.q(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface e {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        Object f6827a;

        /* renamed from: b  reason: collision with root package name */
        int f6828b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6829c;

        /* renamed from: d  reason: collision with root package name */
        float f6830d;

        /* renamed from: e  reason: collision with root package name */
        float f6831e;

        f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends androidx.core.view.a {
        h() {
        }

        private boolean n() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f6801e;
            if (aVar != null && aVar.getCount() > 1) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f6801e) != null) {
                accessibilityEvent.setItemCount(aVar.getCount());
                accessibilityEvent.setFromIndex(ViewPager.this.f6803f);
                accessibilityEvent.setToIndex(ViewPager.this.f6803f);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.b0(ViewPager.class.getName());
            yVar.v0(n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                yVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                yVar.a(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            }
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (super.j(view, i10, bundle)) {
                return true;
            }
            if (i10 != 4096) {
                if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f6803f - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f6803f + 1);
                return true;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    /* loaded from: classes.dex */
    public interface j {
        void onPageScrollStateChanged(int i10);

        void onPageScrolled(int i10, float f10, int i11);

        void onPageSelected(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class k extends DataSetObserver {
        k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.h();
        }
    }

    /* loaded from: classes.dex */
    public static class l extends a1.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f6840c;

        /* renamed from: d  reason: collision with root package name */
        Parcelable f6841d;

        /* renamed from: e  reason: collision with root package name */
        ClassLoader f6842e;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f6840c + "}";
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f6840c);
            parcel.writeParcelable(this.f6841d, i10);
        }

        l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f6840c = parcel.readInt();
            this.f6841d = parcel.readParcelable(classLoader);
            this.f6842e = classLoader;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class m implements Comparator<View> {
        m() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z10 = gVar.f6832a;
            if (z10 != gVar2.f6832a) {
                if (z10) {
                    return 1;
                }
                return -1;
            }
            return gVar.f6836e - gVar2.f6836e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f6795b = new ArrayList<>();
        this.f6797c = new f();
        this.f6799d = new Rect();
        this.f6804g = -1;
        this.f6805h = null;
        this.f6806i = null;
        this.f6814q = -3.4028235E38f;
        this.f6815r = Float.MAX_VALUE;
        this.f6821x = 1;
        this.H = -1;
        this.Q = true;
        this.R = false;
        this.f6800d0 = new c();
        this.f6802e0 = 0;
        u();
    }

    private boolean B(int i10) {
        if (this.f6795b.size() == 0) {
            if (this.Q) {
                return false;
            }
            this.S = false;
            x(0, 0.0f, 0);
            if (this.S) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f s10 = s();
        int clientWidth = getClientWidth();
        int i11 = this.f6810m;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = s10.f6828b;
        float f11 = ((i10 / f10) - s10.f6831e) / (s10.f6830d + (i11 / f10));
        this.S = false;
        x(i13, f11, (int) (i12 * f11));
        if (this.S) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean C(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.D - f10;
        this.D = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f6814q * clientWidth;
        float f13 = this.f6815r * clientWidth;
        boolean z12 = false;
        f fVar = this.f6795b.get(0);
        ArrayList<f> arrayList = this.f6795b;
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f6828b != 0) {
            f12 = fVar.f6831e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f6828b != this.f6801e.getCount() - 1) {
            f13 = fVar2.f6831e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.O.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.P.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.D += scrollX - i10;
        scrollTo(i10, getScrollY());
        B(i10);
        return z12;
    }

    private void F(int i10, int i11, int i12, int i13) {
        float f10;
        if (i11 > 0 && !this.f6795b.isEmpty()) {
            if (!this.f6807j.isFinished()) {
                this.f6807j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
            return;
        }
        f t10 = t(this.f6803f);
        if (t10 != null) {
            f10 = Math.min(t10.f6831e, this.f6815r);
        } else {
            f10 = 0.0f;
        }
        int paddingLeft = (int) (f10 * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            g(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    private void G() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((g) getChildAt(i10).getLayoutParams()).f6832a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void J(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean K() {
        this.H = -1;
        n();
        this.O.onRelease();
        this.P.onRelease();
        if (!this.O.isFinished() && !this.P.isFinished()) {
            return false;
        }
        return true;
    }

    private void L(int i10, boolean z10, int i11, boolean z11) {
        int i12;
        f t10 = t(i10);
        if (t10 != null) {
            i12 = (int) (getClientWidth() * Math.max(this.f6814q, Math.min(t10.f6831e, this.f6815r)));
        } else {
            i12 = 0;
        }
        if (z10) {
            P(i12, 0, i11);
            if (z11) {
                k(i10);
                return;
            }
            return;
        }
        if (z11) {
            k(i10);
        }
        g(false);
        scrollTo(i12, 0);
        B(i12);
    }

    private void Q() {
        if (this.f6796b0 != 0) {
            ArrayList<View> arrayList = this.f6798c0;
            if (arrayList == null) {
                this.f6798c0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f6798c0.add(getChildAt(i10));
            }
            Collections.sort(this.f6798c0, f6792i0);
        }
    }

    private void e(f fVar, int i10, f fVar2) {
        float f10;
        float f11;
        float f12;
        int i11;
        int i12;
        f fVar3;
        f fVar4;
        int count = this.f6801e.getCount();
        int clientWidth = getClientWidth();
        if (clientWidth > 0) {
            f10 = this.f6810m / clientWidth;
        } else {
            f10 = 0.0f;
        }
        if (fVar2 != null) {
            int i13 = fVar2.f6828b;
            int i14 = fVar.f6828b;
            if (i13 < i14) {
                float f13 = fVar2.f6831e + fVar2.f6830d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= fVar.f6828b && i16 < this.f6795b.size()) {
                    f fVar5 = this.f6795b.get(i16);
                    while (true) {
                        fVar4 = fVar5;
                        if (i15 <= fVar4.f6828b || i16 >= this.f6795b.size() - 1) {
                            break;
                        }
                        i16++;
                        fVar5 = this.f6795b.get(i16);
                    }
                    while (i15 < fVar4.f6828b) {
                        f13 += this.f6801e.getPageWidth(i15) + f10;
                        i15++;
                    }
                    fVar4.f6831e = f13;
                    f13 += fVar4.f6830d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f6795b.size() - 1;
                float f14 = fVar2.f6831e;
                while (true) {
                    i13--;
                    if (i13 < fVar.f6828b || size < 0) {
                        break;
                    }
                    f fVar6 = this.f6795b.get(size);
                    while (true) {
                        fVar3 = fVar6;
                        if (i13 >= fVar3.f6828b || size <= 0) {
                            break;
                        }
                        size--;
                        fVar6 = this.f6795b.get(size);
                    }
                    while (i13 > fVar3.f6828b) {
                        f14 -= this.f6801e.getPageWidth(i13) + f10;
                        i13--;
                    }
                    f14 -= fVar3.f6830d + f10;
                    fVar3.f6831e = f14;
                }
            }
        }
        int size2 = this.f6795b.size();
        float f15 = fVar.f6831e;
        int i17 = fVar.f6828b;
        int i18 = i17 - 1;
        if (i17 == 0) {
            f11 = f15;
        } else {
            f11 = -3.4028235E38f;
        }
        this.f6814q = f11;
        int i19 = count - 1;
        if (i17 == i19) {
            f12 = (fVar.f6830d + f15) - 1.0f;
        } else {
            f12 = Float.MAX_VALUE;
        }
        this.f6815r = f12;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            f fVar7 = this.f6795b.get(i20);
            while (true) {
                i12 = fVar7.f6828b;
                if (i18 <= i12) {
                    break;
                }
                f15 -= this.f6801e.getPageWidth(i18) + f10;
                i18--;
            }
            f15 -= fVar7.f6830d + f10;
            fVar7.f6831e = f15;
            if (i12 == 0) {
                this.f6814q = f15;
            }
            i20--;
            i18--;
        }
        float f16 = fVar.f6831e + fVar.f6830d + f10;
        int i21 = fVar.f6828b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            f fVar8 = this.f6795b.get(i22);
            while (true) {
                i11 = fVar8.f6828b;
                if (i21 >= i11) {
                    break;
                }
                f16 += this.f6801e.getPageWidth(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.f6815r = (fVar8.f6830d + f16) - 1.0f;
            }
            fVar8.f6831e = f16;
            f16 += fVar8.f6830d + f10;
            i22++;
            i21++;
        }
        this.R = false;
    }

    private void g(boolean z10) {
        boolean z11;
        if (this.f6802e0 == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f6807j.isFinished()) {
                this.f6807j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f6807j.getCurrX();
                int currY = this.f6807j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        B(currX);
                    }
                }
            }
        }
        this.f6820w = false;
        for (int i10 = 0; i10 < this.f6795b.size(); i10++) {
            f fVar = this.f6795b.get(i10);
            if (fVar.f6829c) {
                fVar.f6829c = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                g1.h0(this, this.f6800d0);
            } else {
                this.f6800d0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int i(int i10, float f10, int i11, int i12) {
        float f11;
        if (Math.abs(i12) > this.L && Math.abs(i11) > this.J) {
            if (i11 <= 0) {
                i10++;
            }
        } else {
            if (i10 >= this.f6803f) {
                f11 = 0.4f;
            } else {
                f11 = 0.6f;
            }
            i10 += (int) (f10 + f11);
        }
        if (this.f6795b.size() > 0) {
            ArrayList<f> arrayList = this.f6795b;
            return Math.max(this.f6795b.get(0).f6828b, Math.min(i10, arrayList.get(arrayList.size() - 1).f6828b));
        }
        return i10;
    }

    private void j(int i10, float f10, int i11) {
        j jVar = this.V;
        if (jVar != null) {
            jVar.onPageScrolled(i10, f10, i11);
        }
        List<j> list = this.U;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                j jVar2 = this.U.get(i12);
                if (jVar2 != null) {
                    jVar2.onPageScrolled(i10, f10, i11);
                }
            }
        }
        j jVar3 = this.W;
        if (jVar3 != null) {
            jVar3.onPageScrolled(i10, f10, i11);
        }
    }

    private void k(int i10) {
        j jVar = this.V;
        if (jVar != null) {
            jVar.onPageSelected(i10);
        }
        List<j> list = this.U;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.U.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageSelected(i10);
                }
            }
        }
        j jVar3 = this.W;
        if (jVar3 != null) {
            jVar3.onPageSelected(i10);
        }
    }

    private void l(int i10) {
        j jVar = this.V;
        if (jVar != null) {
            jVar.onPageScrollStateChanged(i10);
        }
        List<j> list = this.U;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = this.U.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageScrollStateChanged(i10);
                }
            }
        }
        j jVar3 = this.W;
        if (jVar3 != null) {
            jVar3.onPageScrollStateChanged(i10);
        }
    }

    private void n() {
        this.f6822y = false;
        this.f6823z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private Rect p(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private f s() {
        float f10;
        float f11;
        int i10;
        int clientWidth = getClientWidth();
        float f12 = 0.0f;
        if (clientWidth > 0) {
            f10 = getScrollX() / clientWidth;
        } else {
            f10 = 0.0f;
        }
        if (clientWidth > 0) {
            f11 = this.f6810m / clientWidth;
        } else {
            f11 = 0.0f;
        }
        int i11 = 0;
        boolean z10 = true;
        f fVar = null;
        int i12 = -1;
        float f13 = 0.0f;
        while (i11 < this.f6795b.size()) {
            f fVar2 = this.f6795b.get(i11);
            if (!z10 && fVar2.f6828b != (i10 = i12 + 1)) {
                fVar2 = this.f6797c;
                fVar2.f6831e = f12 + f13 + f11;
                fVar2.f6828b = i10;
                fVar2.f6830d = this.f6801e.getPageWidth(i10);
                i11--;
            }
            f fVar3 = fVar2;
            f12 = fVar3.f6831e;
            float f14 = fVar3.f6830d + f12 + f11;
            if (!z10 && f10 < f12) {
                return fVar;
            }
            if (f10 >= f14 && i11 != this.f6795b.size() - 1) {
                int i13 = fVar3.f6828b;
                float f15 = fVar3.f6830d;
                i11++;
                z10 = false;
                i12 = i13;
                f13 = f15;
                fVar = fVar3;
            } else {
                return fVar3;
            }
        }
        return fVar;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f6819v != z10) {
            this.f6819v = z10;
        }
    }

    private static boolean v(View view) {
        if (view.getClass().getAnnotation(e.class) != null) {
            return true;
        }
        return false;
    }

    private boolean w(float f10, float f11) {
        if ((f10 < this.B && f11 > 0.0f) || (f10 > getWidth() - this.B && f11 < 0.0f)) {
            return true;
        }
        return false;
    }

    private void y(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.D = motionEvent.getX(i10);
            this.H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean A() {
        androidx.viewpager.widget.a aVar = this.f6801e;
        if (aVar != null && this.f6803f < aVar.getCount() - 1) {
            M(this.f6803f + 1, true);
            return true;
        }
        return false;
    }

    void D() {
        E(this.f6803f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        if (r9 == r10) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void E(int r18) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.E(int):void");
    }

    public void H(i iVar) {
        List<i> list = this.f6794a0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void I(j jVar) {
        List<j> list = this.U;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void M(int i10, boolean z10) {
        this.f6820w = false;
        N(i10, z10, false);
    }

    void N(int i10, boolean z10, boolean z11) {
        O(i10, z10, z11, 0);
    }

    void O(int i10, boolean z10, boolean z11, int i11) {
        androidx.viewpager.widget.a aVar = this.f6801e;
        boolean z12 = false;
        if (aVar != null && aVar.getCount() > 0) {
            if (!z11 && this.f6803f == i10 && this.f6795b.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 >= this.f6801e.getCount()) {
                i10 = this.f6801e.getCount() - 1;
            }
            int i12 = this.f6821x;
            int i13 = this.f6803f;
            if (i10 > i13 + i12 || i10 < i13 - i12) {
                for (int i14 = 0; i14 < this.f6795b.size(); i14++) {
                    this.f6795b.get(i14).f6829c = true;
                }
            }
            if (this.f6803f != i10) {
                z12 = true;
            }
            if (this.Q) {
                this.f6803f = i10;
                if (z12) {
                    k(i10);
                }
                requestLayout();
                return;
            }
            E(i10);
            L(i10, z10, i11, z12);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    void P(int i10, int i11, int i12) {
        boolean z10;
        int scrollX;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f6807j;
        if (scroller != null && !scroller.isFinished()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f6808k) {
                scrollX = this.f6807j.getCurrX();
            } else {
                scrollX = this.f6807j.getStartX();
            }
            this.f6807j.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            g(false);
            D();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float m10 = f11 + (m(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int abs2 = Math.abs(i12);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(m10 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i14) / ((f10 * this.f6801e.getPageWidth(this.f6803f)) + this.f6810m)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, 600);
        this.f6808k = false;
        this.f6807j.startScroll(i13, scrollY, i14, i15, min);
        g1.g0(this);
    }

    f a(int i10, int i11) {
        f fVar = new f();
        fVar.f6828b = i10;
        fVar.f6827a = this.f6801e.instantiateItem((ViewGroup) this, i10);
        fVar.f6830d = this.f6801e.getPageWidth(i10);
        if (i11 >= 0 && i11 < this.f6795b.size()) {
            this.f6795b.add(i11, fVar);
        } else {
            this.f6795b.add(fVar);
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f r10;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (r10 = r(childAt)) != null && r10.f6828b == this.f6803f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f r10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (r10 = r(childAt)) != null && r10.f6828b == this.f6803f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean v10 = gVar.f6832a | v(view);
        gVar.f6832a = v10;
        if (this.f6818u) {
            if (!v10) {
                gVar.f6835d = true;
                addViewInLayout(view, i10, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i10, layoutParams);
    }

    public void b(i iVar) {
        if (this.f6794a0 == null) {
            this.f6794a0 = new ArrayList();
        }
        this.f6794a0.add(iVar);
    }

    public void c(j jVar) {
        if (this.U == null) {
            this.U = new ArrayList();
        }
        this.U.add(jVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.f6801e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f6814q))) {
                return false;
            }
            return true;
        } else if (i10 <= 0 || scrollX >= ((int) (clientWidth * this.f6815r))) {
            return false;
        } else {
            return true;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof g) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f6808k = true;
        if (!this.f6807j.isFinished() && this.f6807j.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f6807j.getCurrX();
            int currY = this.f6807j.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!B(currX)) {
                    this.f6807j.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            g1.g0(this);
            return;
        }
        g(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto Lb
        L9:
            r0 = r3
            goto L69
        Lb:
            if (r0 == 0) goto L69
            android.view.ViewParent r4 = r0.getParent()
        L11:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L1e
            if (r4 != r6) goto L19
            r4 = r1
            goto L1f
        L19:
            android.view.ViewParent r4 = r4.getParent()
            goto L11
        L1e:
            r4 = r2
        L1f:
            if (r4 != 0) goto L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L35:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L4e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L35
        L4e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L9
        L69:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto Lba
            if (r3 == r0) goto Lba
            if (r7 != r5) goto L9a
            android.graphics.Rect r1 = r6.f6799d
            android.graphics.Rect r1 = r6.p(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f6799d
            android.graphics.Rect r2 = r6.p(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L94
            if (r1 < r2) goto L94
            boolean r0 = r6.z()
            goto L98
        L94:
            boolean r0 = r3.requestFocus()
        L98:
            r2 = r0
            goto Lcd
        L9a:
            if (r7 != r4) goto Lcd
            android.graphics.Rect r1 = r6.f6799d
            android.graphics.Rect r1 = r6.p(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f6799d
            android.graphics.Rect r2 = r6.p(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto Lb5
            if (r1 > r2) goto Lb5
            boolean r0 = r6.A()
            goto L98
        Lb5:
            boolean r0 = r3.requestFocus()
            goto L98
        Lba:
            if (r7 == r5) goto Lc9
            if (r7 != r1) goto Lbf
            goto Lc9
        Lbf:
            if (r7 == r4) goto Lc4
            r0 = 2
            if (r7 != r0) goto Lcd
        Lc4:
            boolean r2 = r6.A()
            goto Lcd
        Lc9:
            boolean r2 = r6.z()
        Lcd:
            if (r2 == 0) goto Ld6
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        Ld6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.d(int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !o(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f r10;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (r10 = r(childAt)) != null && r10.f6828b == this.f6803f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z10 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f6801e) == null || aVar.getCount() <= 1)) {
            this.O.finish();
            this.P.finish();
        } else {
            if (!this.O.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f6814q * width);
                this.O.setSize(height, width);
                z10 = false | this.O.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.P.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f6815r + 1.0f)) * width2);
                this.P.setSize(height2, width2);
                z10 |= this.P.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z10) {
            g1.g0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6811n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    protected boolean f(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && f(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z10 && view.canScrollHorizontally(-i10)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.f6801e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        if (this.f6796b0 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((g) this.f6798c0.get(i11).getLayoutParams()).f6837f;
    }

    public int getCurrentItem() {
        return this.f6803f;
    }

    public int getOffscreenPageLimit() {
        return this.f6821x;
    }

    public int getPageMargin() {
        return this.f6810m;
    }

    void h() {
        boolean z10;
        int count = this.f6801e.getCount();
        this.f6793a = count;
        if (this.f6795b.size() < (this.f6821x * 2) + 1 && this.f6795b.size() < count) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = this.f6803f;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < this.f6795b.size()) {
            f fVar = this.f6795b.get(i11);
            int itemPosition = this.f6801e.getItemPosition(fVar.f6827a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f6795b.remove(i11);
                    i11--;
                    if (!z11) {
                        this.f6801e.startUpdate((ViewGroup) this);
                        z11 = true;
                    }
                    this.f6801e.destroyItem((ViewGroup) this, fVar.f6828b, fVar.f6827a);
                    int i12 = this.f6803f;
                    if (i12 == fVar.f6828b) {
                        i10 = Math.max(0, Math.min(i12, count - 1));
                    }
                } else {
                    int i13 = fVar.f6828b;
                    if (i13 != itemPosition) {
                        if (i13 == this.f6803f) {
                            i10 = itemPosition;
                        }
                        fVar.f6828b = itemPosition;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        if (z11) {
            this.f6801e.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f6795b, f6790g0);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                g gVar = (g) getChildAt(i14).getLayoutParams();
                if (!gVar.f6832a) {
                    gVar.f6834c = 0.0f;
                }
            }
            N(i10, false, true);
            requestLayout();
        }
    }

    float m(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return d(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return A();
                } else {
                    return d(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                return z();
            } else {
                return d(17);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f6800d0);
        Scroller scroller = this.f6807j;
        if (scroller != null && !scroller.isFinished()) {
            this.f6807j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i10;
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.f6810m > 0 && this.f6811n != null && this.f6795b.size() > 0 && this.f6801e != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f12 = this.f6810m / width2;
            int i11 = 0;
            f fVar = this.f6795b.get(0);
            float f13 = fVar.f6831e;
            int size = this.f6795b.size();
            int i12 = fVar.f6828b;
            int i13 = this.f6795b.get(size - 1).f6828b;
            while (i12 < i13) {
                while (true) {
                    i10 = fVar.f6828b;
                    if (i12 <= i10 || i11 >= size) {
                        break;
                    }
                    i11++;
                    fVar = this.f6795b.get(i11);
                }
                if (i12 == i10) {
                    float f14 = fVar.f6831e;
                    float f15 = fVar.f6830d;
                    f10 = (f14 + f15) * width2;
                    f13 = f14 + f15 + f12;
                } else {
                    float pageWidth = this.f6801e.getPageWidth(i12);
                    f10 = (f13 + pageWidth) * width2;
                    f13 += pageWidth + f12;
                }
                if (this.f6810m + f10 > scrollX) {
                    f11 = f12;
                    this.f6811n.setBounds(Math.round(f10), this.f6812o, Math.round(this.f6810m + f10), this.f6813p);
                    this.f6811n.draw(canvas);
                } else {
                    f11 = f12;
                }
                if (f10 <= scrollX + width) {
                    i12++;
                    f12 = f11;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f10;
        int action = motionEvent.getAction() & LoaderCallbackInterface.INIT_FAILED;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.f6822y) {
                    return true;
                }
                if (this.f6823z) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        y(motionEvent);
                    }
                } else {
                    int i10 = this.H;
                    if (i10 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i10);
                        float x10 = motionEvent.getX(findPointerIndex);
                        float f11 = x10 - this.D;
                        float abs = Math.abs(f11);
                        float y10 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y10 - this.G);
                        int i11 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
                        if (i11 != 0 && !w(this.D, f11) && f(this, false, (int) f11, (int) x10, (int) y10)) {
                            this.D = x10;
                            this.E = y10;
                            this.f6823z = true;
                            return false;
                        }
                        int i12 = this.C;
                        if (abs > i12 && abs * 0.5f > abs2) {
                            this.f6822y = true;
                            J(true);
                            setScrollState(1);
                            float f12 = this.F;
                            float f13 = this.C;
                            if (i11 > 0) {
                                f10 = f12 + f13;
                            } else {
                                f10 = f12 - f13;
                            }
                            this.D = f10;
                            this.E = y10;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > i12) {
                            this.f6823z = true;
                        }
                        if (this.f6822y && C(x10)) {
                            g1.g0(this);
                        }
                    }
                }
            } else {
                float x11 = motionEvent.getX();
                this.F = x11;
                this.D = x11;
                float y11 = motionEvent.getY();
                this.G = y11;
                this.E = y11;
                this.H = motionEvent.getPointerId(0);
                this.f6823z = false;
                this.f6808k = true;
                this.f6807j.computeScrollOffset();
                if (this.f6802e0 == 2 && Math.abs(this.f6807j.getFinalX() - this.f6807j.getCurrX()) > this.M) {
                    this.f6807j.abortAnimation();
                    this.f6820w = false;
                    D();
                    this.f6822y = true;
                    J(true);
                    setScrollState(1);
                } else {
                    g(false);
                    this.f6822y = false;
                }
            }
            if (this.I == null) {
                this.I = VelocityTracker.obtain();
            }
            this.I.addMovement(motionEvent);
            return this.f6822y;
        }
        K();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        g gVar;
        g gVar2;
        boolean z10;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z11 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f6832a) {
                int i15 = gVar2.f6833b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                if (i17 != 48 && i17 != 80) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i16 != 3 && i16 != 5) {
                    z11 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z10) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else if (z11) {
                    i12 = 1073741824;
                } else {
                    i12 = Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i20 != -2) {
                    if (i20 == -1) {
                        i20 = measuredHeight;
                    }
                } else {
                    i20 = measuredHeight;
                    i14 = i12;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z10) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z11) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.f6816s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f6817t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f6818u = true;
        D();
        this.f6818u = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f6832a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f6834c), 1073741824), this.f6817t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f r10;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (r10 = r(childAt)) != null && r10.f6828b == this.f6803f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.a());
        androidx.viewpager.widget.a aVar = this.f6801e;
        if (aVar != null) {
            aVar.restoreState(lVar.f6841d, lVar.f6842e);
            N(lVar.f6840c, false, true);
            return;
        }
        this.f6804g = lVar.f6840c;
        this.f6805h = lVar.f6841d;
        this.f6806i = lVar.f6842e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f6840c = this.f6803f;
        androidx.viewpager.widget.a aVar = this.f6801e;
        if (aVar != null) {
            lVar.f6841d = aVar.saveState();
        }
        return lVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f6810m;
            F(i10, i12, i14, i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        float f10;
        if (this.N) {
            return true;
        }
        boolean z10 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f6801e) == null || aVar.getCount() == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & LoaderCallbackInterface.INIT_FAILED;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                y(motionEvent);
                                this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.D = motionEvent.getX(actionIndex);
                            this.H = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.f6822y) {
                        L(this.f6803f, true, 0, false);
                        z10 = K();
                    }
                } else {
                    if (!this.f6822y) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.H);
                        if (findPointerIndex == -1) {
                            z10 = K();
                        } else {
                            float x10 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x10 - this.D);
                            float y10 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y10 - this.E);
                            if (abs > this.C && abs > abs2) {
                                this.f6822y = true;
                                J(true);
                                float f11 = this.F;
                                if (x10 - f11 > 0.0f) {
                                    f10 = f11 + this.C;
                                } else {
                                    f10 = f11 - this.C;
                                }
                                this.D = f10;
                                this.E = y10;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.f6822y) {
                        z10 = false | C(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
                    }
                }
            } else if (this.f6822y) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, this.K);
                int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                this.f6820w = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                f s10 = s();
                float f12 = clientWidth;
                O(i(s10.f6828b, ((scrollX / f12) - s10.f6831e) / (s10.f6830d + (this.f6810m / f12)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)), true, true, xVelocity);
                z10 = K();
            }
        } else {
            this.f6807j.abortAnimation();
            this.f6820w = false;
            D();
            float x11 = motionEvent.getX();
            this.F = x11;
            this.D = x11;
            float y11 = motionEvent.getY();
            this.G = y11;
            this.E = y11;
            this.H = motionEvent.getPointerId(0);
        }
        if (z10) {
            g1.g0(this);
        }
        return true;
    }

    f q(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null && (parent instanceof View)) {
                    view = (View) parent;
                } else {
                    return null;
                }
            } else {
                return r(view);
            }
        }
    }

    f r(View view) {
        for (int i10 = 0; i10 < this.f6795b.size(); i10++) {
            f fVar = this.f6795b.get(i10);
            if (this.f6801e.isViewFromObject(view, fVar.f6827a)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f6818u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f6801e;
        if (aVar2 != null) {
            aVar2.setViewPagerObserver(null);
            this.f6801e.startUpdate((ViewGroup) this);
            for (int i10 = 0; i10 < this.f6795b.size(); i10++) {
                f fVar = this.f6795b.get(i10);
                this.f6801e.destroyItem((ViewGroup) this, fVar.f6828b, fVar.f6827a);
            }
            this.f6801e.finishUpdate((ViewGroup) this);
            this.f6795b.clear();
            G();
            this.f6803f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f6801e;
        this.f6801e = aVar;
        this.f6793a = 0;
        if (aVar != null) {
            if (this.f6809l == null) {
                this.f6809l = new k();
            }
            this.f6801e.setViewPagerObserver(this.f6809l);
            this.f6820w = false;
            boolean z10 = this.Q;
            this.Q = true;
            this.f6793a = this.f6801e.getCount();
            if (this.f6804g >= 0) {
                this.f6801e.restoreState(this.f6805h, this.f6806i);
                N(this.f6804g, false, true);
                this.f6804g = -1;
                this.f6805h = null;
                this.f6806i = null;
            } else if (!z10) {
                D();
            } else {
                requestLayout();
            }
        }
        List<i> list = this.f6794a0;
        if (list != null && !list.isEmpty()) {
            int size = this.f6794a0.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f6794a0.get(i11).a(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i10) {
        this.f6820w = false;
        N(i10, !this.Q, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.f6821x) {
            this.f6821x = i10;
            D();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.V = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f6810m;
        this.f6810m = i10;
        int width = getWidth();
        F(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f6811n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i10) {
        if (this.f6802e0 == i10) {
            return;
        }
        this.f6802e0 = i10;
        l(i10);
    }

    f t(int i10) {
        for (int i11 = 0; i11 < this.f6795b.size(); i11++) {
            f fVar = this.f6795b.get(i11);
            if (fVar.f6828b == i10) {
                return fVar;
            }
        }
        return null;
    }

    void u() {
        setWillNotDraw(false);
        setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        setFocusable(true);
        Context context = getContext();
        this.f6807j = new Scroller(context, f6791h0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f10);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.O = new EdgeEffect(context);
        this.P = new EdgeEffect(context);
        this.L = (int) (25.0f * f10);
        this.M = (int) (2.0f * f10);
        this.A = (int) (f10 * 16.0f);
        g1.p0(this, new h());
        if (g1.z(this) == 0) {
            g1.A0(this, 1);
        }
        g1.D0(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f6811n) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void x(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.T
            r1 = 1
            if (r0 <= 0) goto L6a
            int r0 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = 0
        L1a:
            if (r6 >= r5) goto L6a
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r8 = (androidx.viewpager.widget.ViewPager.g) r8
            boolean r9 = r8.f6832a
            if (r9 != 0) goto L2b
            goto L67
        L2b:
            int r8 = r8.f6833b
            r8 = r8 & 7
            if (r8 == r1) goto L4c
            r9 = 3
            if (r8 == r9) goto L46
            r9 = 5
            if (r8 == r9) goto L39
            r8 = r2
            goto L5b
        L39:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
            goto L58
        L46:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5b
        L4c:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
        L58:
            r10 = r8
            r8 = r2
            r2 = r10
        L5b:
            int r2 = r2 + r0
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L66
            r7.offsetLeftAndRight(r2)
        L66:
            r2 = r8
        L67:
            int r6 = r6 + 1
            goto L1a
        L6a:
            r11.j(r12, r13, r14)
            r11.S = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.x(int, float, int):void");
    }

    boolean z() {
        int i10 = this.f6803f;
        if (i10 > 0) {
            M(i10 - 1, true);
            return true;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static class g extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6832a;

        /* renamed from: b  reason: collision with root package name */
        public int f6833b;

        /* renamed from: c  reason: collision with root package name */
        float f6834c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6835d;

        /* renamed from: e  reason: collision with root package name */
        int f6836e;

        /* renamed from: f  reason: collision with root package name */
        int f6837f;

        public g() {
            super(-1, -1);
            this.f6834c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6834c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f6789f0);
            this.f6833b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(androidx.core.content.b.getDrawable(getContext(), i10));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6795b = new ArrayList<>();
        this.f6797c = new f();
        this.f6799d = new Rect();
        this.f6804g = -1;
        this.f6805h = null;
        this.f6806i = null;
        this.f6814q = -3.4028235E38f;
        this.f6815r = Float.MAX_VALUE;
        this.f6821x = 1;
        this.H = -1;
        this.Q = true;
        this.R = false;
        this.f6800d0 = new c();
        this.f6802e0 = 0;
        u();
    }
}
