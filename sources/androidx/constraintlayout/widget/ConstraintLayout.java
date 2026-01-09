package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.internal.http2.Http2Connection;
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: x  reason: collision with root package name */
    private static g f4127x;

    /* renamed from: a  reason: collision with root package name */
    SparseArray<View> f4128a;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<androidx.constraintlayout.widget.a> f4129b;

    /* renamed from: c  reason: collision with root package name */
    protected androidx.constraintlayout.core.widgets.d f4130c;

    /* renamed from: d  reason: collision with root package name */
    private int f4131d;

    /* renamed from: e  reason: collision with root package name */
    private int f4132e;

    /* renamed from: f  reason: collision with root package name */
    private int f4133f;

    /* renamed from: g  reason: collision with root package name */
    private int f4134g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f4135h;

    /* renamed from: i  reason: collision with root package name */
    private int f4136i;

    /* renamed from: j  reason: collision with root package name */
    private androidx.constraintlayout.widget.c f4137j;

    /* renamed from: k  reason: collision with root package name */
    protected androidx.constraintlayout.widget.b f4138k;

    /* renamed from: l  reason: collision with root package name */
    private int f4139l;

    /* renamed from: m  reason: collision with root package name */
    private HashMap<String, Integer> f4140m;

    /* renamed from: n  reason: collision with root package name */
    private int f4141n;

    /* renamed from: o  reason: collision with root package name */
    private int f4142o;

    /* renamed from: p  reason: collision with root package name */
    int f4143p;

    /* renamed from: q  reason: collision with root package name */
    int f4144q;

    /* renamed from: r  reason: collision with root package name */
    int f4145r;

    /* renamed from: s  reason: collision with root package name */
    int f4146s;

    /* renamed from: t  reason: collision with root package name */
    private SparseArray<ConstraintWidget> f4147t;

    /* renamed from: u  reason: collision with root package name */
    c f4148u;

    /* renamed from: v  reason: collision with root package name */
    private int f4149v;

    /* renamed from: w  reason: collision with root package name */
    private int f4150w;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4151a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f4151a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4151a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4151a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4151a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements b.InterfaceC0041b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f4202a;

        /* renamed from: b  reason: collision with root package name */
        int f4203b;

        /* renamed from: c  reason: collision with root package name */
        int f4204c;

        /* renamed from: d  reason: collision with root package name */
        int f4205d;

        /* renamed from: e  reason: collision with root package name */
        int f4206e;

        /* renamed from: f  reason: collision with root package name */
        int f4207f;

        /* renamed from: g  reason: collision with root package name */
        int f4208g;

        public c(ConstraintLayout constraintLayout) {
            this.f4202a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                if ((mode == Integer.MIN_VALUE || mode == 0) && i12 == size) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0041b
        public final void a() {
            int childCount = this.f4202a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f4202a.getChildAt(i10);
                if (childAt instanceof f) {
                    ((f) childAt).a(this.f4202a);
                }
            }
            int size = this.f4202a.f4129b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.a) this.f4202a.f4129b.get(i11)).p(this.f4202a);
                }
            }
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0041b
        public final void b(ConstraintWidget constraintWidget, b.a aVar) {
            int makeMeasureSpec;
            int makeMeasureSpec2;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            int baseline;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            boolean z16;
            boolean z17;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            boolean z22;
            boolean z23;
            boolean z24;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.V() == 8 && !constraintWidget.j0()) {
                aVar.f3890e = 0;
                aVar.f3891f = 0;
                aVar.f3892g = 0;
            } else if (constraintWidget.K() == null) {
            } else {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f3886a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f3887b;
                int i15 = aVar.f3888c;
                int i16 = aVar.f3889d;
                int i17 = this.f4203b + this.f4204c;
                int i18 = this.f4205d;
                View view = (View) constraintWidget.s();
                int[] iArr = a.f4151a;
                int i19 = iArr[dimensionBehaviour.ordinal()];
                if (i19 != 1) {
                    if (i19 != 2) {
                        if (i19 != 3) {
                            if (i19 != 4) {
                                makeMeasureSpec = 0;
                            } else {
                                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4207f, i18, -2);
                                if (constraintWidget.f3847w == 1) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                int i20 = aVar.f3895j;
                                if (i20 == b.a.f3884l || i20 == b.a.f3885m) {
                                    if (view.getMeasuredHeight() == constraintWidget.x()) {
                                        z23 = true;
                                    } else {
                                        z23 = false;
                                    }
                                    if (aVar.f3895j != b.a.f3885m && z22 && ((!z22 || !z23) && !(view instanceof f) && !constraintWidget.n0())) {
                                        z24 = false;
                                    } else {
                                        z24 = true;
                                    }
                                    if (z24) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.W(), 1073741824);
                                    }
                                }
                            }
                        } else {
                            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4207f, i18 + constraintWidget.B(), -1);
                        }
                    } else {
                        makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4207f, i18, -2);
                    }
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                int i21 = iArr[dimensionBehaviour2.ordinal()];
                if (i21 != 1) {
                    if (i21 != 2) {
                        if (i21 != 3) {
                            if (i21 != 4) {
                                makeMeasureSpec2 = 0;
                            } else {
                                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4208g, i17, -2);
                                if (constraintWidget.f3849x == 1) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                int i22 = aVar.f3895j;
                                if (i22 == b.a.f3884l || i22 == b.a.f3885m) {
                                    if (view.getMeasuredWidth() == constraintWidget.W()) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    if (aVar.f3895j != b.a.f3885m && z19 && ((!z19 || !z20) && !(view instanceof f) && !constraintWidget.o0())) {
                                        z21 = false;
                                    } else {
                                        z21 = true;
                                    }
                                    if (z21) {
                                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.x(), 1073741824);
                                    }
                                }
                            }
                        } else {
                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4208g, i17 + constraintWidget.U(), -1);
                        }
                    } else {
                        makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4208g, i17, -2);
                    }
                } else {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                }
                androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.K();
                if (dVar != null && androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.f4136i, 256) && view.getMeasuredWidth() == constraintWidget.W() && view.getMeasuredWidth() < dVar.W() && view.getMeasuredHeight() == constraintWidget.x() && view.getMeasuredHeight() < dVar.x() && view.getBaseline() == constraintWidget.p() && !constraintWidget.m0()) {
                    if (d(constraintWidget.C(), makeMeasureSpec, constraintWidget.W()) && d(constraintWidget.D(), makeMeasureSpec2, constraintWidget.x())) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        aVar.f3890e = constraintWidget.W();
                        aVar.f3891f = constraintWidget.x();
                        aVar.f3892g = constraintWidget.p();
                        return;
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour2 != dimensionBehaviour4 && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.FIXED) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (dimensionBehaviour != dimensionBehaviour4 && dimensionBehaviour != ConstraintWidget.DimensionBehaviour.FIXED) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z10 && constraintWidget.f3810d0 > 0.0f) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z11 && constraintWidget.f3810d0 > 0.0f) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (view == null) {
                    return;
                }
                b bVar = (b) view.getLayoutParams();
                int i23 = aVar.f3895j;
                if (i23 != b.a.f3884l && i23 != b.a.f3885m && z10 && constraintWidget.f3847w == 0 && z11 && constraintWidget.f3849x == 0) {
                    i14 = -1;
                    i12 = 0;
                    baseline = 0;
                    i10 = 0;
                } else {
                    if ((view instanceof h) && (constraintWidget instanceof androidx.constraintlayout.core.widgets.h)) {
                        ((h) view).t((androidx.constraintlayout.core.widgets.h) constraintWidget, makeMeasureSpec, makeMeasureSpec2);
                    } else {
                        view.measure(makeMeasureSpec, makeMeasureSpec2);
                    }
                    constraintWidget.V0(makeMeasureSpec, makeMeasureSpec2);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    int i24 = constraintWidget.f3853z;
                    if (i24 > 0) {
                        i10 = Math.max(i24, measuredWidth);
                    } else {
                        i10 = measuredWidth;
                    }
                    int i25 = constraintWidget.A;
                    if (i25 > 0) {
                        i10 = Math.min(i25, i10);
                    }
                    int i26 = constraintWidget.C;
                    if (i26 > 0) {
                        i12 = Math.max(i26, measuredHeight);
                        i11 = makeMeasureSpec;
                    } else {
                        i11 = makeMeasureSpec;
                        i12 = measuredHeight;
                    }
                    int i27 = constraintWidget.D;
                    if (i27 > 0) {
                        i12 = Math.min(i27, i12);
                    }
                    if (!androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.f4136i, 1)) {
                        if (z14 && z12) {
                            i10 = (int) ((i12 * constraintWidget.f3810d0) + 0.5f);
                        } else if (z15 && z13) {
                            i12 = (int) ((i10 / constraintWidget.f3810d0) + 0.5f);
                        }
                    }
                    if (measuredWidth != i10 || measuredHeight != i12) {
                        if (measuredWidth != i10) {
                            i13 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                        } else {
                            i13 = i11;
                        }
                        if (measuredHeight != i12) {
                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                        }
                        view.measure(i13, makeMeasureSpec2);
                        constraintWidget.V0(i13, makeMeasureSpec2);
                        i10 = view.getMeasuredWidth();
                        i12 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i14 = -1;
                }
                if (baseline != i14) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (i10 == aVar.f3888c && i12 == aVar.f3889d) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                aVar.f3894i = z17;
                if (bVar.f4165g0) {
                    z16 = true;
                }
                if (z16 && baseline != -1 && constraintWidget.p() != baseline) {
                    aVar.f3894i = true;
                }
                aVar.f3890e = i10;
                aVar.f3891f = i12;
                aVar.f3893h = z16;
                aVar.f3892g = baseline;
            }
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f4203b = i12;
            this.f4204c = i13;
            this.f4205d = i14;
            this.f4206e = i15;
            this.f4207f = i10;
            this.f4208g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4128a = new SparseArray<>();
        this.f4129b = new ArrayList<>(4);
        this.f4130c = new androidx.constraintlayout.core.widgets.d();
        this.f4131d = 0;
        this.f4132e = 0;
        this.f4133f = Integer.MAX_VALUE;
        this.f4134g = Integer.MAX_VALUE;
        this.f4135h = true;
        this.f4136i = 257;
        this.f4137j = null;
        this.f4138k = null;
        this.f4139l = -1;
        this.f4140m = new HashMap<>();
        this.f4141n = -1;
        this.f4142o = -1;
        this.f4143p = -1;
        this.f4144q = -1;
        this.f4145r = 0;
        this.f4146s = 0;
        this.f4147t = new SparseArray<>();
        this.f4148u = new c(this);
        this.f4149v = 0;
        this.f4150w = 0;
        q(attributeSet, 0, 0);
    }

    private boolean A() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            w();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    public static g getSharedValues() {
        if (f4127x == null) {
            f4127x = new g();
        }
        return f4127x;
    }

    private final ConstraintWidget h(int i10) {
        if (i10 == 0) {
            return this.f4130c;
        }
        View view = this.f4128a.get(i10);
        if (view == null && (view = findViewById(i10)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f4130c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f4195v0;
    }

    private void q(AttributeSet attributeSet, int i10, int i11) {
        this.f4130c.B0(this);
        this.f4130c.V1(this.f4148u);
        this.f4128a.put(getId(), this);
        this.f4137j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i10, i11);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = obtainStyledAttributes.getIndex(i12);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f4131d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4131d);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f4132e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4132e);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f4133f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4133f);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f4134g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4134g);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f4136i = obtainStyledAttributes.getInt(index, this.f4136i);
                } else if (index == R$styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f4138k = null;
                        }
                    }
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        this.f4137j = cVar;
                        cVar.n(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f4137j = null;
                    }
                    this.f4139l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4130c.W1(this.f4136i);
    }

    private void s() {
        this.f4135h = true;
        this.f4141n = -1;
        this.f4142o = -1;
        this.f4143p = -1;
        this.f4144q = -1;
        this.f4145r = 0;
        this.f4146s = 0;
    }

    private void w() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ConstraintWidget p10 = p(getChildAt(i10));
            if (p10 != null) {
                p10.t0();
            }
        }
        if (isInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    h(childAt.getId()).C0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f4139l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f4139l && (childAt2 instanceof d)) {
                    this.f4137j = ((d) childAt2).getConstraintSet();
                }
            }
        }
        androidx.constraintlayout.widget.c cVar = this.f4137j;
        if (cVar != null) {
            cVar.d(this, true);
        }
        this.f4130c.u1();
        int size = this.f4129b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f4129b.get(i13).r(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof f) {
                ((f) childAt3).b(this);
            }
        }
        this.f4147t.clear();
        this.f4147t.put(0, this.f4130c);
        this.f4147t.put(getId(), this.f4130c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f4147t.put(childAt4.getId(), p(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            ConstraintWidget p11 = p(childAt5);
            if (p11 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.f4130c.a(p11);
                d(isInEditMode, childAt5, p11, bVar, this.f4147t);
            }
        }
    }

    private void z(ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray, int i10, ConstraintAnchor.Type type) {
        View view = this.f4128a.get(i10);
        ConstraintWidget constraintWidget2 = sparseArray.get(i10);
        if (constraintWidget2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f4165g0 = true;
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
            if (type == type2) {
                b bVar2 = (b) view.getLayoutParams();
                bVar2.f4165g0 = true;
                bVar2.f4195v0.K0(true);
            }
            constraintWidget.o(type2).b(constraintWidget2.o(type), bVar.D, bVar.C, true);
            constraintWidget.K0(true);
            constraintWidget.o(ConstraintAnchor.Type.TOP).q();
            constraintWidget.o(ConstraintAnchor.Type.BOTTOM).q();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    protected void d(boolean z10, View view, ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        int i10;
        bVar.a();
        bVar.f4197w0 = false;
        constraintWidget.j1(view.getVisibility());
        if (bVar.f4171j0) {
            constraintWidget.T0(true);
            constraintWidget.j1(8);
        }
        constraintWidget.B0(view);
        if (view instanceof androidx.constraintlayout.widget.a) {
            ((androidx.constraintlayout.widget.a) view).n(constraintWidget, this.f4130c.P1());
        }
        if (bVar.f4167h0) {
            androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
            int i11 = bVar.f4189s0;
            int i12 = bVar.f4191t0;
            float f10 = bVar.f4193u0;
            if (f10 != -1.0f) {
                fVar.z1(f10);
                return;
            } else if (i11 != -1) {
                fVar.x1(i11);
                return;
            } else if (i12 != -1) {
                fVar.y1(i12);
                return;
            } else {
                return;
            }
        }
        int i13 = bVar.f4175l0;
        int i14 = bVar.f4177m0;
        int i15 = bVar.f4179n0;
        int i16 = bVar.f4181o0;
        int i17 = bVar.f4183p0;
        int i18 = bVar.f4185q0;
        float f11 = bVar.f4187r0;
        int i19 = bVar.f4182p;
        if (i19 != -1) {
            ConstraintWidget constraintWidget6 = sparseArray.get(i19);
            if (constraintWidget6 != null) {
                constraintWidget.l(constraintWidget6, bVar.f4186r, bVar.f4184q);
            }
        } else {
            if (i13 != -1) {
                ConstraintWidget constraintWidget7 = sparseArray.get(i13);
                if (constraintWidget7 != null) {
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                    constraintWidget.e0(type, constraintWidget7, type, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            } else if (i14 != -1 && (constraintWidget2 = sparseArray.get(i14)) != null) {
                constraintWidget.e0(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
            }
            if (i15 != -1) {
                ConstraintWidget constraintWidget8 = sparseArray.get(i15);
                if (constraintWidget8 != null) {
                    constraintWidget.e0(ConstraintAnchor.Type.RIGHT, constraintWidget8, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (constraintWidget3 = sparseArray.get(i16)) != null) {
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.e0(type2, constraintWidget3, type2, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i20 = bVar.f4168i;
            if (i20 != -1) {
                ConstraintWidget constraintWidget9 = sparseArray.get(i20);
                if (constraintWidget9 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.e0(type3, constraintWidget9, type3, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f4198x);
                }
            } else {
                int i21 = bVar.f4170j;
                if (i21 != -1 && (constraintWidget4 = sparseArray.get(i21)) != null) {
                    constraintWidget.e0(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f4198x);
                }
            }
            int i22 = bVar.f4172k;
            if (i22 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i22);
                if (constraintWidget10 != null) {
                    constraintWidget.e0(ConstraintAnchor.Type.BOTTOM, constraintWidget10, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f4200z);
                }
            } else {
                int i23 = bVar.f4174l;
                if (i23 != -1 && (constraintWidget5 = sparseArray.get(i23)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.e0(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f4200z);
                }
            }
            int i24 = bVar.f4176m;
            if (i24 != -1) {
                z(constraintWidget, bVar, sparseArray, i24, ConstraintAnchor.Type.BASELINE);
            } else {
                int i25 = bVar.f4178n;
                if (i25 != -1) {
                    z(constraintWidget, bVar, sparseArray, i25, ConstraintAnchor.Type.TOP);
                } else {
                    int i26 = bVar.f4180o;
                    if (i26 != -1) {
                        z(constraintWidget, bVar, sparseArray, i26, ConstraintAnchor.Type.BOTTOM);
                    }
                }
            }
            if (f11 >= 0.0f) {
                constraintWidget.M0(f11);
            }
            float f12 = bVar.H;
            if (f12 >= 0.0f) {
                constraintWidget.d1(f12);
            }
        }
        if (z10 && ((i10 = bVar.X) != -1 || bVar.Y != -1)) {
            constraintWidget.b1(i10, bVar.Y);
        }
        if (!bVar.f4161e0) {
            if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
                if (bVar.f4153a0) {
                    constraintWidget.P0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                } else {
                    constraintWidget.P0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                constraintWidget.o(ConstraintAnchor.Type.LEFT).f3799g = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                constraintWidget.o(ConstraintAnchor.Type.RIGHT).f3799g = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            } else {
                constraintWidget.P0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                constraintWidget.k1(0);
            }
        } else {
            constraintWidget.P0(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.k1(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                constraintWidget.P0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        }
        if (!bVar.f4163f0) {
            if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
                if (bVar.f4155b0) {
                    constraintWidget.g1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                } else {
                    constraintWidget.g1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                constraintWidget.o(ConstraintAnchor.Type.TOP).f3799g = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                constraintWidget.o(ConstraintAnchor.Type.BOTTOM).f3799g = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            } else {
                constraintWidget.g1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                constraintWidget.L0(0);
            }
        } else {
            constraintWidget.g1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.L0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                constraintWidget.g1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        }
        constraintWidget.D0(bVar.I);
        constraintWidget.R0(bVar.L);
        constraintWidget.i1(bVar.M);
        constraintWidget.N0(bVar.N);
        constraintWidget.e1(bVar.O);
        constraintWidget.l1(bVar.f4159d0);
        constraintWidget.Q0(bVar.P, bVar.R, bVar.T, bVar.V);
        constraintWidget.h1(bVar.Q, bVar.S, bVar.U, bVar.W);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f4129b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f4129b.get(i10).q(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(SchemaConstants.SEPARATOR_COMMA);
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((parseInt / 1080.0f) * width);
                        int i13 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i12;
                        float f11 = i13;
                        float f12 = i12 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float parseInt4 = i13 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f12, f11, f12, parseInt4, paint);
                        canvas.drawLine(f12, parseInt4, f10, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f12, f11, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: e */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void forceLayout() {
        s();
        super.forceLayout();
    }

    public Object g(int i10, Object obj) {
        if (i10 == 0 && (obj instanceof String)) {
            String str = (String) obj;
            HashMap<String, Integer> hashMap = this.f4140m;
            if (hashMap != null && hashMap.containsKey(str)) {
                return this.f4140m.get(str);
            }
            return null;
        }
        return null;
    }

    public int getMaxHeight() {
        return this.f4134g;
    }

    public int getMaxWidth() {
        return this.f4133f;
    }

    public int getMinHeight() {
        return this.f4132e;
    }

    public int getMinWidth() {
        return this.f4131d;
    }

    public int getOptimizationLevel() {
        return this.f4130c.J1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f4130c.f3831o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.f4130c.f3831o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.f4130c.f3831o = "parent";
            }
        }
        if (this.f4130c.t() == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.f4130c;
            dVar.C0(dVar.f3831o);
            Log.v("ConstraintLayout", " setDebugName " + this.f4130c.t());
        }
        Iterator<ConstraintWidget> it2 = this.f4130c.r1().iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            View view = (View) next.s();
            if (view != null) {
                if (next.f3831o == null && (id2 = view.getId()) != -1) {
                    next.f3831o = getContext().getResources().getResourceEntryName(id2);
                }
                if (next.t() == null) {
                    next.C0(next.f3831o);
                    Log.v("ConstraintLayout", " setDebugName " + next.t());
                }
            }
        }
        this.f4130c.O(sb2);
        return sb2.toString();
    }

    public View l(int i10) {
        return this.f4128a.get(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = bVar.f4195v0;
            if ((childAt.getVisibility() != 8 || bVar.f4167h0 || bVar.f4169i0 || bVar.f4173k0 || isInEditMode) && !bVar.f4171j0) {
                int X = constraintWidget.X();
                int Y = constraintWidget.Y();
                int W = constraintWidget.W() + X;
                int x10 = constraintWidget.x() + Y;
                childAt.layout(X, Y, W, x10);
                if ((childAt instanceof f) && (content = ((f) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(X, Y, W, x10);
                }
            }
        }
        int size = this.f4129b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f4129b.get(i15).o(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f4149v == i10) {
            int i12 = this.f4150w;
        }
        if (!this.f4135h) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                } else if (getChildAt(i13).isLayoutRequested()) {
                    this.f4135h = true;
                    break;
                } else {
                    i13++;
                }
            }
        }
        boolean z10 = this.f4135h;
        this.f4149v = i10;
        this.f4150w = i11;
        this.f4130c.Y1(r());
        if (this.f4135h) {
            this.f4135h = false;
            if (A()) {
                this.f4130c.a2();
            }
        }
        v(this.f4130c, this.f4136i, i10, i11);
        u(i10, i11, this.f4130c.W(), this.f4130c.x(), this.f4130c.Q1(), this.f4130c.O1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget p10 = p(view);
        if ((view instanceof Guideline) && !(p10 instanceof androidx.constraintlayout.core.widgets.f)) {
            b bVar = (b) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f();
            bVar.f4195v0 = fVar;
            bVar.f4167h0 = true;
            fVar.A1(bVar.Z);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) view;
            aVar.s();
            ((b) view.getLayoutParams()).f4169i0 = true;
            if (!this.f4129b.contains(aVar)) {
                this.f4129b.add(aVar);
            }
        }
        this.f4128a.put(view.getId(), view);
        this.f4135h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f4128a.remove(view.getId());
        this.f4130c.t1(p(view));
        this.f4129b.remove(view);
        this.f4135h = true;
    }

    public final ConstraintWidget p(View view) {
        if (view == this) {
            return this.f4130c;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f4195v0;
            }
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f4195v0;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean r() {
        boolean z10;
        if ((getContext().getApplicationInfo().flags & 4194304) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || 1 != getLayoutDirection()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        s();
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c cVar) {
        this.f4137j = cVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f4128a.remove(getId());
        super.setId(i10);
        this.f4128a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f4134g) {
            return;
        }
        this.f4134g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f4133f) {
            return;
        }
        this.f4133f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f4132e) {
            return;
        }
        this.f4132e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f4131d) {
            return;
        }
        this.f4131d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(e eVar) {
        androidx.constraintlayout.widget.b bVar = this.f4138k;
        if (bVar != null) {
            bVar.c(eVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f4136i = i10;
        this.f4130c.W1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected void t(int i10) {
        this.f4138k = new androidx.constraintlayout.widget.b(getContext(), this, i10);
    }

    protected void u(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f4148u;
        int i14 = cVar.f4206e;
        int resolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f4205d, i10, 0);
        int min = Math.min(this.f4133f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f4134g, View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215);
        if (z10) {
            min |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z11) {
            min2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(min, min2);
        this.f4141n = min;
        this.f4142o = min2;
    }

    protected void v(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i14 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f4148u.c(i11, i12, max, max2, paddingWidth, i14);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            i13 = Math.max(0, getPaddingLeft());
        } else if (r()) {
            i13 = max4;
        } else {
            i13 = max3;
        }
        int i15 = size - paddingWidth;
        int i16 = size2 - i14;
        y(dVar, mode, i15, mode2, i16);
        dVar.R1(i10, mode, i15, mode2, i16, this.f4141n, this.f4142o, i13, max);
    }

    public void x(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f4140m == null) {
                this.f4140m = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f4140m.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    protected void y(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12, int i13) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        c cVar = this.f4148u;
        int i14 = cVar.f4206e;
        int i15 = cVar.f4205d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i10 != Integer.MIN_VALUE) {
            if (i10 != 0) {
                if (i10 != 1073741824) {
                    dimensionBehaviour = dimensionBehaviour2;
                    i11 = 0;
                } else {
                    i11 = Math.min(this.f4133f - i15, i11);
                    dimensionBehaviour = dimensionBehaviour2;
                }
            } else {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (childCount == 0) {
                    i11 = Math.max(0, this.f4131d);
                }
                i11 = 0;
            }
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f4131d);
            }
        }
        if (i12 != Integer.MIN_VALUE) {
            if (i12 != 0) {
                if (i12 == 1073741824) {
                    i13 = Math.min(this.f4134g - i14, i13);
                }
                i13 = 0;
            } else {
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (childCount == 0) {
                    i13 = Math.max(0, this.f4132e);
                }
                i13 = 0;
            }
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f4132e);
            }
        }
        if (i11 != dVar.W() || i13 != dVar.x()) {
            dVar.N1();
        }
        dVar.m1(0);
        dVar.n1(0);
        dVar.X0(this.f4133f - i15);
        dVar.W0(this.f4134g - i14);
        dVar.a1(0);
        dVar.Z0(0);
        dVar.P0(dimensionBehaviour);
        dVar.k1(i11);
        dVar.g1(dimensionBehaviour2);
        dVar.L0(i13);
        dVar.a1(this.f4131d - i15);
        dVar.Z0(this.f4132e - i14);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f4128a = new SparseArray<>();
        this.f4129b = new ArrayList<>(4);
        this.f4130c = new androidx.constraintlayout.core.widgets.d();
        this.f4131d = 0;
        this.f4132e = 0;
        this.f4133f = Integer.MAX_VALUE;
        this.f4134g = Integer.MAX_VALUE;
        this.f4135h = true;
        this.f4136i = 257;
        this.f4137j = null;
        this.f4138k = null;
        this.f4139l = -1;
        this.f4140m = new HashMap<>();
        this.f4141n = -1;
        this.f4142o = -1;
        this.f4143p = -1;
        this.f4144q = -1;
        this.f4145r = 0;
        this.f4146s = 0;
        this.f4147t = new SparseArray<>();
        this.f4148u = new c(this);
        this.f4149v = 0;
        this.f4150w = 0;
        q(attributeSet, i10, 0);
    }

    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* renamed from: a  reason: collision with root package name */
        public int f4152a;

        /* renamed from: a0  reason: collision with root package name */
        public boolean f4153a0;

        /* renamed from: b  reason: collision with root package name */
        public int f4154b;

        /* renamed from: b0  reason: collision with root package name */
        public boolean f4155b0;

        /* renamed from: c  reason: collision with root package name */
        public float f4156c;

        /* renamed from: c0  reason: collision with root package name */
        public String f4157c0;

        /* renamed from: d  reason: collision with root package name */
        public boolean f4158d;

        /* renamed from: d0  reason: collision with root package name */
        public int f4159d0;

        /* renamed from: e  reason: collision with root package name */
        public int f4160e;

        /* renamed from: e0  reason: collision with root package name */
        boolean f4161e0;

        /* renamed from: f  reason: collision with root package name */
        public int f4162f;

        /* renamed from: f0  reason: collision with root package name */
        boolean f4163f0;

        /* renamed from: g  reason: collision with root package name */
        public int f4164g;

        /* renamed from: g0  reason: collision with root package name */
        boolean f4165g0;

        /* renamed from: h  reason: collision with root package name */
        public int f4166h;

        /* renamed from: h0  reason: collision with root package name */
        boolean f4167h0;

        /* renamed from: i  reason: collision with root package name */
        public int f4168i;

        /* renamed from: i0  reason: collision with root package name */
        boolean f4169i0;

        /* renamed from: j  reason: collision with root package name */
        public int f4170j;

        /* renamed from: j0  reason: collision with root package name */
        boolean f4171j0;

        /* renamed from: k  reason: collision with root package name */
        public int f4172k;

        /* renamed from: k0  reason: collision with root package name */
        boolean f4173k0;

        /* renamed from: l  reason: collision with root package name */
        public int f4174l;

        /* renamed from: l0  reason: collision with root package name */
        int f4175l0;

        /* renamed from: m  reason: collision with root package name */
        public int f4176m;

        /* renamed from: m0  reason: collision with root package name */
        int f4177m0;

        /* renamed from: n  reason: collision with root package name */
        public int f4178n;

        /* renamed from: n0  reason: collision with root package name */
        int f4179n0;

        /* renamed from: o  reason: collision with root package name */
        public int f4180o;

        /* renamed from: o0  reason: collision with root package name */
        int f4181o0;

        /* renamed from: p  reason: collision with root package name */
        public int f4182p;

        /* renamed from: p0  reason: collision with root package name */
        int f4183p0;

        /* renamed from: q  reason: collision with root package name */
        public int f4184q;

        /* renamed from: q0  reason: collision with root package name */
        int f4185q0;

        /* renamed from: r  reason: collision with root package name */
        public float f4186r;

        /* renamed from: r0  reason: collision with root package name */
        float f4187r0;

        /* renamed from: s  reason: collision with root package name */
        public int f4188s;

        /* renamed from: s0  reason: collision with root package name */
        int f4189s0;

        /* renamed from: t  reason: collision with root package name */
        public int f4190t;

        /* renamed from: t0  reason: collision with root package name */
        int f4191t0;

        /* renamed from: u  reason: collision with root package name */
        public int f4192u;

        /* renamed from: u0  reason: collision with root package name */
        float f4193u0;

        /* renamed from: v  reason: collision with root package name */
        public int f4194v;

        /* renamed from: v0  reason: collision with root package name */
        ConstraintWidget f4195v0;

        /* renamed from: w  reason: collision with root package name */
        public int f4196w;

        /* renamed from: w0  reason: collision with root package name */
        public boolean f4197w0;

        /* renamed from: x  reason: collision with root package name */
        public int f4198x;

        /* renamed from: y  reason: collision with root package name */
        public int f4199y;

        /* renamed from: z  reason: collision with root package name */
        public int f4200z;

        /* loaded from: classes.dex */
        private static class a {

            /* renamed from: a  reason: collision with root package name */
            public static final SparseIntArray f4201a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f4201a = sparseIntArray;
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4152a = -1;
            this.f4154b = -1;
            this.f4156c = -1.0f;
            this.f4158d = true;
            this.f4160e = -1;
            this.f4162f = -1;
            this.f4164g = -1;
            this.f4166h = -1;
            this.f4168i = -1;
            this.f4170j = -1;
            this.f4172k = -1;
            this.f4174l = -1;
            this.f4176m = -1;
            this.f4178n = -1;
            this.f4180o = -1;
            this.f4182p = -1;
            this.f4184q = 0;
            this.f4186r = 0.0f;
            this.f4188s = -1;
            this.f4190t = -1;
            this.f4192u = -1;
            this.f4194v = -1;
            this.f4196w = Integer.MIN_VALUE;
            this.f4198x = Integer.MIN_VALUE;
            this.f4199y = Integer.MIN_VALUE;
            this.f4200z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4153a0 = false;
            this.f4155b0 = false;
            this.f4157c0 = null;
            this.f4159d0 = 0;
            this.f4161e0 = true;
            this.f4163f0 = true;
            this.f4165g0 = false;
            this.f4167h0 = false;
            this.f4169i0 = false;
            this.f4171j0 = false;
            this.f4173k0 = false;
            this.f4175l0 = -1;
            this.f4177m0 = -1;
            this.f4179n0 = -1;
            this.f4181o0 = -1;
            this.f4183p0 = Integer.MIN_VALUE;
            this.f4185q0 = Integer.MIN_VALUE;
            this.f4187r0 = 0.5f;
            this.f4195v0 = new ConstraintWidget();
            this.f4197w0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = a.f4201a.get(index);
                switch (i11) {
                    case 1:
                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f4182p);
                        this.f4182p = resourceId;
                        if (resourceId == -1) {
                            this.f4182p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f4184q = obtainStyledAttributes.getDimensionPixelSize(index, this.f4184q);
                        break;
                    case 4:
                        float f10 = obtainStyledAttributes.getFloat(index, this.f4186r) % 360.0f;
                        this.f4186r = f10;
                        if (f10 < 0.0f) {
                            this.f4186r = (360.0f - f10) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f4152a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4152a);
                        break;
                    case 6:
                        this.f4154b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4154b);
                        break;
                    case 7:
                        this.f4156c = obtainStyledAttributes.getFloat(index, this.f4156c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f4160e);
                        this.f4160e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f4160e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f4162f);
                        this.f4162f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f4162f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f4164g);
                        this.f4164g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f4164g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f4166h);
                        this.f4166h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f4166h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f4168i);
                        this.f4168i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f4168i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f4170j);
                        this.f4170j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f4170j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f4172k);
                        this.f4172k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f4172k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f4174l);
                        this.f4174l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f4174l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f4176m);
                        this.f4176m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f4176m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f4188s);
                        this.f4188s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f4188s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f4190t);
                        this.f4190t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f4190t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f4192u);
                        this.f4192u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f4192u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f4194v);
                        this.f4194v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f4194v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f4196w = obtainStyledAttributes.getDimensionPixelSize(index, this.f4196w);
                        break;
                    case 22:
                        this.f4198x = obtainStyledAttributes.getDimensionPixelSize(index, this.f4198x);
                        break;
                    case 23:
                        this.f4199y = obtainStyledAttributes.getDimensionPixelSize(index, this.f4199y);
                        break;
                    case 24:
                        this.f4200z = obtainStyledAttributes.getDimensionPixelSize(index, this.f4200z);
                        break;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f4153a0 = obtainStyledAttributes.getBoolean(index, this.f4153a0);
                        break;
                    case 28:
                        this.f4155b0 = obtainStyledAttributes.getBoolean(index, this.f4155b0);
                        break;
                    case 29:
                        this.G = obtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = obtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i12 = obtainStyledAttributes.getInt(index, 0);
                        this.P = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.Q = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                androidx.constraintlayout.widget.c.s(this, obtainStyledAttributes.getString(index));
                                continue;
                            case 45:
                                this.L = obtainStyledAttributes.getFloat(index, this.L);
                                continue;
                            case 46:
                                this.M = obtainStyledAttributes.getFloat(index, this.M);
                                continue;
                            case 47:
                                this.N = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.O = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.X = obtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                continue;
                            case 50:
                                this.Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                continue;
                            case 51:
                                this.f4157c0 = obtainStyledAttributes.getString(index);
                                continue;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f4178n);
                                this.f4178n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f4178n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    continue;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f4180o);
                                this.f4180o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f4180o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    continue;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                continue;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                continue;
                            default:
                                switch (i11) {
                                    case 64:
                                        androidx.constraintlayout.widget.c.q(this, obtainStyledAttributes, index, 0);
                                        this.E = true;
                                        continue;
                                    case 65:
                                        androidx.constraintlayout.widget.c.q(this, obtainStyledAttributes, index, 1);
                                        this.F = true;
                                        continue;
                                    case 66:
                                        this.f4159d0 = obtainStyledAttributes.getInt(index, this.f4159d0);
                                        continue;
                                    case 67:
                                        this.f4158d = obtainStyledAttributes.getBoolean(index, this.f4158d);
                                        continue;
                                        continue;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f4167h0 = false;
            this.f4161e0 = true;
            this.f4163f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f4153a0) {
                this.f4161e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f4155b0) {
                this.f4163f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f4161e0 = false;
                if (i10 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f4153a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f4163f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f4155b0 = true;
                }
            }
            if (this.f4156c != -1.0f || this.f4152a != -1 || this.f4154b != -1) {
                this.f4167h0 = true;
                this.f4161e0 = true;
                this.f4163f0 = true;
                if (!(this.f4195v0 instanceof androidx.constraintlayout.core.widgets.f)) {
                    this.f4195v0 = new androidx.constraintlayout.core.widgets.f();
                }
                ((androidx.constraintlayout.core.widgets.f) this.f4195v0).A1(this.Z);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f4152a = -1;
            this.f4154b = -1;
            this.f4156c = -1.0f;
            this.f4158d = true;
            this.f4160e = -1;
            this.f4162f = -1;
            this.f4164g = -1;
            this.f4166h = -1;
            this.f4168i = -1;
            this.f4170j = -1;
            this.f4172k = -1;
            this.f4174l = -1;
            this.f4176m = -1;
            this.f4178n = -1;
            this.f4180o = -1;
            this.f4182p = -1;
            this.f4184q = 0;
            this.f4186r = 0.0f;
            this.f4188s = -1;
            this.f4190t = -1;
            this.f4192u = -1;
            this.f4194v = -1;
            this.f4196w = Integer.MIN_VALUE;
            this.f4198x = Integer.MIN_VALUE;
            this.f4199y = Integer.MIN_VALUE;
            this.f4200z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4153a0 = false;
            this.f4155b0 = false;
            this.f4157c0 = null;
            this.f4159d0 = 0;
            this.f4161e0 = true;
            this.f4163f0 = true;
            this.f4165g0 = false;
            this.f4167h0 = false;
            this.f4169i0 = false;
            this.f4171j0 = false;
            this.f4173k0 = false;
            this.f4175l0 = -1;
            this.f4177m0 = -1;
            this.f4179n0 = -1;
            this.f4181o0 = -1;
            this.f4183p0 = Integer.MIN_VALUE;
            this.f4185q0 = Integer.MIN_VALUE;
            this.f4187r0 = 0.5f;
            this.f4195v0 = new ConstraintWidget();
            this.f4197w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4152a = -1;
            this.f4154b = -1;
            this.f4156c = -1.0f;
            this.f4158d = true;
            this.f4160e = -1;
            this.f4162f = -1;
            this.f4164g = -1;
            this.f4166h = -1;
            this.f4168i = -1;
            this.f4170j = -1;
            this.f4172k = -1;
            this.f4174l = -1;
            this.f4176m = -1;
            this.f4178n = -1;
            this.f4180o = -1;
            this.f4182p = -1;
            this.f4184q = 0;
            this.f4186r = 0.0f;
            this.f4188s = -1;
            this.f4190t = -1;
            this.f4192u = -1;
            this.f4194v = -1;
            this.f4196w = Integer.MIN_VALUE;
            this.f4198x = Integer.MIN_VALUE;
            this.f4199y = Integer.MIN_VALUE;
            this.f4200z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f4153a0 = false;
            this.f4155b0 = false;
            this.f4157c0 = null;
            this.f4159d0 = 0;
            this.f4161e0 = true;
            this.f4163f0 = true;
            this.f4165g0 = false;
            this.f4167h0 = false;
            this.f4169i0 = false;
            this.f4171j0 = false;
            this.f4173k0 = false;
            this.f4175l0 = -1;
            this.f4177m0 = -1;
            this.f4179n0 = -1;
            this.f4181o0 = -1;
            this.f4183p0 = Integer.MIN_VALUE;
            this.f4185q0 = Integer.MIN_VALUE;
            this.f4187r0 = 0.5f;
            this.f4195v0 = new ConstraintWidget();
            this.f4197w0 = false;
        }
    }
}
