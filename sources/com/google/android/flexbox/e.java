package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
/* compiled from: FlexboxItemDecoration.java */
/* loaded from: classes2.dex */
public class e extends RecyclerView.n {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f16661c = {16843284};

    /* renamed from: a  reason: collision with root package name */
    private Drawable f16662a;

    /* renamed from: b  reason: collision with root package name */
    private int f16663b;

    public e(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f16661c);
        this.f16662a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        n(3);
    }

    private void f(Canvas canvas, RecyclerView recyclerView) {
        int top;
        int intrinsicHeight;
        int left;
        int right;
        int i10;
        int i11;
        int i12;
        if (!i()) {
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        int flexDirection = flexboxLayoutManager.getFlexDirection();
        int left2 = recyclerView.getLeft() - recyclerView.getPaddingLeft();
        int right2 = recyclerView.getRight() + recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = recyclerView.getChildAt(i13);
            RecyclerView.p pVar = (RecyclerView.p) childAt.getLayoutParams();
            if (flexDirection == 3) {
                intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
                top = this.f16662a.getIntrinsicHeight() + intrinsicHeight;
            } else {
                top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) pVar).topMargin;
                intrinsicHeight = top - this.f16662a.getIntrinsicHeight();
            }
            if (flexboxLayoutManager.l()) {
                if (flexboxLayoutManager.F2()) {
                    i11 = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + this.f16662a.getIntrinsicWidth(), right2);
                    i12 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
                    this.f16662a.setBounds(i12, intrinsicHeight, i11, top);
                    this.f16662a.draw(canvas);
                } else {
                    left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) pVar).leftMargin) - this.f16662a.getIntrinsicWidth(), left2);
                    right = childAt.getRight();
                    i10 = ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
                }
            } else {
                left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
                right = childAt.getRight();
                i10 = ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            }
            int i14 = left;
            i11 = right + i10;
            i12 = i14;
            this.f16662a.setBounds(i12, intrinsicHeight, i11, top);
            this.f16662a.draw(canvas);
        }
    }

    private void g(Canvas canvas, RecyclerView recyclerView) {
        int left;
        int intrinsicWidth;
        int max;
        int bottom;
        int i10;
        int i11;
        if (!j()) {
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        int top = recyclerView.getTop() - recyclerView.getPaddingTop();
        int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        int flexDirection = flexboxLayoutManager.getFlexDirection();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            RecyclerView.p pVar = (RecyclerView.p) childAt.getLayoutParams();
            if (flexboxLayoutManager.F2()) {
                intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
                left = this.f16662a.getIntrinsicWidth() + intrinsicWidth;
            } else {
                left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
                intrinsicWidth = left - this.f16662a.getIntrinsicWidth();
            }
            if (flexboxLayoutManager.l()) {
                max = childAt.getTop() - ((ViewGroup.MarginLayoutParams) pVar).topMargin;
                bottom = childAt.getBottom();
                i10 = ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
            } else if (flexDirection == 3) {
                int min = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + this.f16662a.getIntrinsicHeight(), bottom2);
                max = childAt.getTop() - ((ViewGroup.MarginLayoutParams) pVar).topMargin;
                i11 = min;
                this.f16662a.setBounds(intrinsicWidth, max, left, i11);
                this.f16662a.draw(canvas);
            } else {
                max = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) pVar).topMargin) - this.f16662a.getIntrinsicHeight(), top);
                bottom = childAt.getBottom();
                i10 = ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
            }
            i11 = bottom + i10;
            this.f16662a.setBounds(intrinsicWidth, max, left, i11);
            this.f16662a.draw(canvas);
        }
    }

    private boolean h(int i10, List<c> list, FlexboxLayoutManager flexboxLayoutManager) {
        int C2 = flexboxLayoutManager.C2(i10);
        if ((C2 != -1 && C2 < flexboxLayoutManager.getFlexLinesInternal().size() && flexboxLayoutManager.getFlexLinesInternal().get(C2).f16650o == i10) || i10 == 0) {
            return true;
        }
        if (list.size() != 0 && list.get(list.size() - 1).f16651p == i10 - 1) {
            return true;
        }
        return false;
    }

    private boolean i() {
        if ((this.f16663b & 1) > 0) {
            return true;
        }
        return false;
    }

    private boolean j() {
        if ((this.f16663b & 2) > 0) {
            return true;
        }
        return false;
    }

    private void l(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<c> list) {
        if (list.size() == 0 || flexboxLayoutManager.C2(i10) == 0) {
            return;
        }
        if (flexboxLayoutManager.l()) {
            if (!i()) {
                rect.top = 0;
                rect.bottom = 0;
                return;
            }
            rect.top = this.f16662a.getIntrinsicHeight();
            rect.bottom = 0;
        } else if (!j()) {
        } else {
            if (flexboxLayoutManager.F2()) {
                rect.right = this.f16662a.getIntrinsicWidth();
                rect.left = 0;
                return;
            }
            rect.left = this.f16662a.getIntrinsicWidth();
            rect.right = 0;
        }
    }

    private void m(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<c> list, int i11) {
        if (h(i10, list, flexboxLayoutManager)) {
            return;
        }
        if (flexboxLayoutManager.l()) {
            if (!j()) {
                rect.left = 0;
                rect.right = 0;
            } else if (flexboxLayoutManager.F2()) {
                rect.right = this.f16662a.getIntrinsicWidth();
                rect.left = 0;
            } else {
                rect.left = this.f16662a.getIntrinsicWidth();
                rect.right = 0;
            }
        } else if (!i()) {
            rect.top = 0;
            rect.bottom = 0;
        } else if (i11 == 3) {
            rect.bottom = this.f16662a.getIntrinsicHeight();
            rect.top = 0;
        } else {
            rect.top = this.f16662a.getIntrinsicHeight();
            rect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        int i02 = recyclerView.i0(view);
        if (i02 == 0) {
            return;
        }
        if (!i() && !j()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        List<c> B2 = flexboxLayoutManager.B2();
        m(rect, i02, flexboxLayoutManager, B2, flexboxLayoutManager.getFlexDirection());
        l(rect, i02, flexboxLayoutManager, B2);
    }

    public void k(Drawable drawable) {
        if (drawable != null) {
            this.f16662a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void n(int i10) {
        this.f16663b = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        f(canvas, recyclerView);
        g(canvas, recyclerView);
    }
}
