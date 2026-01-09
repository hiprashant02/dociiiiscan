package z1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.e;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import z1.m;
/* compiled from: FragmentTransitionSupport.java */
/* loaded from: classes.dex */
public class e extends androidx.fragment.app.i0 {

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class a extends m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f55529a;

        a(Rect rect) {
            this.f55529a = rect;
        }

        @Override // z1.m.e
        public Rect a(m mVar) {
            return this.f55529a;
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class c extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f55534a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f55535b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f55536c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f55537d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f55538e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ArrayList f55539f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f55534a = obj;
            this.f55535b = arrayList;
            this.f55536c = obj2;
            this.f55537d = arrayList2;
            this.f55538e = obj3;
            this.f55539f = arrayList3;
        }

        @Override // z1.n, z1.m.f
        public void a(m mVar) {
            Object obj = this.f55534a;
            if (obj != null) {
                e.this.w(obj, this.f55535b, null);
            }
            Object obj2 = this.f55536c;
            if (obj2 != null) {
                e.this.w(obj2, this.f55537d, null);
            }
            Object obj3 = this.f55538e;
            if (obj3 != null) {
                e.this.w(obj3, this.f55539f, null);
            }
        }

        @Override // z1.m.f
        public void b(m mVar) {
            mVar.S(this);
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class d implements e.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f55541a;

        d(m mVar) {
            this.f55541a = mVar;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            this.f55541a.cancel();
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class f extends m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f55545a;

        f(Rect rect) {
            this.f55545a = rect;
        }

        @Override // z1.m.e
        public Rect a(m mVar) {
            Rect rect = this.f55545a;
            if (rect != null && !rect.isEmpty()) {
                return this.f55545a;
            }
            return null;
        }
    }

    private static boolean v(m mVar) {
        if (androidx.fragment.app.i0.i(mVar.C()) && androidx.fragment.app.i0.i(mVar.D()) && androidx.fragment.app.i0.i(mVar.E())) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.i0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((m) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.i0
    public void b(Object obj, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        if (mVar == null) {
            return;
        }
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int l02 = qVar.l0();
            while (i10 < l02) {
                b(qVar.k0(i10), arrayList);
                i10++;
            }
        } else if (!v(mVar) && androidx.fragment.app.i0.i(mVar.F())) {
            int size = arrayList.size();
            while (i10 < size) {
                mVar.b(arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.i0
    public void c(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (m) obj);
    }

    @Override // androidx.fragment.app.i0
    public boolean e(Object obj) {
        return obj instanceof m;
    }

    @Override // androidx.fragment.app.i0
    public Object f(Object obj) {
        if (obj != null) {
            return ((m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.i0
    public Object j(Object obj, Object obj2, Object obj3) {
        m mVar = (m) obj;
        m mVar2 = (m) obj2;
        m mVar3 = (m) obj3;
        if (mVar != null && mVar2 != null) {
            mVar = new q().i0(mVar).i0(mVar2).q0(1);
        } else if (mVar == null) {
            if (mVar2 != null) {
                mVar = mVar2;
            } else {
                mVar = null;
            }
        }
        if (mVar3 != null) {
            q qVar = new q();
            if (mVar != null) {
                qVar.i0(mVar);
            }
            qVar.i0(mVar3);
            return qVar;
        }
        return mVar;
    }

    @Override // androidx.fragment.app.i0
    public Object k(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.i0((m) obj);
        }
        if (obj2 != null) {
            qVar.i0((m) obj2);
        }
        if (obj3 != null) {
            qVar.i0((m) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.i0
    public void m(Object obj, View view, ArrayList<View> arrayList) {
        ((m) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.i0
    public void n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((m) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.i0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((m) obj).Z(new f(rect));
        }
    }

    @Override // androidx.fragment.app.i0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((m) obj).Z(new a(rect));
        }
    }

    @Override // androidx.fragment.app.i0
    public void q(Fragment fragment, Object obj, androidx.core.os.e eVar, Runnable runnable) {
        m mVar = (m) obj;
        eVar.c(new d(mVar));
        mVar.a(new C0760e(runnable));
    }

    @Override // androidx.fragment.app.i0
    public void s(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        List<View> F = qVar.F();
        F.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.i0.d(F, arrayList.get(i10));
        }
        F.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }

    @Override // androidx.fragment.app.i0
    public void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.F().clear();
            qVar.F().addAll(arrayList2);
            w(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.i0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.i0((m) obj);
        return qVar;
    }

    public void w(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        int size;
        m mVar = (m) obj;
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int l02 = qVar.l0();
            while (i10 < l02) {
                w(qVar.k0(i10), arrayList, arrayList2);
                i10++;
            }
        } else if (!v(mVar)) {
            List<View> F = mVar.F();
            if (F.size() == arrayList.size() && F.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    size = 0;
                } else {
                    size = arrayList2.size();
                }
                while (i10 < size) {
                    mVar.b(arrayList2.get(i10));
                    i10++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    mVar.T(arrayList.get(size2));
                }
            }
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class b implements m.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f55531a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f55532b;

        b(View view, ArrayList arrayList) {
            this.f55531a = view;
            this.f55532b = arrayList;
        }

        @Override // z1.m.f
        public void a(m mVar) {
            mVar.S(this);
            mVar.a(this);
        }

        @Override // z1.m.f
        public void b(m mVar) {
            mVar.S(this);
            this.f55531a.setVisibility(8);
            int size = this.f55532b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f55532b.get(i10)).setVisibility(0);
            }
        }

        @Override // z1.m.f
        public void c(m mVar) {
        }

        @Override // z1.m.f
        public void d(m mVar) {
        }

        @Override // z1.m.f
        public void e(m mVar) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: z1.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0760e implements m.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f55543a;

        C0760e(Runnable runnable) {
            this.f55543a = runnable;
        }

        @Override // z1.m.f
        public void b(m mVar) {
            this.f55543a.run();
        }

        @Override // z1.m.f
        public void a(m mVar) {
        }

        @Override // z1.m.f
        public void c(m mVar) {
        }

        @Override // z1.m.f
        public void d(m mVar) {
        }

        @Override // z1.m.f
        public void e(m mVar) {
        }
    }
}
