package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.ThreadMode;
import u6.n;
import u6.r;
import u6.s;
import u6.t;
import u6.u;
import u6.v;
import u6.w;
import u6.x;
import u6.y;
/* compiled from: MainToolbarState.java */
/* loaded from: classes2.dex */
public class k extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c {

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<n7.a> f14685b;

    /* renamed from: a  reason: collision with root package name */
    private final m7.m f14684a = new m7.m();

    /* renamed from: c  reason: collision with root package name */
    private Map<Class<? extends n7.a>, n7.a> f14686c = new ConcurrentHashMap();

    public void A(Class<? extends n7.a> cls) {
        n7.a a10 = a(cls);
        if (a10 != null) {
            z(a10);
        } else {
            p();
        }
    }

    public void B(n7.a aVar) {
        n7.a e10 = e();
        if (!aVar.equals(e10)) {
            this.f14685b.add(aVar);
            getEventBus().p(new y(this));
            getEventBus().p(new w());
            return;
        }
        e10.I();
    }

    protected n7.a a(Class<? extends n7.a> cls) {
        boolean z10;
        if (cls != null) {
            if (!this.f14686c.containsKey(cls)) {
                Iterator<com.mikepenz.fastadapter.items.a> it2 = ((f) getStateModel(f.class)).j().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        com.mikepenz.fastadapter.items.a next = it2.next();
                        if ((next instanceof n7.a) && next.getClass() == cls) {
                            this.f14686c.put(cls, (n7.a) next);
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    try {
                        this.f14686c.put(cls, cls.newInstance());
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                }
            }
            return this.f14686c.get(cls);
        }
        return null;
    }

    public n7.a e() {
        ArrayList<n7.a> arrayList = this.f14685b;
        return arrayList.get(arrayList.size() - 1);
    }

    public ArrayList<n7.a> g() {
        return this.f14685b;
    }

    public void h(boolean z10) {
        if (this.f14685b.size() > 1) {
            n7.a e10 = e();
            this.f14685b.remove(e10);
            e10.n(z10);
            if (z10) {
                e10.J();
            }
            getEventBus().p(new y(this));
            if (z10) {
                getEventBus().p(new u());
            } else {
                getEventBus().p(new x());
            }
        }
    }

    public void i() {
        getEventBus().p(new t());
    }

    public void j() {
        getEventBus().p(new r());
    }

    public void l() {
        getEventBus().p(new s());
    }

    public void m() {
        getEventBus().p(new v());
    }

    protected void o(m mVar) {
        Class<? extends n7.a> cls;
        m.e z10 = mVar.z();
        if (z10 != null) {
            cls = z10.Z0();
        } else {
            cls = null;
        }
        A(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        ArrayList<n7.a> arrayList = new ArrayList<>();
        this.f14685b = arrayList;
        arrayList.add(this.f14684a);
        getEventBus().p(new w());
        getEventBus().p(new y(this));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(n.c cVar) {
        o((m) getStateModel(m.class));
    }

    public void p() {
        int i10 = 1;
        if (this.f14685b.size() > 1) {
            ArrayList<n7.a> arrayList = new ArrayList<>();
            arrayList.add(this.f14684a);
            boolean z10 = true;
            while (i10 < this.f14685b.size()) {
                this.f14685b.get(i10).n(false);
                i10++;
                z10 = false;
            }
            this.f14685b = arrayList;
            getEventBus().p(new y(this));
            if (z10) {
                getEventBus().p(new w());
            } else {
                getEventBus().p(new x());
            }
        }
    }

    public void z(n7.a aVar) {
        n7.a e10 = e();
        if (!e10.equals(aVar)) {
            ArrayList<n7.a> arrayList = new ArrayList<>();
            arrayList.add(this.f14684a);
            arrayList.add(aVar);
            int i10 = 1;
            boolean z10 = true;
            while (i10 < this.f14685b.size()) {
                this.f14685b.get(i10).n(false);
                i10++;
                z10 = false;
            }
            this.f14685b = arrayList;
            getEventBus().p(new y(this));
            if (z10) {
                getEventBus().p(new w());
                return;
            } else {
                getEventBus().p(new x());
                return;
            }
        }
        e10.I();
    }
}
