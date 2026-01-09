package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: LinearSnapHelper.java */
/* loaded from: classes.dex */
public class q extends z {

    /* renamed from: d  reason: collision with root package name */
    private u f6502d;

    /* renamed from: e  reason: collision with root package name */
    private u f6503e;

    private float m(RecyclerView.o oVar, u uVar) {
        int U = oVar.U();
        if (U == 0) {
            return 1.0f;
        }
        View view = null;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i12 = 0; i12 < U; i12++) {
            View T = oVar.T(i12);
            int o02 = oVar.o0(T);
            if (o02 != -1) {
                if (o02 < i11) {
                    view = T;
                    i11 = o02;
                }
                if (o02 > i10) {
                    view2 = T;
                    i10 = o02;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int max = Math.max(uVar.d(view), uVar.d(view2)) - Math.min(uVar.g(view), uVar.g(view2));
        if (max == 0) {
            return 1.0f;
        }
        return (max * 1.0f) / ((i10 - i11) + 1);
    }

    private int n(View view, u uVar) {
        return (uVar.g(view) + (uVar.e(view) / 2)) - (uVar.m() + (uVar.n() / 2));
    }

    private int o(RecyclerView.o oVar, u uVar, int i10, int i11) {
        int i12;
        int[] d10 = d(i10, i11);
        float m10 = m(oVar, uVar);
        if (m10 <= 0.0f) {
            return 0;
        }
        if (Math.abs(d10[0]) > Math.abs(d10[1])) {
            i12 = d10[0];
        } else {
            i12 = d10[1];
        }
        return Math.round(i12 / m10);
    }

    private View p(RecyclerView.o oVar, u uVar) {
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

    private u q(RecyclerView.o oVar) {
        u uVar = this.f6503e;
        if (uVar == null || uVar.f6508a != oVar) {
            this.f6503e = u.a(oVar);
        }
        return this.f6503e;
    }

    private u r(RecyclerView.o oVar) {
        u uVar = this.f6502d;
        if (uVar == null || uVar.f6508a != oVar) {
            this.f6502d = u.c(oVar);
        }
        return this.f6502d;
    }

    @Override // androidx.recyclerview.widget.z
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.v()) {
            iArr[0] = n(view, q(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.w()) {
            iArr[1] = n(view, r(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.z
    public View h(RecyclerView.o oVar) {
        if (oVar.w()) {
            return p(oVar, r(oVar));
        }
        if (oVar.v()) {
            return p(oVar, q(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.z
    public int i(RecyclerView.o oVar, int i10, int i11) {
        int j02;
        View h10;
        int o02;
        int i12;
        PointF b10;
        int i13;
        int i14;
        if (!(oVar instanceof RecyclerView.z.b) || (j02 = oVar.j0()) == 0 || (h10 = h(oVar)) == null || (o02 = oVar.o0(h10)) == -1 || (b10 = ((RecyclerView.z.b) oVar).b(j02 - 1)) == null) {
            return -1;
        }
        int i15 = 0;
        if (oVar.v()) {
            i13 = o(oVar, q(oVar), i10, 0);
            if (b10.x < 0.0f) {
                i13 = -i13;
            }
        } else {
            i13 = 0;
        }
        if (oVar.w()) {
            i14 = o(oVar, r(oVar), 0, i11);
            if (b10.y < 0.0f) {
                i14 = -i14;
            }
        } else {
            i14 = 0;
        }
        if (oVar.w()) {
            i13 = i14;
        }
        if (i13 == 0) {
            return -1;
        }
        int i16 = o02 + i13;
        if (i16 >= 0) {
            i15 = i16;
        }
        if (i15 < j02) {
            return i15;
        }
        return i12;
    }
}
