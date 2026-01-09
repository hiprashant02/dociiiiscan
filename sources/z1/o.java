package z1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.g1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: TransitionManager.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private static m f55595a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<m>>>> f55596b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static ArrayList<ViewGroup> f55597c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, m mVar) {
        if (!f55597c.contains(viewGroup) && g1.T(viewGroup)) {
            f55597c.add(viewGroup);
            if (mVar == null) {
                mVar = f55595a;
            }
            m clone = mVar.clone();
            g(viewGroup, clone);
            j.f(viewGroup, null);
            f(viewGroup, clone);
        }
    }

    private static void b(j jVar, m mVar) {
        ViewGroup d10 = jVar.d();
        if (!f55597c.contains(d10)) {
            j c10 = j.c(d10);
            if (mVar == null) {
                if (c10 != null) {
                    c10.b();
                }
                jVar.a();
                return;
            }
            f55597c.add(d10);
            m clone = mVar.clone();
            if (c10 != null && c10.e()) {
                clone.X(true);
            }
            g(d10, clone);
            jVar.a();
            f(d10, clone);
        }
    }

    public static void c(ViewGroup viewGroup) {
        f55597c.remove(viewGroup);
        ArrayList<m> arrayList = d().get(viewGroup);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((m) arrayList2.get(size)).r(viewGroup);
            }
        }
    }

    static androidx.collection.a<ViewGroup, ArrayList<m>> d() {
        androidx.collection.a<ViewGroup, ArrayList<m>> aVar;
        WeakReference<androidx.collection.a<ViewGroup, ArrayList<m>>> weakReference = f55596b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a<ViewGroup, ArrayList<m>> aVar2 = new androidx.collection.a<>();
        f55596b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    public static void e(j jVar, m mVar) {
        b(jVar, mVar);
    }

    private static void f(ViewGroup viewGroup, m mVar) {
        if (mVar != null && viewGroup != null) {
            a aVar = new a(mVar, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    private static void g(ViewGroup viewGroup, m mVar) {
        ArrayList<m> arrayList = d().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<m> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().Q(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.k(viewGroup, true);
        }
        j c10 = j.c(viewGroup);
        if (c10 != null) {
            c10.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        m f55598a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f55599b;

        /* compiled from: TransitionManager.java */
        /* renamed from: z1.o$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0761a extends n {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f55600a;

            C0761a(androidx.collection.a aVar) {
                this.f55600a = aVar;
            }

            @Override // z1.m.f
            public void b(m mVar) {
                ((ArrayList) this.f55600a.get(a.this.f55599b)).remove(mVar);
                mVar.S(this);
            }
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f55598a = mVar;
            this.f55599b = viewGroup;
        }

        private void a() {
            this.f55599b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f55599b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f55597c.remove(this.f55599b)) {
                return true;
            }
            androidx.collection.a<ViewGroup, ArrayList<m>> d10 = o.d();
            ArrayList<m> arrayList = d10.get(this.f55599b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                d10.put(this.f55599b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f55598a);
            this.f55598a.a(new C0761a(d10));
            this.f55598a.k(this.f55599b, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((m) it2.next()).U(this.f55599b);
                }
            }
            this.f55598a.R(this.f55599b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f55597c.remove(this.f55599b);
            ArrayList<m> arrayList = o.d().get(this.f55599b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<m> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().U(this.f55599b);
                }
            }
            this.f55598a.l(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
