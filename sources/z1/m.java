package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.core.view.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: Transition.java */
/* loaded from: classes.dex */
public abstract class m implements Cloneable {
    private static final int[] G = {2, 1, 3, 4};
    private static final g H = new a();
    private static ThreadLocal<androidx.collection.a<Animator, d>> I = new ThreadLocal<>();
    p C;
    private e D;
    private androidx.collection.a<String, String> E;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<t> f55579t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<t> f55580u;

    /* renamed from: a  reason: collision with root package name */
    private String f55560a = getClass().getName();

    /* renamed from: b  reason: collision with root package name */
    private long f55561b = -1;

    /* renamed from: c  reason: collision with root package name */
    long f55562c = -1;

    /* renamed from: d  reason: collision with root package name */
    private TimeInterpolator f55563d = null;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<Integer> f55564e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    ArrayList<View> f55565f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<String> f55566g = null;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<Class<?>> f55567h = null;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<Integer> f55568i = null;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<View> f55569j = null;

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<Class<?>> f55570k = null;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<String> f55571l = null;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<Integer> f55572m = null;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<View> f55573n = null;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<Class<?>> f55574o = null;

    /* renamed from: p  reason: collision with root package name */
    private u f55575p = new u();

    /* renamed from: q  reason: collision with root package name */
    private u f55576q = new u();

    /* renamed from: r  reason: collision with root package name */
    q f55577r = null;

    /* renamed from: s  reason: collision with root package name */
    private int[] f55578s = G;

    /* renamed from: v  reason: collision with root package name */
    boolean f55581v = false;

    /* renamed from: w  reason: collision with root package name */
    ArrayList<Animator> f55582w = new ArrayList<>();

    /* renamed from: x  reason: collision with root package name */
    private int f55583x = 0;

    /* renamed from: y  reason: collision with root package name */
    private boolean f55584y = false;

    /* renamed from: z  reason: collision with root package name */
    private boolean f55585z = false;
    private ArrayList<f> A = null;
    private ArrayList<Animator> B = new ArrayList<>();
    private g F = H;

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    class a extends g {
        a() {
        }

        @Override // z1.g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f55586a;

        b(androidx.collection.a aVar) {
            this.f55586a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f55586a.remove(animator);
            m.this.f55582w.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            m.this.f55582w.add(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.this.q();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        View f55589a;

        /* renamed from: b  reason: collision with root package name */
        String f55590b;

        /* renamed from: c  reason: collision with root package name */
        t f55591c;

        /* renamed from: d  reason: collision with root package name */
        s0 f55592d;

        /* renamed from: e  reason: collision with root package name */
        m f55593e;

        d(View view, String str, m mVar, s0 s0Var, t tVar) {
            this.f55589a = view;
            this.f55590b = str;
            this.f55591c = tVar;
            this.f55592d = s0Var;
            this.f55593e = mVar;
        }
    }

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        public abstract Rect a(m mVar);
    }

    /* compiled from: Transition.java */
    /* loaded from: classes.dex */
    public interface f {
        void a(m mVar);

        void b(m mVar);

        void c(m mVar);

        void d(m mVar);

        void e(m mVar);
    }

    private static androidx.collection.a<Animator, d> A() {
        androidx.collection.a<Animator, d> aVar = I.get();
        if (aVar == null) {
            androidx.collection.a<Animator, d> aVar2 = new androidx.collection.a<>();
            I.set(aVar2);
            return aVar2;
        }
        return aVar;
    }

    private static boolean K(t tVar, t tVar2, String str) {
        Object obj = tVar.f55628a.get(str);
        Object obj2 = tVar2.f55628a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void L(androidx.collection.a<View, t> aVar, androidx.collection.a<View, t> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View valueAt = sparseArray.valueAt(i10);
            if (valueAt != null && J(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && J(view)) {
                t tVar = aVar.get(valueAt);
                t tVar2 = aVar2.get(view);
                if (tVar != null && tVar2 != null) {
                    this.f55579t.add(tVar);
                    this.f55580u.add(tVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void M(androidx.collection.a<View, t> aVar, androidx.collection.a<View, t> aVar2) {
        t remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View j10 = aVar.j(size);
            if (j10 != null && J(j10) && (remove = aVar2.remove(j10)) != null && J(remove.f55629b)) {
                this.f55579t.add(aVar.l(size));
                this.f55580u.add(remove);
            }
        }
    }

    private void N(androidx.collection.a<View, t> aVar, androidx.collection.a<View, t> aVar2, androidx.collection.e<View> eVar, androidx.collection.e<View> eVar2) {
        View e10;
        int o10 = eVar.o();
        for (int i10 = 0; i10 < o10; i10++) {
            View p10 = eVar.p(i10);
            if (p10 != null && J(p10) && (e10 = eVar2.e(eVar.j(i10))) != null && J(e10)) {
                t tVar = aVar.get(p10);
                t tVar2 = aVar2.get(e10);
                if (tVar != null && tVar2 != null) {
                    this.f55579t.add(tVar);
                    this.f55580u.add(tVar2);
                    aVar.remove(p10);
                    aVar2.remove(e10);
                }
            }
        }
    }

    private void O(androidx.collection.a<View, t> aVar, androidx.collection.a<View, t> aVar2, androidx.collection.a<String, View> aVar3, androidx.collection.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View n10 = aVar3.n(i10);
            if (n10 != null && J(n10) && (view = aVar4.get(aVar3.j(i10))) != null && J(view)) {
                t tVar = aVar.get(n10);
                t tVar2 = aVar2.get(view);
                if (tVar != null && tVar2 != null) {
                    this.f55579t.add(tVar);
                    this.f55580u.add(tVar2);
                    aVar.remove(n10);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void P(u uVar, u uVar2) {
        androidx.collection.a<View, t> aVar = new androidx.collection.a<>(uVar.f55631a);
        androidx.collection.a<View, t> aVar2 = new androidx.collection.a<>(uVar2.f55631a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55578s;
            if (i10 < iArr.length) {
                int i11 = iArr[i10];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                N(aVar, aVar2, uVar.f55633c, uVar2.f55633c);
                            }
                        } else {
                            L(aVar, aVar2, uVar.f55632b, uVar2.f55632b);
                        }
                    } else {
                        O(aVar, aVar2, uVar.f55634d, uVar2.f55634d);
                    }
                } else {
                    M(aVar, aVar2);
                }
                i10++;
            } else {
                c(aVar, aVar2);
                return;
            }
        }
    }

    private void V(Animator animator, androidx.collection.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(androidx.collection.a<View, t> aVar, androidx.collection.a<View, t> aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            t n10 = aVar.n(i10);
            if (J(n10.f55629b)) {
                this.f55579t.add(n10);
                this.f55580u.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            t n11 = aVar2.n(i11);
            if (J(n11.f55629b)) {
                this.f55580u.add(n11);
                this.f55579t.add(null);
            }
        }
    }

    private static void d(u uVar, View view, t tVar) {
        uVar.f55631a.put(view, tVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (uVar.f55632b.indexOfKey(id2) >= 0) {
                uVar.f55632b.put(id2, null);
            } else {
                uVar.f55632b.put(id2, view);
            }
        }
        String K = g1.K(view);
        if (K != null) {
            if (uVar.f55634d.containsKey(K)) {
                uVar.f55634d.put(K, null);
            } else {
                uVar.f55634d.put(K, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (uVar.f55633c.h(itemIdAtPosition) >= 0) {
                    View e10 = uVar.f55633c.e(itemIdAtPosition);
                    if (e10 != null) {
                        g1.z0(e10, false);
                        uVar.f55633c.k(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                g1.z0(view, true);
                uVar.f55633c.k(itemIdAtPosition, view);
            }
        }
    }

    private void h(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f55568i;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id2))) {
            return;
        }
        ArrayList<View> arrayList2 = this.f55569j;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList<Class<?>> arrayList3 = this.f55570k;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f55570k.get(i10).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            t tVar = new t(view);
            if (z10) {
                j(tVar);
            } else {
                g(tVar);
            }
            tVar.f55630c.add(this);
            i(tVar);
            if (z10) {
                d(this.f55575p, view, tVar);
            } else {
                d(this.f55576q, view, tVar);
            }
        }
        if (view instanceof ViewGroup) {
            ArrayList<Integer> arrayList4 = this.f55572m;
            if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id2))) {
                return;
            }
            ArrayList<View> arrayList5 = this.f55573n;
            if (arrayList5 != null && arrayList5.contains(view)) {
                return;
            }
            ArrayList<Class<?>> arrayList6 = this.f55574o;
            if (arrayList6 != null) {
                int size2 = arrayList6.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if (this.f55574o.get(i11).isInstance(view)) {
                        return;
                    }
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                h(viewGroup.getChildAt(i12), z10);
            }
        }
    }

    public long B() {
        return this.f55561b;
    }

    public List<Integer> C() {
        return this.f55564e;
    }

    public List<String> D() {
        return this.f55566g;
    }

    public List<Class<?>> E() {
        return this.f55567h;
    }

    public List<View> F() {
        return this.f55565f;
    }

    public String[] G() {
        return null;
    }

    public t H(View view, boolean z10) {
        u uVar;
        q qVar = this.f55577r;
        if (qVar != null) {
            return qVar.H(view, z10);
        }
        if (z10) {
            uVar = this.f55575p;
        } else {
            uVar = this.f55576q;
        }
        return uVar.f55631a.get(view);
    }

    public boolean I(t tVar, t tVar2) {
        if (tVar == null || tVar2 == null) {
            return false;
        }
        String[] G2 = G();
        if (G2 != null) {
            for (String str : G2) {
                if (!K(tVar, tVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : tVar.f55628a.keySet()) {
            if (K(tVar, tVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean J(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f55568i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f55569j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f55570k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f55570k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f55571l != null && g1.K(view) != null && this.f55571l.contains(g1.K(view))) {
            return false;
        }
        if ((this.f55564e.size() == 0 && this.f55565f.size() == 0 && (((arrayList = this.f55567h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f55566g) == null || arrayList2.isEmpty()))) || this.f55564e.contains(Integer.valueOf(id2)) || this.f55565f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f55566g;
        if (arrayList6 != null && arrayList6.contains(g1.K(view))) {
            return true;
        }
        if (this.f55567h != null) {
            for (int i11 = 0; i11 < this.f55567h.size(); i11++) {
                if (this.f55567h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Q(View view) {
        if (!this.f55585z) {
            for (int size = this.f55582w.size() - 1; size >= 0; size--) {
                z1.a.b(this.f55582w.get(size));
            }
            ArrayList<f> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size2 = arrayList2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    ((f) arrayList2.get(i10)).c(this);
                }
            }
            this.f55584y = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(ViewGroup viewGroup) {
        d dVar;
        boolean z10;
        this.f55579t = new ArrayList<>();
        this.f55580u = new ArrayList<>();
        P(this.f55575p, this.f55576q);
        androidx.collection.a<Animator, d> A = A();
        int size = A.size();
        s0 d10 = c0.d(viewGroup);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator j10 = A.j(i10);
            if (j10 != null && (dVar = A.get(j10)) != null && dVar.f55589a != null && d10.equals(dVar.f55592d)) {
                t tVar = dVar.f55591c;
                View view = dVar.f55589a;
                t H2 = H(view, true);
                t w10 = w(view, true);
                if (H2 == null && w10 == null) {
                    w10 = this.f55576q.f55631a.get(view);
                }
                if ((H2 != null || w10 != null) && dVar.f55593e.I(tVar, w10)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (!j10.isRunning() && !j10.isStarted()) {
                        A.remove(j10);
                    } else {
                        j10.cancel();
                    }
                }
            }
        }
        p(viewGroup, this.f55575p, this.f55576q, this.f55579t, this.f55580u);
        W();
    }

    public m S(f fVar) {
        ArrayList<f> arrayList = this.A;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.A.size() == 0) {
            this.A = null;
        }
        return this;
    }

    public m T(View view) {
        this.f55565f.remove(view);
        return this;
    }

    public void U(View view) {
        if (this.f55584y) {
            if (!this.f55585z) {
                for (int size = this.f55582w.size() - 1; size >= 0; size--) {
                    z1.a.c(this.f55582w.get(size));
                }
                ArrayList<f> arrayList = this.A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.A.clone();
                    int size2 = arrayList2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((f) arrayList2.get(i10)).d(this);
                    }
                }
            }
            this.f55584y = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void W() {
        e0();
        androidx.collection.a<Animator, d> A = A();
        Iterator<Animator> it2 = this.B.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (A.containsKey(next)) {
                e0();
                V(next, A);
            }
        }
        this.B.clear();
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(boolean z10) {
        this.f55581v = z10;
    }

    public m Y(long j10) {
        this.f55562c = j10;
        return this;
    }

    public void Z(e eVar) {
        this.D = eVar;
    }

    public m a(f fVar) {
        if (this.A == null) {
            this.A = new ArrayList<>();
        }
        this.A.add(fVar);
        return this;
    }

    public m a0(TimeInterpolator timeInterpolator) {
        this.f55563d = timeInterpolator;
        return this;
    }

    public m b(View view) {
        this.f55565f.add(view);
        return this;
    }

    public void b0(g gVar) {
        if (gVar == null) {
            this.F = H;
        } else {
            this.F = gVar;
        }
    }

    public void c0(p pVar) {
        this.C = pVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancel() {
        for (int size = this.f55582w.size() - 1; size >= 0; size--) {
            this.f55582w.get(size).cancel();
        }
        ArrayList<f> arrayList = this.A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.A.clone();
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((f) arrayList2.get(i10)).e(this);
            }
        }
    }

    public m d0(long j10) {
        this.f55561b = j10;
        return this;
    }

    protected void e(Animator animator) {
        if (animator == null) {
            q();
            return;
        }
        if (s() >= 0) {
            animator.setDuration(s());
        }
        if (B() >= 0) {
            animator.setStartDelay(B() + animator.getStartDelay());
        }
        if (v() != null) {
            animator.setInterpolator(v());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e0() {
        if (this.f55583x == 0) {
            ArrayList<f> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((f) arrayList2.get(i10)).a(this);
                }
            }
            this.f55585z = false;
        }
        this.f55583x++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String f0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f55562c != -1) {
            str2 = str2 + "dur(" + this.f55562c + ") ";
        }
        if (this.f55561b != -1) {
            str2 = str2 + "dly(" + this.f55561b + ") ";
        }
        if (this.f55563d != null) {
            str2 = str2 + "interp(" + this.f55563d + ") ";
        }
        if (this.f55564e.size() > 0 || this.f55565f.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.f55564e.size() > 0) {
                for (int i10 = 0; i10 < this.f55564e.size(); i10++) {
                    if (i10 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f55564e.get(i10);
                }
            }
            if (this.f55565f.size() > 0) {
                for (int i11 = 0; i11 < this.f55565f.size(); i11++) {
                    if (i11 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f55565f.get(i11);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    public abstract void g(t tVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(t tVar) {
        String[] b10;
        if (this.C == null || tVar.f55628a.isEmpty() || (b10 = this.C.b()) == null) {
            return;
        }
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < b10.length) {
                if (!tVar.f55628a.containsKey(b10[i10])) {
                    break;
                }
                i10++;
            } else {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            this.C.a(tVar);
        }
    }

    public abstract void j(t tVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        androidx.collection.a<String, String> aVar;
        l(z10);
        if ((this.f55564e.size() <= 0 && this.f55565f.size() <= 0) || (((arrayList = this.f55566g) != null && !arrayList.isEmpty()) || ((arrayList2 = this.f55567h) != null && !arrayList2.isEmpty()))) {
            h(viewGroup, z10);
        } else {
            for (int i10 = 0; i10 < this.f55564e.size(); i10++) {
                View findViewById = viewGroup.findViewById(this.f55564e.get(i10).intValue());
                if (findViewById != null) {
                    t tVar = new t(findViewById);
                    if (z10) {
                        j(tVar);
                    } else {
                        g(tVar);
                    }
                    tVar.f55630c.add(this);
                    i(tVar);
                    if (z10) {
                        d(this.f55575p, findViewById, tVar);
                    } else {
                        d(this.f55576q, findViewById, tVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f55565f.size(); i11++) {
                View view = this.f55565f.get(i11);
                t tVar2 = new t(view);
                if (z10) {
                    j(tVar2);
                } else {
                    g(tVar2);
                }
                tVar2.f55630c.add(this);
                i(tVar2);
                if (z10) {
                    d(this.f55575p, view, tVar2);
                } else {
                    d(this.f55576q, view, tVar2);
                }
            }
        }
        if (!z10 && (aVar = this.E) != null) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList3.add(this.f55575p.f55634d.remove(this.E.j(i12)));
            }
            for (int i13 = 0; i13 < size; i13++) {
                View view2 = (View) arrayList3.get(i13);
                if (view2 != null) {
                    this.f55575p.f55634d.put(this.E.n(i13), view2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(boolean z10) {
        if (z10) {
            this.f55575p.f55631a.clear();
            this.f55575p.f55632b.clear();
            this.f55575p.f55633c.a();
            return;
        }
        this.f55576q.f55631a.clear();
        this.f55576q.f55632b.clear();
        this.f55576q.f55633c.a();
    }

    @Override // 
    /* renamed from: m */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.B = new ArrayList<>();
            mVar.f55575p = new u();
            mVar.f55576q = new u();
            mVar.f55579t = null;
            mVar.f55580u = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator o(ViewGroup viewGroup, t tVar, t tVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(ViewGroup viewGroup, u uVar, u uVar2, ArrayList<t> arrayList, ArrayList<t> arrayList2) {
        boolean z10;
        Animator o10;
        int i10;
        View view;
        Animator animator;
        t tVar;
        Animator animator2;
        t tVar2;
        androidx.collection.a<Animator, d> A = A();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j10 = Long.MAX_VALUE;
        int i11 = 0;
        while (i11 < size) {
            t tVar3 = arrayList.get(i11);
            t tVar4 = arrayList2.get(i11);
            if (tVar3 != null && !tVar3.f55630c.contains(this)) {
                tVar3 = null;
            }
            if (tVar4 != null && !tVar4.f55630c.contains(this)) {
                tVar4 = null;
            }
            if (tVar3 != null || tVar4 != null) {
                if (tVar3 != null && tVar4 != null && !I(tVar3, tVar4)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && (o10 = o(viewGroup, tVar3, tVar4)) != null) {
                    if (tVar4 != null) {
                        view = tVar4.f55629b;
                        String[] G2 = G();
                        if (G2 != null && G2.length > 0) {
                            tVar2 = new t(view);
                            i10 = size;
                            t tVar5 = uVar2.f55631a.get(view);
                            if (tVar5 != null) {
                                int i12 = 0;
                                while (i12 < G2.length) {
                                    Map<String, Object> map = tVar2.f55628a;
                                    String str = G2[i12];
                                    map.put(str, tVar5.f55628a.get(str));
                                    i12++;
                                    G2 = G2;
                                }
                            }
                            int size2 = A.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 < size2) {
                                    d dVar = A.get(A.j(i13));
                                    if (dVar.f55591c != null && dVar.f55589a == view && dVar.f55590b.equals(x()) && dVar.f55591c.equals(tVar2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i13++;
                                } else {
                                    animator2 = o10;
                                    break;
                                }
                            }
                        } else {
                            i10 = size;
                            animator2 = o10;
                            tVar2 = null;
                        }
                        animator = animator2;
                        tVar = tVar2;
                    } else {
                        i10 = size;
                        view = tVar3.f55629b;
                        animator = o10;
                        tVar = null;
                    }
                    if (animator != null) {
                        p pVar = this.C;
                        if (pVar != null) {
                            long c10 = pVar.c(viewGroup, this, tVar3, tVar4);
                            sparseIntArray.put(this.B.size(), (int) c10);
                            j10 = Math.min(c10, j10);
                        }
                        A.put(animator, new d(view, x(), this, c0.d(viewGroup), tVar));
                        this.B.add(animator);
                        j10 = j10;
                    }
                    i11++;
                    size = i10;
                }
            }
            i10 = size;
            i11++;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator3 = this.B.get(sparseIntArray.keyAt(i14));
                animator3.setStartDelay((sparseIntArray.valueAt(i14) - j10) + animator3.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q() {
        int i10 = this.f55583x - 1;
        this.f55583x = i10;
        if (i10 == 0) {
            ArrayList<f> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((f) arrayList2.get(i11)).b(this);
                }
            }
            for (int i12 = 0; i12 < this.f55575p.f55633c.o(); i12++) {
                View p10 = this.f55575p.f55633c.p(i12);
                if (p10 != null) {
                    g1.z0(p10, false);
                }
            }
            for (int i13 = 0; i13 < this.f55576q.f55633c.o(); i13++) {
                View p11 = this.f55576q.f55633c.p(i13);
                if (p11 != null) {
                    g1.z0(p11, false);
                }
            }
            this.f55585z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(ViewGroup viewGroup) {
        androidx.collection.a<Animator, d> A = A();
        int size = A.size();
        if (viewGroup != null && size != 0) {
            s0 d10 = c0.d(viewGroup);
            androidx.collection.a aVar = new androidx.collection.a(A);
            A.clear();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = (d) aVar.n(i10);
                if (dVar.f55589a != null && d10 != null && d10.equals(dVar.f55592d)) {
                    ((Animator) aVar.j(i10)).end();
                }
            }
        }
    }

    public long s() {
        return this.f55562c;
    }

    public Rect t() {
        e eVar = this.D;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public String toString() {
        return f0("");
    }

    public e u() {
        return this.D;
    }

    public TimeInterpolator v() {
        return this.f55563d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t w(View view, boolean z10) {
        ArrayList<t> arrayList;
        ArrayList<t> arrayList2;
        q qVar = this.f55577r;
        if (qVar != null) {
            return qVar.w(view, z10);
        }
        if (z10) {
            arrayList = this.f55579t;
        } else {
            arrayList = this.f55580u;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                t tVar = arrayList.get(i10);
                if (tVar == null) {
                    return null;
                }
                if (tVar.f55629b == view) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 < 0) {
            return null;
        }
        if (z10) {
            arrayList2 = this.f55580u;
        } else {
            arrayList2 = this.f55579t;
        }
        return arrayList2.get(i10);
    }

    public String x() {
        return this.f55560a;
    }

    public g y() {
        return this.F;
    }

    public p z() {
        return this.C;
    }
}
