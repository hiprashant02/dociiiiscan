package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.o f6508a;

    /* renamed from: b  reason: collision with root package name */
    private int f6509b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f6510c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public class a extends u {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View view) {
            return this.f6508a.e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f6508a.d0(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f6508a.c0(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View view) {
            return this.f6508a.b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.f6508a.v0();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.f6508a.v0() - this.f6508a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.f6508a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int k() {
            return this.f6508a.w0();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.f6508a.i0();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.f6508a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return (this.f6508a.v0() - this.f6508a.getPaddingLeft()) - this.f6508a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int p(View view) {
            this.f6508a.u0(view, true, this.f6510c);
            return this.f6510c.right;
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View view) {
            this.f6508a.u0(view, true, this.f6510c);
            return this.f6510c.left;
        }

        @Override // androidx.recyclerview.widget.u
        public void r(int i10) {
            this.f6508a.K0(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationHelper.java */
    /* loaded from: classes.dex */
    public class b extends u {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View view) {
            return this.f6508a.Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f6508a.c0(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f6508a.d0(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View view) {
            return this.f6508a.f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.f6508a.h0();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.f6508a.h0() - this.f6508a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.f6508a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int k() {
            return this.f6508a.i0();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.f6508a.w0();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.f6508a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return (this.f6508a.h0() - this.f6508a.getPaddingTop()) - this.f6508a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int p(View view) {
            this.f6508a.u0(view, true, this.f6510c);
            return this.f6510c.bottom;
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View view) {
            this.f6508a.u0(view, true, this.f6510c);
            return this.f6510c.top;
        }

        @Override // androidx.recyclerview.widget.u
        public void r(int i10) {
            this.f6508a.L0(i10);
        }
    }

    /* synthetic */ u(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static u a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static u b(RecyclerView.o oVar, int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                return c(oVar);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return a(oVar);
    }

    public static u c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f6509b) {
            return 0;
        }
        return n() - this.f6509b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f6509b = n();
    }

    private u(RecyclerView.o oVar) {
        this.f6509b = Integer.MIN_VALUE;
        this.f6510c = new Rect();
        this.f6508a = oVar;
    }
}
