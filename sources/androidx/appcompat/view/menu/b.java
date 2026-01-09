package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* compiled from: BaseMenuPresenter.java */
/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: a  reason: collision with root package name */
    protected Context f1098a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f1099b;

    /* renamed from: c  reason: collision with root package name */
    protected g f1100c;

    /* renamed from: d  reason: collision with root package name */
    protected LayoutInflater f1101d;

    /* renamed from: e  reason: collision with root package name */
    protected LayoutInflater f1102e;

    /* renamed from: f  reason: collision with root package name */
    private m.a f1103f;

    /* renamed from: g  reason: collision with root package name */
    private int f1104g;

    /* renamed from: h  reason: collision with root package name */
    private int f1105h;

    /* renamed from: i  reason: collision with root package name */
    protected n f1106i;

    /* renamed from: j  reason: collision with root package name */
    private int f1107j;

    public b(Context context, int i10, int i11) {
        this.f1098a = context;
        this.f1101d = LayoutInflater.from(context);
        this.f1104g = i10;
        this.f1105h = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1106i).addView(view, i10);
    }

    public abstract void b(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        m.a aVar = this.f1103f;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f1103f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        m.a aVar = this.f1103f;
        r rVar2 = rVar;
        if (aVar != null) {
            if (rVar == null) {
                rVar2 = this.f1100c;
            }
            return aVar.d(rVar2);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f1107j;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        i iVar;
        ViewGroup viewGroup = (ViewGroup) this.f1106i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f1100c;
        int i10 = 0;
        if (gVar != null) {
            gVar.t();
            ArrayList<i> G = this.f1100c.G();
            int size = G.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar2 = G.get(i12);
                if (s(i11, iVar2)) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (childAt instanceof n.a) {
                        iVar = ((n.a) childAt).getItemData();
                    } else {
                        iVar = null;
                    }
                    View p10 = p(iVar2, childAt, viewGroup);
                    if (iVar2 != iVar) {
                        p10.setPressed(false);
                        p10.jumpDrawablesToCurrentState();
                    }
                    if (p10 != childAt) {
                        a(p10, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!n(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void l(Context context, g gVar) {
        this.f1099b = context;
        this.f1102e = LayoutInflater.from(context);
        this.f1100c = gVar;
    }

    public n.a m(ViewGroup viewGroup) {
        return (n.a) this.f1101d.inflate(this.f1105h, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean n(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a o() {
        return this.f1103f;
    }

    public View p(i iVar, View view, ViewGroup viewGroup) {
        n.a m10;
        if (view instanceof n.a) {
            m10 = (n.a) view;
        } else {
            m10 = m(viewGroup);
        }
        b(iVar, m10);
        return (View) m10;
    }

    public n q(ViewGroup viewGroup) {
        if (this.f1106i == null) {
            n nVar = (n) this.f1101d.inflate(this.f1104g, viewGroup, false);
            this.f1106i = nVar;
            nVar.a(this.f1100c);
            i(true);
        }
        return this.f1106i;
    }

    public void r(int i10) {
        this.f1107j = i10;
    }

    public abstract boolean s(int i10, i iVar);
}
