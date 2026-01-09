package com.futuremind.recyclerviewfastscroll;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
/* compiled from: RecyclerViewScrollListener.java */
/* loaded from: classes2.dex */
public class a extends RecyclerView.t {

    /* renamed from: a  reason: collision with root package name */
    private final FastScroller f16127a;

    /* renamed from: b  reason: collision with root package name */
    List<InterfaceC0315a> f16128b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    int f16129c = 0;

    /* compiled from: RecyclerViewScrollListener.java */
    /* renamed from: com.futuremind.recyclerviewfastscroll.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0315a {
        void a(float f10);
    }

    public a(FastScroller fastScroller) {
        this.f16127a = fastScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i10) {
        super.a(recyclerView, i10);
        if (i10 == 0 && this.f16129c != 0) {
            this.f16127a.getViewProvider().h();
        } else if (i10 != 0 && this.f16129c == 0) {
            this.f16127a.getViewProvider().i();
        }
        this.f16129c = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i10, int i11) {
        if (this.f16127a.n()) {
            d(recyclerView);
        }
    }

    public void c(float f10) {
        for (InterfaceC0315a interfaceC0315a : this.f16128b) {
            interfaceC0315a.a(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView recyclerView) {
        int computeHorizontalScrollOffset;
        int computeHorizontalScrollExtent;
        int computeHorizontalScrollRange;
        if (this.f16127a.l()) {
            computeHorizontalScrollOffset = recyclerView.computeVerticalScrollOffset();
            computeHorizontalScrollExtent = recyclerView.computeVerticalScrollExtent();
            computeHorizontalScrollRange = recyclerView.computeVerticalScrollRange();
        } else {
            computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            computeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
            computeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        }
        float f10 = computeHorizontalScrollOffset / (computeHorizontalScrollRange - computeHorizontalScrollExtent);
        this.f16127a.setScrollerPosition(f10);
        c(f10);
    }
}
