package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: HistoryState.java */
/* loaded from: classes2.dex */
public class j extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c {

    /* renamed from: a  reason: collision with root package name */
    private SparseIntArray f14676a = new SparseIntArray();

    /* renamed from: b  reason: collision with root package name */
    private b f14677b = new b();

    /* renamed from: c  reason: collision with root package name */
    private c f14678c = new c();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HistoryState.java */
    /* loaded from: classes2.dex */
    public class b extends SparseArray<d> {
        private b() {
        }

        @Override // android.util.SparseArray
        /* renamed from: a */
        public d get(int i10) {
            d dVar = (d) super.get(i10);
            if (dVar == null) {
                d dVar2 = new d(i10);
                put(i10, dVar2);
                return dVar2;
            }
            return dVar;
        }
    }

    /* compiled from: HistoryState.java */
    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private HashMap<Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>, d.c> f14680a = new HashMap<>();

        public c() {
        }

        protected boolean a(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls) {
            return this.f14680a.containsKey(cls);
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x0010  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected boolean b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.c r4) {
            /*
                r3 = this;
                java.util.HashMap<java.lang.Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d$c> r4 = r4.f14680a
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            La:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L32
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.util.HashMap<java.lang.Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d$c> r1 = r3.f14680a
                java.lang.Object r2 = r0.getKey()
                java.lang.Object r1 = r1.get(r2)
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d$c r1 = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d.c) r1
                if (r1 == 0) goto L30
                java.lang.Object r0 = r0.getValue()
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d$c r0 = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d.c) r0
                boolean r0 = r1.c(r0)
                if (r0 == 0) goto La
            L30:
                r4 = 1
                return r4
            L32:
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.c.b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j$c):boolean");
        }

        public void c(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls, d.c cVar) {
            this.f14680a.put(cls, cVar);
        }

        protected void d() {
            try {
                for (Map.Entry<Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>, d.c> entry : this.f14680a.entrySet()) {
                    ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d) j.this.getStateModel(entry.getKey())).revertState(entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: HistoryState.java */
    /* loaded from: classes2.dex */
    public class d extends ArrayList<c> {

        /* renamed from: a  reason: collision with root package name */
        private final int f14682a;

        public d(int i10) {
            this.f14682a = i10;
        }

        public void a(int i10) {
            int i11;
            int size = size();
            if (size > 0 && size >= (i11 = i10 + 1)) {
                removeRange(i11, size);
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        /* renamed from: b */
        public c get(int i10) {
            int i11 = i10 - 1;
            if (i11 >= 0) {
                if (i11 < super.size()) {
                    return (c) super.get(i11);
                }
                return null;
            } else if (this.f14682a <= 0) {
                return j.this.f14678c;
            } else {
                return j.this.f14677b.get(this.f14682a - 1).c();
            }
        }

        public c c() {
            return get(j.this.h(this.f14682a));
        }

        @SafeVarargs
        public final int d(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
            c cVar = new c();
            for (Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls : clsArr) {
                cVar.c(cls, ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d) j.this.getStateModel(cls)).createSaveState());
            }
            if (c().b(cVar)) {
                a(j.this.h(this.f14682a));
                add(cVar);
                return size();
            }
            return -1;
        }

        @SafeVarargs
        public final void e(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
            c c10 = c();
            for (Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls : clsArr) {
                c10.c(cls, ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d) j.this.getStateModel(cls)).createSaveState());
            }
        }

        @SafeVarargs
        public final void g(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
            c c10 = c();
            for (Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls : clsArr) {
                if (!c10.a(cls)) {
                    c10.c(cls, ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d) j.this.getStateModel(cls)).createSaveState());
                }
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            super.removeRange(i10 - 1, i11 - 1);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return super.size() + 1;
        }
    }

    public void A(int i10) {
        c cVar = this.f14677b.get(i10).get(0);
        this.f14676a.append(i10, 0);
        if (cVar != null) {
            cVar.d();
            getEventBus().p(new u6.k());
        }
    }

    @SafeVarargs
    public final void B(int i10, Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
        int d10 = this.f14677b.get(i10).d(clsArr);
        if (d10 >= 0) {
            this.f14676a.append(i10, d10);
            getEventBus().p(new u6.j());
        }
        ((l) getStateModel(l.class)).L(false);
    }

    public void C(Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d> cls, d.c cVar) {
        this.f14678c.c(cls, cVar);
    }

    public void D(int i10) {
        c i11 = i(i10);
        this.f14676a.append(i10, h(i10) - 1);
        if (i11 != null) {
            i11.d();
            getEventBus().p(new u6.k());
        }
    }

    @SafeVarargs
    public final void E(int i10, Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
        this.f14677b.get(i10).e(clsArr);
        getEventBus().p(new u6.j());
    }

    @SafeVarargs
    public final void F(int i10, Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>... clsArr) {
        this.f14677b.get(i10).g(clsArr);
        getEventBus().p(new u6.j());
    }

    protected c g(int i10) {
        return j(i10, 1);
    }

    public int h(int i10) {
        return Math.min(Math.max(this.f14676a.get(i10, 0), 0), this.f14677b.get(i10).size() - 1);
    }

    protected c i(int i10) {
        return j(i10, -1);
    }

    protected c j(int i10, int i11) {
        return this.f14677b.get(i10).get(h(i10) + i11);
    }

    public boolean l(int i10) {
        if (this.f14677b.get(i10).size() - 1 > h(i10)) {
            return true;
        }
        return false;
    }

    public boolean m(int i10) {
        if (h(i10) > 0) {
            return true;
        }
        return false;
    }

    public void o(int i10) {
        c g10 = g(i10);
        this.f14676a.append(i10, h(i10) + 1);
        if (g10 != null) {
            g10.d();
            getEventBus().p(new u6.l());
        }
    }

    public void p(int i10) {
        this.f14677b.get(i10).clear();
    }

    public void z() {
        c cVar = this.f14677b.get(0).get(0);
        if (cVar != null) {
            cVar.d();
            getEventBus().p(new u6.k());
        }
        for (int i10 = 0; i10 < this.f14676a.size(); i10++) {
            this.f14677b.get(this.f14676a.keyAt(i10)).clear();
        }
        this.f14676a.clear();
    }
}
