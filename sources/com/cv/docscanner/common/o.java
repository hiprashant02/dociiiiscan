package com.cv.docscanner.common;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: RecyclerViewFastScroller.kt */
/* loaded from: classes2.dex */
public final class o extends RecyclerView.n {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ RecyclerViewFastScroller f12016a;

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.a0 state) {
        int i10;
        RecyclerView recyclerView;
        int i11;
        View view2;
        kotlin.jvm.internal.r.g(outRect, "outRect");
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(parent, "parent");
        kotlin.jvm.internal.r.g(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int i02 = parent.i0(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            i10 = adapter.getItemCount();
        } else {
            i10 = -1;
        }
        if (i02 == i10) {
            recyclerView = this.f12016a.f11956m;
            if (recyclerView == null) {
                kotlin.jvm.internal.r.x("recyclerView");
                recyclerView = null;
            }
            RecyclerView.o layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.r.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int i22 = ((LinearLayoutManager) layoutManager).i2();
            if (i22 != -1) {
                RecyclerView.e0 c02 = parent.c0(i22);
                if (c02 != null && (view2 = c02.itemView) != null) {
                    i11 = view2.getHeight();
                } else {
                    i11 = 0;
                }
                outRect.bottom = i11;
            }
        }
    }
}
