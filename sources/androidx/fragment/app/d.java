package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.os.e;
import androidx.core.view.d1;
import androidx.core.view.g1;
import androidx.core.view.u2;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
class d extends SpecialEffectsController {

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5416a;

        static {
            int[] iArr = new int[SpecialEffectsController.Operation.State.values().length];
            f5416a = iArr;
            try {
                iArr[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5416a[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5416a[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5416a[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f5417a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5418b;

        b(List list, SpecialEffectsController.Operation operation) {
            this.f5417a = list;
            this.f5418b = operation;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5417a.contains(this.f5418b)) {
                this.f5417a.remove(this.f5418b);
                d.this.s(this.f5418b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f5420a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5421b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f5422c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5423d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k f5424e;

        c(ViewGroup viewGroup, View view, boolean z10, SpecialEffectsController.Operation operation, k kVar) {
            this.f5420a = viewGroup;
            this.f5421b = view;
            this.f5422c = z10;
            this.f5423d = operation;
            this.f5424e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5420a.endViewTransition(this.f5421b);
            if (this.f5422c) {
                this.f5423d.e().applyState(this.f5421b);
            }
            this.f5424e.a();
            if (w.K0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f5423d + " has ended.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: androidx.fragment.app.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0072d implements e.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Animator f5426a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5427b;

        C0072d(Animator animator, SpecialEffectsController.Operation operation) {
            this.f5426a = animator;
            this.f5427b = operation;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            this.f5426a.end();
            if (w.K0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f5427b + " has been canceled.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class f implements e.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f5435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f5436b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f5437c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5438d;

        f(View view, ViewGroup viewGroup, k kVar, SpecialEffectsController.Operation operation) {
            this.f5435a = view;
            this.f5436b = viewGroup;
            this.f5437c = kVar;
            this.f5438d = operation;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            this.f5435a.clearAnimation();
            this.f5436b.endViewTransition(this.f5435a);
            this.f5437c.a();
            if (w.K0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f5438d + " has been cancelled.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5440a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5441b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f5442c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f5443d;

        g(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, androidx.collection.a aVar) {
            this.f5440a = operation;
            this.f5441b = operation2;
            this.f5442c = z10;
            this.f5443d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.a(this.f5440a.f(), this.f5441b.f(), this.f5442c, this.f5443d, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i0 f5445a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5446b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f5447c;

        h(i0 i0Var, View view, Rect rect) {
            this.f5445a = i0Var;
            this.f5446b = view;
            this.f5447c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5445a.h(this.f5446b, this.f5447c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f5449a;

        i(ArrayList arrayList) {
            this.f5449a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.d(this.f5449a, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f5451a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5452b;

        j(m mVar, SpecialEffectsController.Operation operation) {
            this.f5451a = mVar;
            this.f5452b = operation;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5451a.a();
            if (w.K0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.f5452b + "has completed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class k extends l {

        /* renamed from: c  reason: collision with root package name */
        private boolean f5454c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5455d;

        /* renamed from: e  reason: collision with root package name */
        private k.a f5456e;

        k(SpecialEffectsController.Operation operation, androidx.core.os.e eVar, boolean z10) {
            super(operation, eVar);
            this.f5455d = false;
            this.f5454c = z10;
        }

        k.a e(Context context) {
            boolean z10;
            if (this.f5455d) {
                return this.f5456e;
            }
            Fragment f10 = b().f();
            if (b().e() == SpecialEffectsController.Operation.State.VISIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            k.a b10 = androidx.fragment.app.k.b(context, f10, z10, this.f5454c);
            this.f5456e = b10;
            this.f5455d = true;
            return b10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        private final SpecialEffectsController.Operation f5457a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.os.e f5458b;

        l(SpecialEffectsController.Operation operation, androidx.core.os.e eVar) {
            this.f5457a = operation;
            this.f5458b = eVar;
        }

        void a() {
            this.f5457a.d(this.f5458b);
        }

        SpecialEffectsController.Operation b() {
            return this.f5457a;
        }

        androidx.core.os.e c() {
            return this.f5458b;
        }

        boolean d() {
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation.State from = SpecialEffectsController.Operation.State.from(this.f5457a.f().mView);
            SpecialEffectsController.Operation.State e10 = this.f5457a.e();
            if (from != e10 && (from == (state = SpecialEffectsController.Operation.State.VISIBLE) || e10 == state)) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class m extends l {

        /* renamed from: c  reason: collision with root package name */
        private final Object f5459c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f5460d;

        /* renamed from: e  reason: collision with root package name */
        private final Object f5461e;

        m(SpecialEffectsController.Operation operation, androidx.core.os.e eVar, boolean z10, boolean z11) {
            super(operation, eVar);
            Object exitTransition;
            Object enterTransition;
            boolean allowEnterTransitionOverlap;
            if (operation.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                if (z10) {
                    enterTransition = operation.f().getReenterTransition();
                } else {
                    enterTransition = operation.f().getEnterTransition();
                }
                this.f5459c = enterTransition;
                if (z10) {
                    allowEnterTransitionOverlap = operation.f().getAllowReturnTransitionOverlap();
                } else {
                    allowEnterTransitionOverlap = operation.f().getAllowEnterTransitionOverlap();
                }
                this.f5460d = allowEnterTransitionOverlap;
            } else {
                if (z10) {
                    exitTransition = operation.f().getReturnTransition();
                } else {
                    exitTransition = operation.f().getExitTransition();
                }
                this.f5459c = exitTransition;
                this.f5460d = true;
            }
            if (z11) {
                if (z10) {
                    this.f5461e = operation.f().getSharedElementReturnTransition();
                    return;
                } else {
                    this.f5461e = operation.f().getSharedElementEnterTransition();
                    return;
                }
            }
            this.f5461e = null;
        }

        private i0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            i0 i0Var = g0.f5510a;
            if (i0Var != null && i0Var.e(obj)) {
                return i0Var;
            }
            i0 i0Var2 = g0.f5511b;
            if (i0Var2 != null && i0Var2.e(obj)) {
                return i0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        i0 e() {
            i0 f10 = f(this.f5459c);
            i0 f11 = f(this.f5461e);
            if (f10 != null && f11 != null && f10 != f11) {
                throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f5459c + " which uses a different Transition  type than its shared element transition " + this.f5461e);
            } else if (f10 == null) {
                return f11;
            } else {
                return f10;
            }
        }

        public Object g() {
            return this.f5461e;
        }

        Object h() {
            return this.f5459c;
        }

        public boolean i() {
            if (this.f5461e != null) {
                return true;
            }
            return false;
        }

        boolean j() {
            return this.f5460d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List<k> list, List<SpecialEffectsController.Operation> list2, boolean z10, Map<SpecialEffectsController.Operation, Boolean> map) {
        int i10;
        boolean z11;
        Context context;
        View view;
        int i11;
        boolean z12;
        SpecialEffectsController.Operation operation;
        ViewGroup m10 = m();
        Context context2 = m10.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator<k> it2 = list.iterator();
        boolean z13 = false;
        while (true) {
            i10 = 2;
            if (!it2.hasNext()) {
                break;
            }
            k next = it2.next();
            if (next.d()) {
                next.a();
            } else {
                k.a e10 = next.e(context2);
                if (e10 == null) {
                    next.a();
                } else {
                    Animator animator = e10.f5543b;
                    if (animator == null) {
                        arrayList.add(next);
                    } else {
                        SpecialEffectsController.Operation b10 = next.b();
                        Fragment f10 = b10.f();
                        if (Boolean.TRUE.equals(map.get(b10))) {
                            if (w.K0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + f10 + " as this Fragment was involved in a Transition.");
                            }
                            next.a();
                        } else {
                            if (b10.e() == SpecialEffectsController.Operation.State.GONE) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                list2.remove(b10);
                            }
                            View view2 = f10.mView;
                            m10.startViewTransition(view2);
                            animator.addListener(new c(m10, view2, z12, b10, next));
                            animator.setTarget(view2);
                            animator.start();
                            if (w.K0(2)) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Animator from operation ");
                                operation = b10;
                                sb2.append(operation);
                                sb2.append(" has started.");
                                Log.v("FragmentManager", sb2.toString());
                            } else {
                                operation = b10;
                            }
                            next.c().c(new C0072d(animator, operation));
                            z13 = true;
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            k kVar = (k) it3.next();
            SpecialEffectsController.Operation b11 = kVar.b();
            Fragment f11 = b11.f();
            if (z10) {
                if (w.K0(i10)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + f11 + " as Animations cannot run alongside Transitions.");
                }
                kVar.a();
            } else if (z13) {
                if (w.K0(i10)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + f11 + " as Animations cannot run alongside Animators.");
                }
                kVar.a();
            } else {
                View view3 = f11.mView;
                Animation animation = (Animation) androidx.core.util.i.g(((k.a) androidx.core.util.i.g(kVar.e(context2))).f5542a);
                if (b11.e() != SpecialEffectsController.Operation.State.REMOVED) {
                    view3.startAnimation(animation);
                    kVar.a();
                    z11 = z13;
                    context = context2;
                    i11 = i10;
                    view = view3;
                } else {
                    m10.startViewTransition(view3);
                    k.b bVar = new k.b(animation, m10, view3);
                    z11 = z13;
                    context = context2;
                    view = view3;
                    bVar.setAnimationListener(new e(b11, m10, view3, kVar));
                    view.startAnimation(bVar);
                    i11 = 2;
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + b11 + " has started.");
                    }
                }
                kVar.c().c(new f(view, m10, kVar, b11));
                i10 = i11;
                z13 = z11;
                context2 = context;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<SpecialEffectsController.Operation, Boolean> x(List<m> list, List<SpecialEffectsController.Operation> list2, boolean z10, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        String str;
        String str2;
        String str3;
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        HashMap hashMap;
        View view2;
        Object k10;
        androidx.collection.a aVar;
        ArrayList<View> arrayList3;
        SpecialEffectsController.Operation operation3;
        ArrayList<View> arrayList4;
        Rect rect;
        i0 i0Var;
        HashMap hashMap2;
        SpecialEffectsController.Operation operation4;
        View view3;
        View view4;
        View view5;
        boolean z11 = z10;
        SpecialEffectsController.Operation operation5 = operation;
        SpecialEffectsController.Operation operation6 = operation2;
        HashMap hashMap3 = new HashMap();
        i0 i0Var2 = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                i0 e10 = mVar.e();
                if (i0Var2 == null) {
                    i0Var2 = e10;
                } else if (e10 != null && i0Var2 != e10) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (i0Var2 == null) {
            for (m mVar2 : list) {
                hashMap3.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return hashMap3;
        }
        View view6 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList<View> arrayList5 = new ArrayList<>();
        ArrayList<View> arrayList6 = new ArrayList<>();
        androidx.collection.a aVar2 = new androidx.collection.a();
        Iterator<m> it2 = list.iterator();
        Object obj3 = null;
        View view7 = null;
        boolean z12 = false;
        while (true) {
            str = "FragmentManager";
            if (!it2.hasNext()) {
                break;
            }
            m next = it2.next();
            if (!next.i() || operation5 == null || operation6 == null) {
                aVar = aVar2;
                arrayList3 = arrayList6;
                operation3 = operation5;
                arrayList4 = arrayList5;
                rect = rect2;
                i0Var = i0Var2;
                hashMap2 = hashMap3;
                View view8 = view6;
                operation4 = operation6;
                view3 = view8;
                view7 = view7;
            } else {
                Object u10 = i0Var2.u(i0Var2.f(next.g()));
                ArrayList<String> sharedElementSourceNames = operation2.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = operation.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementTargetNames = operation.f().getSharedElementTargetNames();
                View view9 = view7;
                int i10 = 0;
                while (i10 < sharedElementTargetNames.size()) {
                    int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i10));
                    ArrayList<String> arrayList7 = sharedElementTargetNames;
                    if (indexOf != -1) {
                        sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i10));
                    }
                    i10++;
                    sharedElementTargetNames = arrayList7;
                }
                ArrayList<String> sharedElementTargetNames2 = operation2.f().getSharedElementTargetNames();
                if (!z11) {
                    operation.f().getExitTransitionCallback();
                    operation2.f().getEnterTransitionCallback();
                } else {
                    operation.f().getEnterTransitionCallback();
                    operation2.f().getExitTransitionCallback();
                }
                int i11 = 0;
                for (int size = sharedElementSourceNames.size(); i11 < size; size = size) {
                    aVar2.put(sharedElementSourceNames.get(i11), sharedElementTargetNames2.get(i11));
                    i11++;
                }
                if (w.K0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator<String> it3 = sharedElementTargetNames2.iterator();
                    while (it3.hasNext()) {
                        Iterator<String> it4 = it3;
                        Log.v("FragmentManager", "Name: " + it3.next());
                        it3 = it4;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    Iterator<String> it5 = sharedElementSourceNames.iterator();
                    while (it5.hasNext()) {
                        Iterator<String> it6 = it5;
                        Log.v("FragmentManager", "Name: " + it5.next());
                        it5 = it6;
                    }
                }
                androidx.collection.a<String, View> aVar3 = new androidx.collection.a<>();
                u(aVar3, operation.f().mView);
                aVar3.p(sharedElementSourceNames);
                aVar2.p(aVar3.keySet());
                androidx.collection.a<String, View> aVar4 = new androidx.collection.a<>();
                u(aVar4, operation2.f().mView);
                aVar4.p(sharedElementTargetNames2);
                aVar4.p(aVar2.values());
                g0.c(aVar2, aVar4);
                v(aVar3, aVar2.keySet());
                v(aVar4, aVar2.values());
                if (aVar2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    aVar = aVar2;
                    arrayList3 = arrayList6;
                    operation3 = operation5;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view6;
                    i0Var = i0Var2;
                    view7 = view9;
                    obj3 = null;
                    operation4 = operation2;
                    hashMap2 = hashMap3;
                } else {
                    g0.a(operation2.f(), operation.f(), z11, aVar3, true);
                    HashMap hashMap4 = hashMap3;
                    View view10 = view6;
                    aVar = aVar2;
                    ArrayList<View> arrayList8 = arrayList6;
                    d1.a(m(), new g(operation2, operation, z10, aVar4));
                    arrayList5.addAll(aVar3.values());
                    if (sharedElementSourceNames.isEmpty()) {
                        view7 = view9;
                    } else {
                        View view11 = aVar3.get(sharedElementSourceNames.get(0));
                        i0Var2.p(u10, view11);
                        view7 = view11;
                    }
                    arrayList3 = arrayList8;
                    arrayList3.addAll(aVar4.values());
                    if (sharedElementTargetNames2.isEmpty() || (view5 = aVar4.get(sharedElementTargetNames2.get(0))) == null) {
                        view4 = view10;
                    } else {
                        d1.a(m(), new h(i0Var2, view5, rect2));
                        view4 = view10;
                        z12 = true;
                    }
                    i0Var2.s(u10, view4, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view4;
                    i0Var = i0Var2;
                    i0Var2.n(u10, null, null, null, null, u10, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    operation3 = operation;
                    hashMap2 = hashMap4;
                    hashMap2.put(operation3, bool);
                    operation4 = operation2;
                    hashMap2.put(operation4, bool);
                    obj3 = u10;
                }
            }
            operation5 = operation3;
            arrayList5 = arrayList4;
            rect2 = rect;
            hashMap3 = hashMap2;
            aVar2 = aVar;
            z11 = z10;
            arrayList6 = arrayList3;
            i0Var2 = i0Var;
            SpecialEffectsController.Operation operation7 = operation4;
            view6 = view3;
            operation6 = operation7;
        }
        View view12 = view7;
        androidx.collection.a aVar5 = aVar2;
        Collection<?> collection = arrayList6;
        SpecialEffectsController.Operation operation8 = operation5;
        Collection<?> collection2 = arrayList5;
        Rect rect3 = rect2;
        i0 i0Var3 = i0Var2;
        HashMap hashMap5 = hashMap3;
        View view13 = view6;
        SpecialEffectsController.Operation operation9 = operation6;
        View view14 = view13;
        ArrayList arrayList9 = new ArrayList();
        Object obj4 = null;
        Object obj5 = null;
        for (m mVar3 : list) {
            if (mVar3.d()) {
                hashMap5.put(mVar3.b(), Boolean.FALSE);
                mVar3.a();
            } else {
                Object f10 = i0Var3.f(mVar3.h());
                SpecialEffectsController.Operation b10 = mVar3.b();
                boolean z13 = obj3 != null && (b10 == operation8 || b10 == operation9);
                if (f10 == null) {
                    if (!z13) {
                        hashMap5.put(b10, Boolean.FALSE);
                        mVar3.a();
                    }
                    arrayList2 = collection;
                    str3 = str;
                    arrayList = collection2;
                    view = view14;
                    k10 = obj4;
                    hashMap = hashMap5;
                    view2 = view12;
                } else {
                    str3 = str;
                    ArrayList<View> arrayList10 = new ArrayList<>();
                    Object obj6 = obj4;
                    t(arrayList10, b10.f().mView);
                    if (z13) {
                        if (b10 == operation8) {
                            arrayList10.removeAll(collection2);
                        } else {
                            arrayList10.removeAll(collection);
                        }
                    }
                    if (arrayList10.isEmpty()) {
                        i0Var3.a(f10, view14);
                        arrayList2 = collection;
                        arrayList = collection2;
                        view = view14;
                        obj2 = obj5;
                        hashMap = hashMap5;
                        obj = obj6;
                    } else {
                        i0Var3.b(f10, arrayList10);
                        view = view14;
                        obj = obj6;
                        arrayList = collection2;
                        obj2 = obj5;
                        arrayList2 = collection;
                        hashMap = hashMap5;
                        i0Var3.n(f10, f10, arrayList10, null, null, null, null);
                        if (b10.e() == SpecialEffectsController.Operation.State.GONE) {
                            list2.remove(b10);
                            ArrayList<View> arrayList11 = new ArrayList<>(arrayList10);
                            arrayList11.remove(b10.f().mView);
                            i0Var3.m(f10, b10.f().mView, arrayList11);
                            d1.a(m(), new i(arrayList10));
                        }
                    }
                    if (b10.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList9.addAll(arrayList10);
                        if (z12) {
                            i0Var3.o(f10, rect3);
                        }
                        view2 = view12;
                    } else {
                        view2 = view12;
                        i0Var3.p(f10, view2);
                    }
                    hashMap.put(b10, Boolean.TRUE);
                    if (mVar3.j()) {
                        obj5 = i0Var3.k(obj2, f10, null);
                        k10 = obj;
                    } else {
                        k10 = i0Var3.k(obj, f10, null);
                        obj5 = obj2;
                    }
                }
                operation9 = operation2;
                hashMap5 = hashMap;
                obj4 = k10;
                view12 = view2;
                str = str3;
                view14 = view;
                collection2 = arrayList;
                collection = arrayList2;
            }
        }
        ArrayList<View> arrayList12 = collection;
        String str4 = str;
        ArrayList<View> arrayList13 = collection2;
        HashMap hashMap6 = hashMap5;
        Object j10 = i0Var3.j(obj5, obj4, obj3);
        if (j10 == null) {
            return hashMap6;
        }
        for (m mVar4 : list) {
            if (!mVar4.d()) {
                Object h10 = mVar4.h();
                SpecialEffectsController.Operation b11 = mVar4.b();
                HashMap hashMap7 = hashMap6;
                boolean z14 = obj3 != null && (b11 == operation8 || b11 == operation2);
                if (h10 == null && !z14) {
                    str2 = str4;
                } else if (!g1.T(m())) {
                    if (w.K0(2)) {
                        str2 = str4;
                        Log.v(str2, "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + b11);
                    } else {
                        str2 = str4;
                    }
                    mVar4.a();
                } else {
                    str2 = str4;
                    i0Var3.q(mVar4.b().f(), j10, mVar4.c(), new j(mVar4, b11));
                }
                hashMap6 = hashMap7;
                str4 = str2;
            }
        }
        HashMap hashMap8 = hashMap6;
        String str5 = str4;
        if (g1.T(m())) {
            g0.d(arrayList9, 4);
            ArrayList<String> l10 = i0Var3.l(arrayList12);
            if (w.K0(2)) {
                Log.v(str5, ">>>>> Beginning transition <<<<<");
                Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
                Iterator<View> it7 = arrayList13.iterator();
                while (it7.hasNext()) {
                    View next2 = it7.next();
                    Log.v(str5, "View: " + next2 + " Name: " + g1.K(next2));
                }
                Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
                Iterator<View> it8 = arrayList12.iterator();
                while (it8.hasNext()) {
                    View next3 = it8.next();
                    Log.v(str5, "View: " + next3 + " Name: " + g1.K(next3));
                }
            }
            i0Var3.c(m(), j10);
            i0Var3.r(m(), arrayList13, arrayList12, l10, aVar5);
            g0.d(arrayList9, 0);
            i0Var3.t(obj3, arrayList13, arrayList12);
            return hashMap8;
        }
        return hashMap8;
    }

    private void y(List<SpecialEffectsController.Operation> list) {
        Fragment f10 = list.get(list.size() - 1).f();
        for (SpecialEffectsController.Operation operation : list) {
            operation.f().mAnimationInfo.f5331c = f10.mAnimationInfo.f5331c;
            operation.f().mAnimationInfo.f5332d = f10.mAnimationInfo.f5332d;
            operation.f().mAnimationInfo.f5333e = f10.mAnimationInfo.f5333e;
            operation.f().mAnimationInfo.f5334f = f10.mAnimationInfo.f5334f;
        }
    }

    @Override // androidx.fragment.app.SpecialEffectsController
    void f(List<SpecialEffectsController.Operation> list, boolean z10) {
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        for (SpecialEffectsController.Operation operation3 : list) {
            SpecialEffectsController.Operation.State from = SpecialEffectsController.Operation.State.from(operation3.f().mView);
            int i10 = a.f5416a[operation3.e().ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                if (i10 == 4 && from != SpecialEffectsController.Operation.State.VISIBLE) {
                    operation2 = operation3;
                }
            } else if (from == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                operation = operation3;
            }
        }
        if (w.K0(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation + " to " + operation2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<SpecialEffectsController.Operation> arrayList3 = new ArrayList(list);
        y(list);
        for (SpecialEffectsController.Operation operation4 : list) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            operation4.j(eVar);
            arrayList.add(new k(operation4, eVar, z10));
            androidx.core.os.e eVar2 = new androidx.core.os.e();
            operation4.j(eVar2);
            boolean z11 = false;
            if (z10) {
                if (operation4 != operation) {
                    arrayList2.add(new m(operation4, eVar2, z10, z11));
                    operation4.a(new b(arrayList3, operation4));
                }
                z11 = true;
                arrayList2.add(new m(operation4, eVar2, z10, z11));
                operation4.a(new b(arrayList3, operation4));
            } else {
                if (operation4 != operation2) {
                    arrayList2.add(new m(operation4, eVar2, z10, z11));
                    operation4.a(new b(arrayList3, operation4));
                }
                z11 = true;
                arrayList2.add(new m(operation4, eVar2, z10, z11));
                operation4.a(new b(arrayList3, operation4));
            }
        }
        Map<SpecialEffectsController.Operation, Boolean> x10 = x(arrayList2, arrayList3, z10, operation, operation2);
        w(arrayList, arrayList3, x10.containsValue(Boolean.TRUE), x10);
        for (SpecialEffectsController.Operation operation5 : arrayList3) {
            s(operation5);
        }
        arrayList3.clear();
        if (w.K0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + operation + " to " + operation2);
        }
    }

    void s(SpecialEffectsController.Operation operation) {
        operation.e().applyState(operation.f().mView);
    }

    void t(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (u2.a(viewGroup)) {
                if (!arrayList.contains(view)) {
                    arrayList.add(viewGroup);
                    return;
                }
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    t(arrayList, childAt);
                }
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    void u(Map<String, View> map, View view) {
        String K = g1.K(view);
        if (K != null) {
            map.put(K, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(androidx.collection.a<String, View> aVar, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it2 = aVar.entrySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(g1.K(it2.next().getValue()))) {
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5429a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f5430b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5431c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f5432d;

        /* compiled from: DefaultSpecialEffectsController.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f5430b.endViewTransition(eVar.f5431c);
                e.this.f5432d.a();
            }
        }

        e(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, k kVar) {
            this.f5429a = operation;
            this.f5430b = viewGroup;
            this.f5431c = view;
            this.f5432d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f5430b.post(new a());
            if (w.K0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f5429a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f5429a + " has reached onAnimationStart.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
