package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R$styleable;
import com.cv.lufick.common.misc.j;
/* loaded from: classes2.dex */
public class SPEGridRecycler extends RecyclerView {

    /* loaded from: classes2.dex */
    public static class GridAutofitLayoutManager extends GridLayoutManager {
        private int R;
        private boolean S;

        public GridAutofitLayoutManager(Context context, int i10) {
            super(context, 1);
            this.S = true;
            r3(q3(context, i10));
        }

        private int q3(Context context, int i10) {
            if (i10 <= 0) {
                return (int) TypedValue.applyDimension(1, 68.0f, context.getResources().getDisplayMetrics());
            }
            return i10;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
        public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
            int paddingTop;
            int v02 = v0();
            int h02 = h0();
            if (this.S && this.R > 0 && v02 > 0 && h02 > 0) {
                if (w2() == 1) {
                    paddingTop = (v02 - getPaddingRight()) - getPaddingLeft();
                } else {
                    paddingTop = (h02 - getPaddingTop()) - getPaddingBottom();
                }
                n3(Math.max(1, paddingTop / this.R));
                this.S = false;
            }
            super.f1(vVar, a0Var);
        }

        public void r3(int i10) {
            if (i10 > 0 && i10 != this.R) {
                this.R = i10;
                this.S = true;
            }
        }
    }

    public SPEGridRecycler(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
    }

    public SPEGridRecycler(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = attributeSet != null ? context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.SPEGridRecycler, 0, 0) : null;
        int dimensionPixelSize = obtainStyledAttributes != null ? obtainStyledAttributes.getDimensionPixelSize(0, -1) : -1;
        setHasFixedSize(true);
        setAdapter(new j());
        GridAutofitLayoutManager gridAutofitLayoutManager = new GridAutofitLayoutManager(getContext(), dimensionPixelSize);
        gridAutofitLayoutManager.L2(1);
        setLayoutManager(gridAutofitLayoutManager);
        setItemAnimator(null);
    }
}
