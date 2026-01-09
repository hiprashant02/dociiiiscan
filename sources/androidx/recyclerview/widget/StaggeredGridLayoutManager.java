package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* renamed from: t  reason: collision with root package name */
    f[] f6222t;

    /* renamed from: u  reason: collision with root package name */
    u f6223u;

    /* renamed from: v  reason: collision with root package name */
    u f6224v;

    /* renamed from: w  reason: collision with root package name */
    private int f6225w;

    /* renamed from: x  reason: collision with root package name */
    private int f6226x;

    /* renamed from: y  reason: collision with root package name */
    private final o f6227y;

    /* renamed from: s  reason: collision with root package name */
    private int f6221s = -1;

    /* renamed from: z  reason: collision with root package name */
    boolean f6228z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.b2();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        int f6230a;

        /* renamed from: b  reason: collision with root package name */
        int f6231b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6232c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6233d;

        /* renamed from: e  reason: collision with root package name */
        boolean f6234e;

        /* renamed from: f  reason: collision with root package name */
        int[] f6235f;

        b() {
            c();
        }

        void a() {
            int m10;
            if (this.f6232c) {
                m10 = StaggeredGridLayoutManager.this.f6223u.i();
            } else {
                m10 = StaggeredGridLayoutManager.this.f6223u.m();
            }
            this.f6231b = m10;
        }

        void b(int i10) {
            if (this.f6232c) {
                this.f6231b = StaggeredGridLayoutManager.this.f6223u.i() - i10;
            } else {
                this.f6231b = StaggeredGridLayoutManager.this.f6223u.m() + i10;
            }
        }

        void c() {
            this.f6230a = -1;
            this.f6231b = Integer.MIN_VALUE;
            this.f6232c = false;
            this.f6233d = false;
            this.f6234e = false;
            int[] iArr = this.f6235f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f6235f;
            if (iArr == null || iArr.length < length) {
                this.f6235f = new int[StaggeredGridLayoutManager.this.f6222t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f6235f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.p {

        /* renamed from: e  reason: collision with root package name */
        f f6237e;

        /* renamed from: f  reason: collision with root package name */
        boolean f6238f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean h() {
            return this.f6238f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* loaded from: classes.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f6245a;

        /* renamed from: b  reason: collision with root package name */
        int f6246b;

        /* renamed from: c  reason: collision with root package name */
        int f6247c;

        /* renamed from: d  reason: collision with root package name */
        int[] f6248d;

        /* renamed from: e  reason: collision with root package name */
        int f6249e;

        /* renamed from: f  reason: collision with root package name */
        int[] f6250f;

        /* renamed from: g  reason: collision with root package name */
        List<d.a> f6251g;

        /* renamed from: h  reason: collision with root package name */
        boolean f6252h;

        /* renamed from: i  reason: collision with root package name */
        boolean f6253i;

        /* renamed from: j  reason: collision with root package name */
        boolean f6254j;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void a() {
            this.f6248d = null;
            this.f6247c = 0;
            this.f6245a = -1;
            this.f6246b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void e() {
            this.f6248d = null;
            this.f6247c = 0;
            this.f6249e = 0;
            this.f6250f = null;
            this.f6251g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6245a);
            parcel.writeInt(this.f6246b);
            parcel.writeInt(this.f6247c);
            if (this.f6247c > 0) {
                parcel.writeIntArray(this.f6248d);
            }
            parcel.writeInt(this.f6249e);
            if (this.f6249e > 0) {
                parcel.writeIntArray(this.f6250f);
            }
            parcel.writeInt(this.f6252h ? 1 : 0);
            parcel.writeInt(this.f6253i ? 1 : 0);
            parcel.writeInt(this.f6254j ? 1 : 0);
            parcel.writeList(this.f6251g);
        }

        e(Parcel parcel) {
            this.f6245a = parcel.readInt();
            this.f6246b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f6247c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f6248d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f6249e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f6250f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f6252h = parcel.readInt() == 1;
            this.f6253i = parcel.readInt() == 1;
            this.f6254j = parcel.readInt() == 1;
            this.f6251g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f6247c = eVar.f6247c;
            this.f6245a = eVar.f6245a;
            this.f6246b = eVar.f6246b;
            this.f6248d = eVar.f6248d;
            this.f6249e = eVar.f6249e;
            this.f6250f = eVar.f6250f;
            this.f6252h = eVar.f6252h;
            this.f6253i = eVar.f6253i;
            this.f6254j = eVar.f6254j;
            this.f6251g = eVar.f6251g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f6255a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f6256b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f6257c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f6258d = 0;

        /* renamed from: e  reason: collision with root package name */
        final int f6259e;

        f(int i10) {
            this.f6259e = i10;
        }

        void a(View view) {
            c n10 = n(view);
            n10.f6237e = this;
            this.f6255a.add(view);
            this.f6257c = Integer.MIN_VALUE;
            if (this.f6255a.size() == 1) {
                this.f6256b = Integer.MIN_VALUE;
            }
            if (n10.f() || n10.e()) {
                this.f6258d += StaggeredGridLayoutManager.this.f6223u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int p10;
            if (z10) {
                p10 = l(Integer.MIN_VALUE);
            } else {
                p10 = p(Integer.MIN_VALUE);
            }
            e();
            if (p10 == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || p10 >= StaggeredGridLayoutManager.this.f6223u.i()) {
                if (!z10 && p10 > StaggeredGridLayoutManager.this.f6223u.m()) {
                    return;
                }
                if (i10 != Integer.MIN_VALUE) {
                    p10 += i10;
                }
                this.f6257c = p10;
                this.f6256b = p10;
            }
        }

        void c() {
            d.a f10;
            ArrayList<View> arrayList = this.f6255a;
            View view = arrayList.get(arrayList.size() - 1);
            c n10 = n(view);
            this.f6257c = StaggeredGridLayoutManager.this.f6223u.d(view);
            if (n10.f6238f && (f10 = StaggeredGridLayoutManager.this.E.f(n10.a())) != null && f10.f6242b == 1) {
                this.f6257c += f10.a(this.f6259e);
            }
        }

        void d() {
            d.a f10;
            View view = this.f6255a.get(0);
            c n10 = n(view);
            this.f6256b = StaggeredGridLayoutManager.this.f6223u.g(view);
            if (n10.f6238f && (f10 = StaggeredGridLayoutManager.this.E.f(n10.a())) != null && f10.f6242b == -1) {
                this.f6256b -= f10.a(this.f6259e);
            }
        }

        void e() {
            this.f6255a.clear();
            q();
            this.f6258d = 0;
        }

        public int f() {
            if (StaggeredGridLayoutManager.this.f6228z) {
                return i(this.f6255a.size() - 1, -1, true);
            }
            return i(0, this.f6255a.size(), true);
        }

        public int g() {
            if (StaggeredGridLayoutManager.this.f6228z) {
                return i(0, this.f6255a.size(), true);
            }
            return i(this.f6255a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int i12;
            boolean z13;
            int m10 = StaggeredGridLayoutManager.this.f6223u.m();
            int i13 = StaggeredGridLayoutManager.this.f6223u.i();
            if (i11 > i10) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            while (i10 != i11) {
                View view = this.f6255a.get(i10);
                int g10 = StaggeredGridLayoutManager.this.f6223u.g(view);
                int d10 = StaggeredGridLayoutManager.this.f6223u.d(view);
                boolean z14 = false;
                if (!z12 ? g10 < i13 : g10 <= i13) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z12 ? d10 > m10 : d10 >= m10) {
                    z14 = true;
                }
                if (z13 && z14) {
                    if (z10 && z11) {
                        if (g10 >= m10 && d10 <= i13) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    } else if (z11) {
                        return StaggeredGridLayoutManager.this.o0(view);
                    } else {
                        if (g10 < m10 || d10 > i13) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f6258d;
        }

        int k() {
            int i10 = this.f6257c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f6257c;
        }

        int l(int i10) {
            int i11 = this.f6257c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f6255a.size() == 0) {
                return i10;
            }
            c();
            return this.f6257c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 == -1) {
                int size = this.f6255a.size();
                int i12 = 0;
                while (i12 < size) {
                    View view2 = this.f6255a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f6228z && staggeredGridLayoutManager.o0(view2) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f6228z && staggeredGridLayoutManager2.o0(view2) >= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view2;
                }
            } else {
                int size2 = this.f6255a.size() - 1;
                while (size2 >= 0) {
                    View view3 = this.f6255a.get(size2);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f6228z && staggeredGridLayoutManager3.o0(view3) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f6228z && staggeredGridLayoutManager4.o0(view3) <= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    size2--;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f6256b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f6256b;
        }

        int p(int i10) {
            int i11 = this.f6256b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f6255a.size() == 0) {
                return i10;
            }
            d();
            return this.f6256b;
        }

        void q() {
            this.f6256b = Integer.MIN_VALUE;
            this.f6257c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f6256b;
            if (i11 != Integer.MIN_VALUE) {
                this.f6256b = i11 + i10;
            }
            int i12 = this.f6257c;
            if (i12 != Integer.MIN_VALUE) {
                this.f6257c = i12 + i10;
            }
        }

        void s() {
            int size = this.f6255a.size();
            View remove = this.f6255a.remove(size - 1);
            c n10 = n(remove);
            n10.f6237e = null;
            if (n10.f() || n10.e()) {
                this.f6258d -= StaggeredGridLayoutManager.this.f6223u.e(remove);
            }
            if (size == 1) {
                this.f6256b = Integer.MIN_VALUE;
            }
            this.f6257c = Integer.MIN_VALUE;
        }

        void t() {
            View remove = this.f6255a.remove(0);
            c n10 = n(remove);
            n10.f6237e = null;
            if (this.f6255a.size() == 0) {
                this.f6257c = Integer.MIN_VALUE;
            }
            if (n10.f() || n10.e()) {
                this.f6258d -= StaggeredGridLayoutManager.this.f6223u.e(remove);
            }
            this.f6256b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n10 = n(view);
            n10.f6237e = this;
            this.f6255a.add(0, view);
            this.f6256b = Integer.MIN_VALUE;
            if (this.f6255a.size() == 1) {
                this.f6257c = Integer.MIN_VALUE;
            }
            if (n10.f() || n10.e()) {
                this.f6258d += StaggeredGridLayoutManager.this.f6223u.e(view);
            }
        }

        void v(int i10) {
            this.f6256b = i10;
            this.f6257c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.o.d p02 = RecyclerView.o.p0(context, attributeSet, i10, i11);
        Q2(p02.f6189a);
        S2(p02.f6190b);
        R2(p02.f6191c);
        this.f6227y = new o();
        j2();
    }

    private void D2(View view, int i10, int i11, boolean z10) {
        boolean O1;
        u(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int a32 = a3(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int a33 = a3(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10) {
            O1 = Q1(view, a32, a33, cVar);
        } else {
            O1 = O1(view, a32, a33, cVar);
        }
        if (O1) {
            view.measure(a32, a33);
        }
    }

    private void E2(View view, c cVar, boolean z10) {
        if (cVar.f6238f) {
            if (this.f6225w == 1) {
                D2(view, this.J, RecyclerView.o.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
            } else {
                D2(view, RecyclerView.o.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z10);
            }
        } else if (this.f6225w == 1) {
            D2(view, RecyclerView.o.V(this.f6226x, w0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            D2(view, RecyclerView.o.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.V(this.f6226x, i0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0157, code lost:
        if (b2() != false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void F2(androidx.recyclerview.widget.RecyclerView.v r9, androidx.recyclerview.widget.RecyclerView.a0 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.F2(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0, boolean):void");
    }

    private boolean G2(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f6225w == 0) {
            if (i10 == -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 != this.A) {
                return true;
            }
            return false;
        }
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 == this.A) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 == C2()) {
            return true;
        }
        return false;
    }

    private void I2(View view) {
        for (int i10 = this.f6221s - 1; i10 >= 0; i10--) {
            this.f6222t[i10].u(view);
        }
    }

    private void J2(RecyclerView.v vVar, o oVar) {
        int min;
        int min2;
        if (oVar.f6493a && !oVar.f6501i) {
            if (oVar.f6494b == 0) {
                if (oVar.f6497e == -1) {
                    K2(vVar, oVar.f6499g);
                } else {
                    L2(vVar, oVar.f6498f);
                }
            } else if (oVar.f6497e == -1) {
                int i10 = oVar.f6498f;
                int v22 = i10 - v2(i10);
                if (v22 < 0) {
                    min2 = oVar.f6499g;
                } else {
                    min2 = oVar.f6499g - Math.min(v22, oVar.f6494b);
                }
                K2(vVar, min2);
            } else {
                int w22 = w2(oVar.f6499g) - oVar.f6499g;
                if (w22 < 0) {
                    min = oVar.f6498f;
                } else {
                    min = Math.min(w22, oVar.f6494b) + oVar.f6498f;
                }
                L2(vVar, min);
            }
        }
    }

    private void K2(RecyclerView.v vVar, int i10) {
        for (int U = U() - 1; U >= 0; U--) {
            View T = T(U);
            if (this.f6223u.g(T) >= i10 && this.f6223u.q(T) >= i10) {
                c cVar = (c) T.getLayoutParams();
                if (cVar.f6238f) {
                    for (int i11 = 0; i11 < this.f6221s; i11++) {
                        if (this.f6222t[i11].f6255a.size() == 1) {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f6221s; i12++) {
                        this.f6222t[i12].s();
                    }
                } else if (cVar.f6237e.f6255a.size() == 1) {
                    return;
                } else {
                    cVar.f6237e.s();
                }
                v1(T, vVar);
            } else {
                return;
            }
        }
    }

    private void L2(RecyclerView.v vVar, int i10) {
        while (U() > 0) {
            View T = T(0);
            if (this.f6223u.d(T) <= i10 && this.f6223u.p(T) <= i10) {
                c cVar = (c) T.getLayoutParams();
                if (cVar.f6238f) {
                    for (int i11 = 0; i11 < this.f6221s; i11++) {
                        if (this.f6222t[i11].f6255a.size() == 1) {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f6221s; i12++) {
                        this.f6222t[i12].t();
                    }
                } else if (cVar.f6237e.f6255a.size() == 1) {
                    return;
                } else {
                    cVar.f6237e.t();
                }
                v1(T, vVar);
            } else {
                return;
            }
        }
    }

    private void M2() {
        if (this.f6224v.k() == 1073741824) {
            return;
        }
        int U = U();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < U; i10++) {
            View T = T(i10);
            float e10 = this.f6224v.e(T);
            if (e10 >= f10) {
                if (((c) T.getLayoutParams()).h()) {
                    e10 = (e10 * 1.0f) / this.f6221s;
                }
                f10 = Math.max(f10, e10);
            }
        }
        int i11 = this.f6226x;
        int round = Math.round(f10 * this.f6221s);
        if (this.f6224v.k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f6224v.n());
        }
        Y2(round);
        if (this.f6226x == i11) {
            return;
        }
        for (int i12 = 0; i12 < U; i12++) {
            View T2 = T(i12);
            c cVar = (c) T2.getLayoutParams();
            if (!cVar.f6238f) {
                if (C2() && this.f6225w == 1) {
                    int i13 = this.f6221s;
                    int i14 = cVar.f6237e.f6259e;
                    T2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f6226x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f6237e.f6259e;
                    int i16 = this.f6226x * i15;
                    int i17 = i15 * i11;
                    if (this.f6225w == 1) {
                        T2.offsetLeftAndRight(i16 - i17);
                    } else {
                        T2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void N2() {
        if (this.f6225w != 1 && C2()) {
            this.A = !this.f6228z;
        } else {
            this.A = this.f6228z;
        }
    }

    private void P2(int i10) {
        boolean z10;
        o oVar = this.f6227y;
        oVar.f6497e = i10;
        boolean z11 = this.A;
        int i11 = 1;
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11 != z10) {
            i11 = -1;
        }
        oVar.f6496d = i11;
    }

    private void T2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f6221s; i12++) {
            if (!this.f6222t[i12].f6255a.isEmpty()) {
                Z2(this.f6222t[i12], i10, i11);
            }
        }
    }

    private boolean U2(RecyclerView.a0 a0Var, b bVar) {
        int l22;
        if (this.G) {
            l22 = p2(a0Var.b());
        } else {
            l22 = l2(a0Var.b());
        }
        bVar.f6230a = l22;
        bVar.f6231b = Integer.MIN_VALUE;
        return true;
    }

    private void V1(View view) {
        for (int i10 = this.f6221s - 1; i10 >= 0; i10--) {
            this.f6222t[i10].a(view);
        }
    }

    private void W1(b bVar) {
        int m10;
        e eVar = this.I;
        int i10 = eVar.f6247c;
        if (i10 > 0) {
            if (i10 == this.f6221s) {
                for (int i11 = 0; i11 < this.f6221s; i11++) {
                    this.f6222t[i11].e();
                    e eVar2 = this.I;
                    int i12 = eVar2.f6248d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        if (eVar2.f6253i) {
                            m10 = this.f6223u.i();
                        } else {
                            m10 = this.f6223u.m();
                        }
                        i12 += m10;
                    }
                    this.f6222t[i11].v(i12);
                }
            } else {
                eVar.e();
                e eVar3 = this.I;
                eVar3.f6245a = eVar3.f6246b;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f6254j;
        R2(eVar4.f6252h);
        N2();
        e eVar5 = this.I;
        int i13 = eVar5.f6245a;
        if (i13 != -1) {
            this.C = i13;
            bVar.f6232c = eVar5.f6253i;
        } else {
            bVar.f6232c = this.A;
        }
        if (eVar5.f6249e > 1) {
            d dVar = this.E;
            dVar.f6239a = eVar5.f6250f;
            dVar.f6240b = eVar5.f6251g;
        }
    }

    private void X2(int i10, RecyclerView.a0 a0Var) {
        int i11;
        int i12;
        int c10;
        boolean z10;
        o oVar = this.f6227y;
        boolean z11 = false;
        oVar.f6494b = 0;
        oVar.f6495c = i10;
        if (F0() && (c10 = a0Var.c()) != -1) {
            boolean z12 = this.A;
            if (c10 < i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z12 == z10) {
                i11 = this.f6223u.n();
                i12 = 0;
            } else {
                i12 = this.f6223u.n();
                i11 = 0;
            }
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (X()) {
            this.f6227y.f6498f = this.f6223u.m() - i12;
            this.f6227y.f6499g = this.f6223u.i() + i11;
        } else {
            this.f6227y.f6499g = this.f6223u.h() + i11;
            this.f6227y.f6498f = -i12;
        }
        o oVar2 = this.f6227y;
        oVar2.f6500h = false;
        oVar2.f6493a = true;
        if (this.f6223u.k() == 0 && this.f6223u.h() == 0) {
            z11 = true;
        }
        oVar2.f6501i = z11;
    }

    private void Z1(View view, c cVar, o oVar) {
        if (oVar.f6497e == 1) {
            if (cVar.f6238f) {
                V1(view);
            } else {
                cVar.f6237e.a(view);
            }
        } else if (cVar.f6238f) {
            I2(view);
        } else {
            cVar.f6237e.u(view);
        }
    }

    private void Z2(f fVar, int i10, int i11) {
        int j10 = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + j10 <= i11) {
                this.B.set(fVar.f6259e, false);
            }
        } else if (fVar.k() - j10 >= i11) {
            this.B.set(fVar.f6259e, false);
        }
    }

    private int a2(int i10) {
        boolean z10;
        if (U() == 0) {
            if (!this.A) {
                return -1;
            }
            return 1;
        }
        if (i10 < s2()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 != this.A) {
            return -1;
        }
        return 1;
    }

    private int a3(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode);
    }

    private boolean c2(f fVar) {
        if (this.A) {
            if (fVar.k() < this.f6223u.i()) {
                ArrayList<View> arrayList = fVar.f6255a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f6238f;
            }
        } else if (fVar.o() > this.f6223u.m()) {
            return !fVar.n(fVar.f6255a.get(0)).f6238f;
        }
        return false;
    }

    private int d2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        return x.a(a0Var, this.f6223u, n2(!this.N), m2(!this.N), this, this.N);
    }

    private int e2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        return x.b(a0Var, this.f6223u, n2(!this.N), m2(!this.N), this, this.N, this.A);
    }

    private int f2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        return x.c(a0Var, this.f6223u, n2(!this.N), m2(!this.N), this, this.N);
    }

    private int g2(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130 && this.f6225w == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.f6225w == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.f6225w == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.f6225w == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.f6225w != 1 && C2()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.f6225w == 1 || !C2()) {
            return -1;
        } else {
            return 1;
        }
    }

    private d.a h2(int i10) {
        d.a aVar = new d.a();
        aVar.f6243c = new int[this.f6221s];
        for (int i11 = 0; i11 < this.f6221s; i11++) {
            aVar.f6243c[i11] = i10 - this.f6222t[i11].l(i10);
        }
        return aVar;
    }

    private d.a i2(int i10) {
        d.a aVar = new d.a();
        aVar.f6243c = new int[this.f6221s];
        for (int i11 = 0; i11 < this.f6221s; i11++) {
            aVar.f6243c[i11] = this.f6222t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void j2() {
        this.f6223u = u.b(this, this.f6225w);
        this.f6224v = u.b(this, 1 - this.f6225w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int k2(RecyclerView.v vVar, o oVar, RecyclerView.a0 a0Var) {
        int i10;
        int m10;
        int u22;
        boolean z10;
        f fVar;
        int p10;
        int e10;
        int i11;
        int m11;
        int i12;
        int e11;
        boolean z11;
        int i13;
        boolean Y1;
        int l10;
        ?? r92 = 0;
        this.B.set(0, this.f6221s, true);
        if (this.f6227y.f6501i) {
            if (oVar.f6497e == 1) {
                i10 = Integer.MAX_VALUE;
            } else {
                i10 = Integer.MIN_VALUE;
            }
        } else if (oVar.f6497e == 1) {
            i10 = oVar.f6499g + oVar.f6494b;
        } else {
            i10 = oVar.f6498f - oVar.f6494b;
        }
        int i14 = i10;
        T2(oVar.f6497e, i14);
        if (this.A) {
            m10 = this.f6223u.i();
        } else {
            m10 = this.f6223u.m();
        }
        int i15 = m10;
        boolean z12 = false;
        while (oVar.a(a0Var) && (this.f6227y.f6501i || !this.B.isEmpty())) {
            View b10 = oVar.b(vVar);
            c cVar = (c) b10.getLayoutParams();
            int a10 = cVar.a();
            int g10 = this.E.g(a10);
            if (g10 == -1) {
                z10 = true;
            } else {
                z10 = r92;
            }
            if (z10) {
                if (cVar.f6238f) {
                    fVar = this.f6222t[r92];
                } else {
                    fVar = y2(oVar);
                }
                this.E.n(a10, fVar);
            } else {
                fVar = this.f6222t[g10];
            }
            f fVar2 = fVar;
            cVar.f6237e = fVar2;
            if (oVar.f6497e == 1) {
                o(b10);
            } else {
                p(b10, r92);
            }
            E2(b10, cVar, r92);
            if (oVar.f6497e == 1) {
                if (cVar.f6238f) {
                    l10 = u2(i15);
                } else {
                    l10 = fVar2.l(i15);
                }
                int e12 = this.f6223u.e(b10) + l10;
                if (z10 && cVar.f6238f) {
                    d.a h22 = h2(l10);
                    h22.f6242b = -1;
                    h22.f6241a = a10;
                    this.E.a(h22);
                }
                i11 = e12;
                e10 = l10;
            } else {
                if (cVar.f6238f) {
                    p10 = x2(i15);
                } else {
                    p10 = fVar2.p(i15);
                }
                e10 = p10 - this.f6223u.e(b10);
                if (z10 && cVar.f6238f) {
                    d.a i22 = i2(p10);
                    i22.f6242b = 1;
                    i22.f6241a = a10;
                    this.E.a(i22);
                }
                i11 = p10;
            }
            if (cVar.f6238f && oVar.f6496d == -1) {
                if (z10) {
                    this.M = true;
                } else {
                    if (oVar.f6497e == 1) {
                        Y1 = X1();
                    } else {
                        Y1 = Y1();
                    }
                    if (!Y1) {
                        d.a f10 = this.E.f(a10);
                        if (f10 != null) {
                            f10.f6244d = true;
                        }
                        this.M = true;
                    }
                }
            }
            Z1(b10, cVar, oVar);
            if (C2() && this.f6225w == 1) {
                if (cVar.f6238f) {
                    i13 = this.f6224v.i();
                } else {
                    i13 = this.f6224v.i() - (((this.f6221s - 1) - fVar2.f6259e) * this.f6226x);
                }
                e11 = i13;
                i12 = i13 - this.f6224v.e(b10);
            } else {
                if (cVar.f6238f) {
                    m11 = this.f6224v.m();
                } else {
                    m11 = (fVar2.f6259e * this.f6226x) + this.f6224v.m();
                }
                i12 = m11;
                e11 = this.f6224v.e(b10) + m11;
            }
            if (this.f6225w == 1) {
                H0(b10, i12, e10, e11, i11);
            } else {
                H0(b10, e10, i12, i11, e11);
            }
            if (cVar.f6238f) {
                T2(this.f6227y.f6497e, i14);
            } else {
                Z2(fVar2, this.f6227y.f6497e, i14);
            }
            J2(vVar, this.f6227y);
            if (this.f6227y.f6500h && b10.hasFocusable()) {
                if (cVar.f6238f) {
                    this.B.clear();
                } else {
                    z11 = false;
                    this.B.set(fVar2.f6259e, false);
                    r92 = z11;
                    z12 = true;
                }
            }
            z11 = false;
            r92 = z11;
            z12 = true;
        }
        int i16 = r92;
        if (!z12) {
            J2(vVar, this.f6227y);
        }
        if (this.f6227y.f6497e == -1) {
            u22 = this.f6223u.m() - x2(this.f6223u.m());
        } else {
            u22 = u2(this.f6223u.i()) - this.f6223u.i();
        }
        if (u22 > 0) {
            return Math.min(oVar.f6494b, u22);
        }
        return i16;
    }

    private int l2(int i10) {
        int U = U();
        for (int i11 = 0; i11 < U; i11++) {
            int o02 = o0(T(i11));
            if (o02 >= 0 && o02 < i10) {
                return o02;
            }
        }
        return 0;
    }

    private int p2(int i10) {
        for (int U = U() - 1; U >= 0; U--) {
            int o02 = o0(T(U));
            if (o02 >= 0 && o02 < i10) {
                return o02;
            }
        }
        return 0;
    }

    private void q2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i10;
        int u22 = u2(Integer.MIN_VALUE);
        if (u22 != Integer.MIN_VALUE && (i10 = this.f6223u.i() - u22) > 0) {
            int i11 = i10 - (-O2(-i10, vVar, a0Var));
            if (z10 && i11 > 0) {
                this.f6223u.r(i11);
            }
        }
    }

    private void r2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int m10;
        int x22 = x2(Integer.MAX_VALUE);
        if (x22 != Integer.MAX_VALUE && (m10 = x22 - this.f6223u.m()) > 0) {
            int O2 = m10 - O2(m10, vVar, a0Var);
            if (z10 && O2 > 0) {
                this.f6223u.r(-O2);
            }
        }
    }

    private int u2(int i10) {
        int l10 = this.f6222t[0].l(i10);
        for (int i11 = 1; i11 < this.f6221s; i11++) {
            int l11 = this.f6222t[i11].l(i10);
            if (l11 > l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int v2(int i10) {
        int p10 = this.f6222t[0].p(i10);
        for (int i11 = 1; i11 < this.f6221s; i11++) {
            int p11 = this.f6222t[i11].p(i10);
            if (p11 > p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private int w2(int i10) {
        int l10 = this.f6222t[0].l(i10);
        for (int i11 = 1; i11 < this.f6221s; i11++) {
            int l11 = this.f6222t[i11].l(i10);
            if (l11 < l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int x2(int i10) {
        int p10 = this.f6222t[0].p(i10);
        for (int i11 = 1; i11 < this.f6221s; i11++) {
            int p11 = this.f6222t[i11].p(i10);
            if (p11 < p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private f y2(o oVar) {
        int i10;
        int i11;
        int i12;
        if (G2(oVar.f6497e)) {
            i11 = this.f6221s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f6221s;
            i11 = 0;
            i12 = 1;
        }
        f fVar = null;
        if (oVar.f6497e == 1) {
            int m10 = this.f6223u.m();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                f fVar2 = this.f6222t[i11];
                int l10 = fVar2.l(m10);
                if (l10 < i13) {
                    fVar = fVar2;
                    i13 = l10;
                }
                i11 += i12;
            }
            return fVar;
        }
        int i14 = this.f6223u.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            f fVar3 = this.f6222t[i11];
            int p10 = fVar3.p(i14);
            if (p10 > i15) {
                fVar = fVar3;
                i15 = p10;
            }
            i11 += i12;
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void z2(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.A
            if (r0 == 0) goto L9
            int r0 = r6.t2()
            goto Ld
        L9:
            int r0 = r6.s2()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.E
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.E
            r7.j(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.k(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.j(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.A
            if (r7 == 0) goto L4d
            int r7 = r6.s2()
            goto L51
        L4d:
            int r7 = r6.t2()
        L51:
            if (r3 > r7) goto L56
            r6.C1()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.z2(int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
        if (r10 == r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (r10 == r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
        r10 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    android.view.View A2() {
        /*
            r12 = this;
            int r0 = r12.U()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f6221s
            r2.<init>(r3)
            int r3 = r12.f6221s
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f6225w
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.C2()
            if (r3 == 0) goto L20
            r3 = r1
            goto L21
        L20:
            r3 = r5
        L21:
            boolean r6 = r12.A
            if (r6 == 0) goto L27
            r6 = r5
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = r4
        L2b:
            if (r0 >= r6) goto L2e
            r5 = r1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.T(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6237e
            int r9 = r9.f6259e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6237e
            boolean r9 = r12.c2(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6237e
            int r9 = r9.f6259e
            r2.clear(r9)
        L54:
            boolean r9 = r8.f6238f
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.T(r9)
            boolean r10 = r12.A
            if (r10 == 0) goto L77
            androidx.recyclerview.widget.u r10 = r12.f6223u
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.u r11 = r12.f6223u
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            androidx.recyclerview.widget.u r10 = r12.f6223u
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.u r11 = r12.f6223u
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = r1
            goto L8b
        L8a:
            r10 = r4
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r8 = r8.f6237e
            int r8 = r8.f6259e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r9.f6237e
            int r9 = r9.f6259e
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = r1
            goto La1
        La0:
            r8 = r4
        La1:
            if (r3 >= 0) goto La5
            r9 = r1
            goto La6
        La5:
            r9 = r4
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A2():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B(RecyclerView.a0 a0Var) {
        return d2(a0Var);
    }

    public void B2() {
        this.E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C(RecyclerView.a0 a0Var) {
        return e2(a0Var);
    }

    boolean C2() {
        if (k0() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int D(RecyclerView.a0 a0Var) {
        return f2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int E(RecyclerView.a0 a0Var) {
        return d2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F(RecyclerView.a0 a0Var) {
        return e2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return O2(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int G(RecyclerView.a0 a0Var) {
        return f2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(int i10) {
        e eVar = this.I;
        if (eVar != null && eVar.f6245a != i10) {
            eVar.a();
        }
        this.C = i10;
        this.D = Integer.MIN_VALUE;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int H1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return O2(i10, vVar, a0Var);
    }

    void H2(int i10, RecyclerView.a0 a0Var) {
        int s22;
        int i11;
        if (i10 > 0) {
            s22 = t2();
            i11 = 1;
        } else {
            s22 = s2();
            i11 = -1;
        }
        this.f6227y.f6493a = true;
        X2(s22, a0Var);
        P2(i11);
        o oVar = this.f6227y;
        oVar.f6495c = s22 + oVar.f6496d;
        oVar.f6494b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(int i10) {
        super.K0(i10);
        for (int i11 = 0; i11 < this.f6221s; i11++) {
            this.f6222t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L0(int i10) {
        super.L0(i10);
        for (int i11 = 0; i11 < this.f6221s; i11++) {
            this.f6222t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L1(Rect rect, int i10, int i11) {
        int y10;
        int y11;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f6225w == 1) {
            y11 = RecyclerView.o.y(i11, rect.height() + paddingTop, m0());
            y10 = RecyclerView.o.y(i10, (this.f6226x * this.f6221s) + paddingLeft, n0());
        } else {
            y10 = RecyclerView.o.y(i10, rect.width() + paddingLeft, n0());
            y11 = RecyclerView.o.y(i11, (this.f6226x * this.f6221s) + paddingTop, m0());
        }
        K1(y10, y11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.E.b();
        for (int i10 = 0; i10 < this.f6221s; i10++) {
            this.f6222t[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p O() {
        if (this.f6225w == 0) {
            return new c(-2, -1);
        }
        return new c(-1, -2);
    }

    int O2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        H2(i10, a0Var);
        int k22 = k2(vVar, this.f6227y, a0Var);
        if (this.f6227y.f6494b >= k22) {
            if (i10 < 0) {
                i10 = -k22;
            } else {
                i10 = k22;
            }
        }
        this.f6223u.r(-i10);
        this.G = this.A;
        o oVar = this.f6227y;
        oVar.f6494b = 0;
        J2(vVar, oVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p P(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p Q(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.Q0(recyclerView, vVar);
        x1(this.P);
        for (int i10 = 0; i10 < this.f6221s; i10++) {
            this.f6222t[i10].e();
        }
        recyclerView.requestLayout();
    }

    public void Q2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        r(null);
        if (i10 == this.f6225w) {
            return;
        }
        this.f6225w = i10;
        u uVar = this.f6223u;
        this.f6223u = this.f6224v;
        this.f6224v = uVar;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View R0(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View M;
        int s22;
        boolean z10;
        boolean z11;
        int g10;
        int g11;
        int g12;
        View m10;
        if (U() == 0 || (M = M(view)) == null) {
            return null;
        }
        N2();
        int g22 = g2(i10);
        if (g22 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) M.getLayoutParams();
        boolean z12 = cVar.f6238f;
        f fVar = cVar.f6237e;
        if (g22 == 1) {
            s22 = t2();
        } else {
            s22 = s2();
        }
        X2(s22, a0Var);
        P2(g22);
        o oVar = this.f6227y;
        oVar.f6495c = oVar.f6496d + s22;
        oVar.f6494b = (int) (this.f6223u.n() * 0.33333334f);
        o oVar2 = this.f6227y;
        oVar2.f6500h = true;
        oVar2.f6493a = false;
        k2(vVar, oVar2, a0Var);
        this.G = this.A;
        if (!z12 && (m10 = fVar.m(s22, g22)) != null && m10 != M) {
            return m10;
        }
        if (G2(g22)) {
            for (int i11 = this.f6221s - 1; i11 >= 0; i11--) {
                View m11 = this.f6222t[i11].m(s22, g22);
                if (m11 != null && m11 != M) {
                    return m11;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f6221s; i12++) {
                View m12 = this.f6222t[i12].m(s22, g22);
                if (m12 != null && m12 != M) {
                    return m12;
                }
            }
        }
        boolean z13 = !this.f6228z;
        if (g22 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z13 == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z12) {
            if (z11) {
                g12 = fVar.f();
            } else {
                g12 = fVar.g();
            }
            View N = N(g12);
            if (N != null && N != M) {
                return N;
            }
        }
        if (G2(g22)) {
            for (int i13 = this.f6221s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f6259e) {
                    if (z11) {
                        g11 = this.f6222t[i13].f();
                    } else {
                        g11 = this.f6222t[i13].g();
                    }
                    View N2 = N(g11);
                    if (N2 != null && N2 != M) {
                        return N2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f6221s; i14++) {
                if (z11) {
                    g10 = this.f6222t[i14].f();
                } else {
                    g10 = this.f6222t[i14].g();
                }
                View N3 = N(g10);
                if (N3 != null && N3 != M) {
                    return N3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.setTargetPosition(i10);
        S1(pVar);
    }

    public void R2(boolean z10) {
        r(null);
        e eVar = this.I;
        if (eVar != null && eVar.f6252h != z10) {
            eVar.f6252h = z10;
        }
        this.f6228z = z10;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(AccessibilityEvent accessibilityEvent) {
        super.S0(accessibilityEvent);
        if (U() > 0) {
            View n22 = n2(false);
            View m22 = m2(false);
            if (n22 != null && m22 != null) {
                int o02 = o0(n22);
                int o03 = o0(m22);
                if (o02 < o03) {
                    accessibilityEvent.setFromIndex(o02);
                    accessibilityEvent.setToIndex(o03);
                    return;
                }
                accessibilityEvent.setFromIndex(o03);
                accessibilityEvent.setToIndex(o02);
            }
        }
    }

    public void S2(int i10) {
        r(null);
        if (i10 != this.f6221s) {
            B2();
            this.f6221s = i10;
            this.B = new BitSet(this.f6221s);
            this.f6222t = new f[this.f6221s];
            for (int i11 = 0; i11 < this.f6221s; i11++) {
                this.f6222t[i11] = new f(i11);
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean U1() {
        if (this.I == null) {
            return true;
        }
        return false;
    }

    boolean V2(RecyclerView.a0 a0Var, b bVar) {
        int i10;
        int s22;
        int m10;
        boolean z10 = false;
        if (!a0Var.e() && (i10 = this.C) != -1) {
            if (i10 >= 0 && i10 < a0Var.b()) {
                e eVar = this.I;
                if (eVar != null && eVar.f6245a != -1 && eVar.f6247c >= 1) {
                    bVar.f6231b = Integer.MIN_VALUE;
                    bVar.f6230a = this.C;
                } else {
                    View N = N(this.C);
                    if (N != null) {
                        if (this.A) {
                            s22 = t2();
                        } else {
                            s22 = s2();
                        }
                        bVar.f6230a = s22;
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f6232c) {
                                bVar.f6231b = (this.f6223u.i() - this.D) - this.f6223u.d(N);
                            } else {
                                bVar.f6231b = (this.f6223u.m() + this.D) - this.f6223u.g(N);
                            }
                            return true;
                        } else if (this.f6223u.e(N) > this.f6223u.n()) {
                            if (bVar.f6232c) {
                                m10 = this.f6223u.i();
                            } else {
                                m10 = this.f6223u.m();
                            }
                            bVar.f6231b = m10;
                            return true;
                        } else {
                            int g10 = this.f6223u.g(N) - this.f6223u.m();
                            if (g10 < 0) {
                                bVar.f6231b = -g10;
                                return true;
                            }
                            int i11 = this.f6223u.i() - this.f6223u.d(N);
                            if (i11 < 0) {
                                bVar.f6231b = i11;
                                return true;
                            }
                            bVar.f6231b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i12 = this.C;
                        bVar.f6230a = i12;
                        int i13 = this.D;
                        if (i13 == Integer.MIN_VALUE) {
                            if (a2(i12) == 1) {
                                z10 = true;
                            }
                            bVar.f6232c = z10;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f6233d = true;
                    }
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    void W2(RecyclerView.a0 a0Var, b bVar) {
        if (V2(a0Var, bVar) || U2(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.f6230a = 0;
    }

    boolean X1() {
        int l10 = this.f6222t[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f6221s; i10++) {
            if (this.f6222t[i10].l(Integer.MIN_VALUE) != l10) {
                return false;
            }
        }
        return true;
    }

    boolean Y1() {
        int p10 = this.f6222t[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f6221s; i10++) {
            if (this.f6222t[i10].p(Integer.MIN_VALUE) != p10) {
                return false;
            }
        }
        return true;
    }

    void Y2(int i10) {
        this.f6226x = i10 / this.f6221s;
        this.J = View.MeasureSpec.makeMeasureSpec(i10, this.f6224v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        z2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView) {
        this.E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF b(int i10) {
        int a22 = a2(i10);
        PointF pointF = new PointF();
        if (a22 == 0) {
            return null;
        }
        if (this.f6225w == 0) {
            pointF.x = a22;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = a22;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        z2(i10, i11, 8);
    }

    boolean b2() {
        int s22;
        int t22;
        int i10;
        if (U() == 0 || this.F == 0 || !y0()) {
            return false;
        }
        if (this.A) {
            s22 = t2();
            t22 = s2();
        } else {
            s22 = s2();
            t22 = t2();
        }
        if (s22 == 0 && A2() != null) {
            this.E.b();
            D1();
            C1();
            return true;
        } else if (!this.M) {
            return false;
        } else {
            if (this.A) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            int i11 = t22 + 1;
            d.a e10 = this.E.e(s22, i11, i10, true);
            if (e10 == null) {
                this.M = false;
                this.E.d(i11);
                return false;
            }
            d.a e11 = this.E.e(s22, e10.f6241a, i10 * (-1), true);
            if (e11 == null) {
                this.E.d(e10.f6241a);
            } else {
                this.E.d(e11.f6241a + 1);
            }
            D1();
            C1();
            return true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        z2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        z2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        F2(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(RecyclerView.a0 a0Var) {
        super.g1(a0Var);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.I = eVar;
            if (this.C != -1) {
                eVar.a();
                this.I.e();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable l1() {
        int s22;
        int p10;
        int m10;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f6252h = this.f6228z;
        eVar.f6253i = this.G;
        eVar.f6254j = this.H;
        d dVar = this.E;
        if (dVar != null && (iArr = dVar.f6239a) != null) {
            eVar.f6250f = iArr;
            eVar.f6249e = iArr.length;
            eVar.f6251g = dVar.f6240b;
        } else {
            eVar.f6249e = 0;
        }
        if (U() > 0) {
            if (this.G) {
                s22 = t2();
            } else {
                s22 = s2();
            }
            eVar.f6245a = s22;
            eVar.f6246b = o2();
            int i10 = this.f6221s;
            eVar.f6247c = i10;
            eVar.f6248d = new int[i10];
            for (int i11 = 0; i11 < this.f6221s; i11++) {
                if (this.G) {
                    p10 = this.f6222t[i11].l(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f6223u.i();
                        p10 -= m10;
                        eVar.f6248d[i11] = p10;
                    } else {
                        eVar.f6248d[i11] = p10;
                    }
                } else {
                    p10 = this.f6222t[i11].p(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f6223u.m();
                        p10 -= m10;
                        eVar.f6248d[i11] = p10;
                    } else {
                        eVar.f6248d[i11] = p10;
                    }
                }
            }
        } else {
            eVar.f6245a = -1;
            eVar.f6246b = -1;
            eVar.f6247c = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void m1(int i10) {
        if (i10 == 0) {
            b2();
        }
    }

    View m2(boolean z10) {
        int m10 = this.f6223u.m();
        int i10 = this.f6223u.i();
        View view = null;
        for (int U = U() - 1; U >= 0; U--) {
            View T = T(U);
            int g10 = this.f6223u.g(T);
            int d10 = this.f6223u.d(T);
            if (d10 > m10 && g10 < i10) {
                if (d10 > i10 && z10) {
                    if (view == null) {
                        view = T;
                    }
                } else {
                    return T;
                }
            }
        }
        return view;
    }

    View n2(boolean z10) {
        int m10 = this.f6223u.m();
        int i10 = this.f6223u.i();
        int U = U();
        View view = null;
        for (int i11 = 0; i11 < U; i11++) {
            View T = T(i11);
            int g10 = this.f6223u.g(T);
            if (this.f6223u.d(T) > m10 && g10 < i10) {
                if (g10 < m10 && z10) {
                    if (view == null) {
                        view = T;
                    }
                } else {
                    return T;
                }
            }
        }
        return view;
    }

    int o2() {
        View n22;
        if (this.A) {
            n22 = m2(true);
        } else {
            n22 = n2(true);
        }
        if (n22 == null) {
            return -1;
        }
        return o0(n22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void r(String str) {
        if (this.I == null) {
            super.r(str);
        }
    }

    int s2() {
        if (U() == 0) {
            return 0;
        }
        return o0(T(0));
    }

    int t2() {
        int U = U();
        if (U == 0) {
            return 0;
        }
        return o0(T(U - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v() {
        if (this.f6225w == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w() {
        if (this.f6225w == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean x(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void z(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int l10;
        int i12;
        if (this.f6225w != 0) {
            i10 = i11;
        }
        if (U() != 0 && i10 != 0) {
            H2(i10, a0Var);
            int[] iArr = this.O;
            if (iArr == null || iArr.length < this.f6221s) {
                this.O = new int[this.f6221s];
            }
            int i13 = 0;
            for (int i14 = 0; i14 < this.f6221s; i14++) {
                o oVar = this.f6227y;
                if (oVar.f6496d == -1) {
                    l10 = oVar.f6498f;
                    i12 = this.f6222t[i14].p(l10);
                } else {
                    l10 = this.f6222t[i14].l(oVar.f6499g);
                    i12 = this.f6227y.f6499g;
                }
                int i15 = l10 - i12;
                if (i15 >= 0) {
                    this.O[i13] = i15;
                    i13++;
                }
            }
            Arrays.sort(this.O, 0, i13);
            for (int i16 = 0; i16 < i13 && this.f6227y.a(a0Var); i16++) {
                cVar.a(this.f6227y.f6495c, this.O[i16]);
                o oVar2 = this.f6227y;
                oVar2.f6495c += oVar2.f6496d;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean z0() {
        if (this.F != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f6239a;

        /* renamed from: b  reason: collision with root package name */
        List<a> f6240b;

        d() {
        }

        private int i(int i10) {
            if (this.f6240b == null) {
                return -1;
            }
            a f10 = f(i10);
            if (f10 != null) {
                this.f6240b.remove(f10);
            }
            int size = this.f6240b.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    if (this.f6240b.get(i11).f6241a >= i10) {
                        break;
                    }
                    i11++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            if (i11 == -1) {
                return -1;
            }
            this.f6240b.remove(i11);
            return this.f6240b.get(i11).f6241a;
        }

        private void l(int i10, int i11) {
            List<a> list = this.f6240b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f6240b.get(size);
                int i12 = aVar.f6241a;
                if (i12 >= i10) {
                    aVar.f6241a = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List<a> list = this.f6240b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f6240b.get(size);
                int i13 = aVar.f6241a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f6240b.remove(size);
                    } else {
                        aVar.f6241a = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f6240b == null) {
                this.f6240b = new ArrayList();
            }
            int size = this.f6240b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f6240b.get(i10);
                if (aVar2.f6241a == aVar.f6241a) {
                    this.f6240b.remove(i10);
                }
                if (aVar2.f6241a >= aVar.f6241a) {
                    this.f6240b.add(i10, aVar);
                    return;
                }
            }
            this.f6240b.add(aVar);
        }

        void b() {
            int[] iArr = this.f6239a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6240b = null;
        }

        void c(int i10) {
            int[] iArr = this.f6239a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f6239a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f6239a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f6239a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List<a> list = this.f6240b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f6240b.get(size).f6241a >= i10) {
                        this.f6240b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List<a> list = this.f6240b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f6240b.get(i13);
                int i14 = aVar.f6241a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f6242b == i12 || (z10 && aVar.f6244d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List<a> list = this.f6240b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f6240b.get(size);
                if (aVar.f6241a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f6239a;
            if (iArr != null && i10 < iArr.length) {
                return iArr[i10];
            }
            return -1;
        }

        int h(int i10) {
            int[] iArr = this.f6239a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f6239a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f6239a.length;
            }
            int min = Math.min(i11 + 1, this.f6239a.length);
            Arrays.fill(this.f6239a, i10, min, -1);
            return min;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f6239a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f6239a;
                System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
                Arrays.fill(this.f6239a, i10, i12, -1);
                l(i10, i11);
            }
        }

        void k(int i10, int i11) {
            int[] iArr = this.f6239a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f6239a;
                System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
                int[] iArr3 = this.f6239a;
                Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
                m(i10, i11);
            }
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f6239a[i10] = fVar.f6259e;
        }

        int o(int i10) {
            int length = this.f6239a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0090a();

            /* renamed from: a  reason: collision with root package name */
            int f6241a;

            /* renamed from: b  reason: collision with root package name */
            int f6242b;

            /* renamed from: c  reason: collision with root package name */
            int[] f6243c;

            /* renamed from: d  reason: collision with root package name */
            boolean f6244d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0090a implements Parcelable.Creator<a> {
                C0090a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f6241a = parcel.readInt();
                this.f6242b = parcel.readInt();
                this.f6244d = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f6243c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f6243c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f6241a + ", mGapDir=" + this.f6242b + ", mHasUnwantedGapAfter=" + this.f6244d + ", mGapPerSpan=" + Arrays.toString(this.f6243c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f6241a);
                parcel.writeInt(this.f6242b);
                parcel.writeInt(this.f6244d ? 1 : 0);
                int[] iArr = this.f6243c;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f6243c);
                    return;
                }
                parcel.writeInt(0);
            }

            a() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f6225w = i11;
        S2(i10);
        this.f6227y = new o();
        j2();
    }
}
