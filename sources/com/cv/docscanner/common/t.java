package com.cv.docscanner.common;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
/* compiled from: SimpleItemTouchHelperCallback.java */
/* loaded from: classes2.dex */
public class t extends l.e {

    /* renamed from: d  reason: collision with root package name */
    private final i f12025d;

    public t(i iVar) {
        this.f12025d = iVar;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void A(RecyclerView.e0 e0Var, int i10) {
        if (i10 != 0) {
            ((j) e0Var).b();
        }
        super.A(e0Var, i10);
    }

    @Override // androidx.recyclerview.widget.l.e
    public void B(RecyclerView.e0 e0Var, int i10) {
        this.f12025d.e(e0Var.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.l.e
    public void c(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
        super.c(recyclerView, e0Var);
        ((j) e0Var).a();
    }

    @Override // androidx.recyclerview.widget.l.e
    public int k(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
        return l.e.t(15, 48);
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean q() {
        return false;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean r() {
        return true;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean y(RecyclerView recyclerView, RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2) {
        this.f12025d.i(e0Var.getAdapterPosition(), e0Var2.getAdapterPosition());
        return true;
    }
}
