package n7;

import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import dh.c;
/* compiled from: AbstractMainComponent.java */
/* loaded from: classes2.dex */
public abstract class a extends i7.a implements j7.a {

    /* renamed from: d  reason: collision with root package name */
    protected final Class<? extends b> f49113d;

    /* renamed from: e  reason: collision with root package name */
    private b f49114e;

    /* renamed from: f  reason: collision with root package name */
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f49115f;

    /* renamed from: g  reason: collision with root package name */
    protected int f49116g;

    /* renamed from: h  reason: collision with root package name */
    protected Class<? extends d>[] f49117h;

    public a(int i10, c cVar, Class<? extends b> cls) {
        super(i10, cVar);
        this.f49116g = p();
        this.f49117h = z();
        this.f49113d = cls;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public j A() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = this.f49115f;
        if (bVar != null) {
            return (j) bVar.g(j.class);
        }
        return null;
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b B() {
        return this.f49115f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void C() {
        if (this.f49117h != null) {
            j A = A();
            if (A != null) {
                A.F(this.f49116g - 1, this.f49117h);
                return;
            }
            return;
        }
        throw new RuntimeException("call History setup before init");
    }

    public boolean D() {
        b bVar = this.f49114e;
        if (bVar != null && bVar.t()) {
            return true;
        }
        return false;
    }

    public boolean E() {
        b bVar = this.f49114e;
        if (bVar != null && bVar.t() && this.f49114e.u()) {
            return true;
        }
        return false;
    }

    public void F() {
        Class<? extends d>[] clsArr;
        j A = A();
        if (A != null && (clsArr = this.f49117h) != null) {
            A.B(this.f49116g, clsArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void G() {
        j A = A();
        if (A != null) {
            A.B(this.f49116g - 1, this.f49117h);
        }
    }

    public void H() {
        j A = A();
        if (A != null && this.f49117h != null) {
            A.o(this.f49116g);
        }
    }

    public void I() {
        if (E()) {
            this.f49114e.A();
        }
    }

    public void J() {
        M();
    }

    protected final void K() {
        j A = A();
        if (A != null) {
            A.p(this.f49116g);
        }
    }

    public void L() {
        Class<? extends d>[] clsArr;
        j A = A();
        if (A != null && (clsArr = this.f49117h) != null) {
            A.E(this.f49116g, clsArr);
            A.D(this.f49116g);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M() {
        j A = A();
        if (A != null) {
            A.A(this.f49116g);
        }
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this != obj && (obj == null || getClass() != obj.getClass())) {
            return false;
        }
        return true;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f49115f = bVar;
        K();
        if (this.f49114e == null) {
            try {
                b newInstance = this.f49113d.newInstance();
                this.f49114e = newInstance;
                newInstance.s(this);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        return this.f49114e.k(viewGroup);
    }

    public void n(boolean z10) {
        if (D()) {
            this.f49114e.o(z10);
            this.f49114e = null;
        }
    }

    public f o() {
        return (f) this.f49115f.g(f.class);
    }

    protected int p() {
        return 1;
    }

    protected Class<? extends d>[] z() {
        return new Class[0];
    }
}
