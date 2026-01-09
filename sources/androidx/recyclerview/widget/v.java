package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: PagerSnapHelper.java */
/* loaded from: classes.dex */
public class v extends z {

    /* renamed from: d  reason: collision with root package name */
    private u f6511d;

    /* renamed from: e  reason: collision with root package name */
    private u f6512e;

    /* compiled from: PagerSnapHelper.java */
    /* loaded from: classes.dex */
    class a extends p {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.p
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p
        protected int calculateTimeForScrolling(int i10) {
            return Math.min(100, super.calculateTimeForScrolling(i10));
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.z
        protected void onTargetFound(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            v vVar = v.this;
            int[] c10 = vVar.c(vVar.f6518a.getLayoutManager(), view);
            int i10 = c10[0];
            int i11 = c10[1];
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (calculateTimeForDeceleration > 0) {
                aVar.d(i10, i11, calculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private int m(View view, u uVar) {
        return (uVar.g(view) + (uVar.e(view) / 2)) - (uVar.m() + (uVar.n() / 2));
    }

    private View n(RecyclerView.o oVar, u uVar) {
        int U = oVar.U();
        View view = null;
        if (U == 0) {
            return null;
        }
        int m10 = uVar.m() + (uVar.n() / 2);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < U; i11++) {
            View T = oVar.T(i11);
            int abs = Math.abs((uVar.g(T) + (uVar.e(T) / 2)) - m10);
            if (abs < i10) {
                view = T;
                i10 = abs;
            }
        }
        return view;
    }

    private u o(RecyclerView.o oVar) {
        u uVar = this.f6512e;
        if (uVar == null || uVar.f6508a != oVar) {
            this.f6512e = u.a(oVar);
        }
        return this.f6512e;
    }

    private u p(RecyclerView.o oVar) {
        if (oVar.w()) {
            return q(oVar);
        }
        if (oVar.v()) {
            return o(oVar);
        }
        return null;
    }

    private u q(RecyclerView.o oVar) {
        u uVar = this.f6511d;
        if (uVar == null || uVar.f6508a != oVar) {
            this.f6511d = u.c(oVar);
        }
        return this.f6511d;
    }

    private boolean r(RecyclerView.o oVar, int i10, int i11) {
        if (oVar.v()) {
            if (i10 > 0) {
                return true;
            }
            return false;
        } else if (i11 > 0) {
            return true;
        } else {
            return false;
        }
    }

    private boolean s(RecyclerView.o oVar) {
        PointF b10;
        int j02 = oVar.j0();
        if (!(oVar instanceof RecyclerView.z.b) || (b10 = ((RecyclerView.z.b) oVar).b(j02 - 1)) == null) {
            return false;
        }
        if (b10.x >= 0.0f && b10.y >= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.z
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.v()) {
            iArr[0] = m(view, o(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.w()) {
            iArr[1] = m(view, q(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.z
    protected RecyclerView.z e(RecyclerView.o oVar) {
        if (!(oVar instanceof RecyclerView.z.b)) {
            return null;
        }
        return new a(this.f6518a.getContext());
    }

    @Override // androidx.recyclerview.widget.z
    public View h(RecyclerView.o oVar) {
        if (oVar.w()) {
            return n(oVar, q(oVar));
        }
        if (oVar.v()) {
            return n(oVar, o(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.z
    public int i(RecyclerView.o oVar, int i10, int i11) {
        u p10;
        int i12;
        int j02 = oVar.j0();
        if (j02 == 0 || (p10 = p(oVar)) == null) {
            return -1;
        }
        int U = oVar.U();
        View view = null;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i15 = 0; i15 < U; i15++) {
            View T = oVar.T(i15);
            if (T != null) {
                int m10 = m(T, p10);
                if (m10 <= 0 && m10 > i14) {
                    view2 = T;
                    i14 = m10;
                }
                if (m10 >= 0 && m10 < i13) {
                    view = T;
                    i13 = m10;
                }
            }
        }
        boolean r10 = r(oVar, i10, i11);
        if (r10 && view != null) {
            return oVar.o0(view);
        }
        if (!r10 && view2 != null) {
            return oVar.o0(view2);
        }
        if (r10) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int o02 = oVar.o0(view);
        if (s(oVar) == r10) {
            i12 = -1;
        } else {
            i12 = 1;
        }
        int i16 = o02 + i12;
        if (i16 < 0 || i16 >= j02) {
            return -1;
        }
        return i16;
    }
}
