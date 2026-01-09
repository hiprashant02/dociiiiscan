package bh;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
/* compiled from: SimpleDragCallback.java */
/* loaded from: classes2.dex */
public class c extends l.h {

    /* renamed from: f  reason: collision with root package name */
    private b f7692f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7693g;

    /* renamed from: h  reason: collision with root package name */
    private int f7694h;

    /* renamed from: i  reason: collision with root package name */
    private int f7695i;

    /* renamed from: j  reason: collision with root package name */
    private int f7696j;

    public c(int i10, b bVar) {
        super(i10, 0);
        this.f7693g = true;
        this.f7694h = -1;
        this.f7695i = -1;
        this.f7696j = i10;
        this.f7692f = bVar;
    }

    @Override // androidx.recyclerview.widget.l.h
    public int C(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
        sg.l C = sg.b.C(e0Var);
        if (C instanceof a) {
            if (((a) C).isDraggable()) {
                return super.C(recyclerView, e0Var);
            }
            return 0;
        }
        return this.f7696j;
    }

    public void E(boolean z10) {
        this.f7693g = z10;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void c(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
        int i10;
        b bVar;
        super.c(recyclerView, e0Var);
        int i11 = this.f7694h;
        if (i11 != -1 && (i10 = this.f7695i) != -1 && (bVar = this.f7692f) != null) {
            bVar.j(i11, i10);
        }
        this.f7695i = -1;
        this.f7694h = -1;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean r() {
        return this.f7693g;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean y(RecyclerView recyclerView, RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2) {
        tg.a aVar;
        sg.l C = sg.b.C(e0Var);
        if ((C instanceof a) && ((a) C).isDraggable()) {
            if (this.f7694h == -1) {
                this.f7694h = e0Var.getAdapterPosition();
            }
            this.f7695i = e0Var2.getAdapterPosition();
        }
        b bVar = this.f7692f;
        if (bVar == null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter instanceof ug.a) {
                aVar = ((ug.a) adapter).K0();
            } else if (adapter instanceof sg.b) {
                aVar = (tg.a) ((sg.b) adapter).p(0);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.C(aVar.n().F(e0Var), aVar.n().F(e0Var2));
                return true;
            }
            throw new RuntimeException("SimpleDragCallback without an callback is only allowed when using the ItemAdapter or the FastItemAdapter");
        }
        return bVar.l(e0Var.getAdapterPosition(), e0Var2.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.l.e
    public void B(RecyclerView.e0 e0Var, int i10) {
    }
}
