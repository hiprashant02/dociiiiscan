package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.e;
import androidx.core.view.g1;
import androidx.fragment.R$id;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f5358a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<Operation> f5359b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<Operation> f5360c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    boolean f5361d = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f5362e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f5371a;

        a(d dVar) {
            this.f5371a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SpecialEffectsController.this.f5359b.contains(this.f5371a)) {
                this.f5371a.e().applyState(this.f5371a.f().mView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f5373a;

        b(d dVar) {
            this.f5373a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpecialEffectsController.this.f5359b.remove(this.f5373a);
            SpecialEffectsController.this.f5360c.remove(this.f5373a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5375a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f5376b;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            f5376b = iArr;
            try {
                iArr[Operation.LifecycleImpact.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5376b[Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5376b[Operation.LifecycleImpact.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Operation.State.values().length];
            f5375a = iArr2;
            try {
                iArr2[Operation.State.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5375a[Operation.State.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5375a[Operation.State.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5375a[Operation.State.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends Operation {

        /* renamed from: h  reason: collision with root package name */
        private final d0 f5377h;

        d(Operation.State state, Operation.LifecycleImpact lifecycleImpact, d0 d0Var, androidx.core.os.e eVar) {
            super(state, lifecycleImpact, d0Var.k(), eVar);
            this.f5377h = d0Var;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void c() {
            super.c();
            this.f5377h.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        void l() {
            if (g() == Operation.LifecycleImpact.ADDING) {
                Fragment k10 = this.f5377h.k();
                View findFocus = k10.mView.findFocus();
                if (findFocus != null) {
                    k10.setFocusedView(findFocus);
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k10);
                    }
                }
                View requireView = f().requireView();
                if (requireView.getParent() == null) {
                    this.f5377h.b();
                    requireView.setAlpha(0.0f);
                }
                if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                    requireView.setVisibility(4);
                }
                requireView.setAlpha(k10.getPostOnViewCreatedAlpha());
            } else if (g() == Operation.LifecycleImpact.REMOVING) {
                Fragment k11 = this.f5377h.k();
                View requireView2 = k11.requireView();
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + k11);
                }
                requireView2.clearFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SpecialEffectsController(ViewGroup viewGroup) {
        this.f5358a = viewGroup;
    }

    private void a(Operation.State state, Operation.LifecycleImpact lifecycleImpact, d0 d0Var) {
        synchronized (this.f5359b) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            Operation h10 = h(d0Var.k());
            if (h10 != null) {
                h10.k(state, lifecycleImpact);
                return;
            }
            d dVar = new d(state, lifecycleImpact, d0Var, eVar);
            this.f5359b.add(dVar);
            dVar.a(new a(dVar));
            dVar.a(new b(dVar));
        }
    }

    private Operation h(Fragment fragment) {
        Iterator<Operation> it2 = this.f5359b.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    private Operation i(Fragment fragment) {
        Iterator<Operation> it2 = this.f5360c.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpecialEffectsController n(ViewGroup viewGroup, w wVar) {
        return o(viewGroup, wVar.C0());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpecialEffectsController o(ViewGroup viewGroup, l0 l0Var) {
        int i10 = R$id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i10);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController a10 = l0Var.a(viewGroup);
        viewGroup.setTag(i10, a10);
        return a10;
    }

    private void q() {
        Iterator<Operation> it2 = this.f5359b.iterator();
        while (it2.hasNext()) {
            Operation next = it2.next();
            if (next.g() == Operation.LifecycleImpact.ADDING) {
                next.k(Operation.State.from(next.f().requireView().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Operation.State state, d0 d0Var) {
        if (w.K0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + d0Var.k());
        }
        a(state, Operation.LifecycleImpact.ADDING, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(d0 d0Var) {
        if (w.K0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + d0Var.k());
        }
        a(Operation.State.GONE, Operation.LifecycleImpact.NONE, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(d0 d0Var) {
        if (w.K0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + d0Var.k());
        }
        a(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(d0 d0Var) {
        if (w.K0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + d0Var.k());
        }
        a(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, d0Var);
    }

    abstract void f(List<Operation> list, boolean z10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        if (this.f5362e) {
            return;
        }
        if (!g1.S(this.f5358a)) {
            j();
            this.f5361d = false;
            return;
        }
        synchronized (this.f5359b) {
            if (!this.f5359b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f5360c);
                this.f5360c.clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Operation operation = (Operation) it2.next();
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation);
                    }
                    operation.b();
                    if (!operation.i()) {
                        this.f5360c.add(operation);
                    }
                }
                q();
                ArrayList arrayList2 = new ArrayList(this.f5359b);
                this.f5359b.clear();
                this.f5360c.addAll(arrayList2);
                if (w.K0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ((Operation) it3.next()).l();
                }
                f(arrayList2, this.f5361d);
                this.f5361d = false;
                if (w.K0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        String str;
        String str2;
        if (w.K0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean S = g1.S(this.f5358a);
        synchronized (this.f5359b) {
            q();
            Iterator<Operation> it2 = this.f5359b.iterator();
            while (it2.hasNext()) {
                it2.next().l();
            }
            Iterator it3 = new ArrayList(this.f5360c).iterator();
            while (it3.hasNext()) {
                Operation operation = (Operation) it3.next();
                if (w.K0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (S) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f5358a + " is not attached to window. ";
                    }
                    sb2.append(str2);
                    sb2.append("Cancelling running operation ");
                    sb2.append(operation);
                    Log.v("FragmentManager", sb2.toString());
                }
                operation.b();
            }
            Iterator it4 = new ArrayList(this.f5359b).iterator();
            while (it4.hasNext()) {
                Operation operation2 = (Operation) it4.next();
                if (w.K0(2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("SpecialEffectsController: ");
                    if (S) {
                        str = "";
                    } else {
                        str = "Container " + this.f5358a + " is not attached to window. ";
                    }
                    sb3.append(str);
                    sb3.append("Cancelling pending operation ");
                    sb3.append(operation2);
                    Log.v("FragmentManager", sb3.toString());
                }
                operation2.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        if (this.f5362e) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f5362e = false;
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Operation.LifecycleImpact l(d0 d0Var) {
        Operation.LifecycleImpact lifecycleImpact;
        Operation h10 = h(d0Var.k());
        if (h10 != null) {
            lifecycleImpact = h10.g();
        } else {
            lifecycleImpact = null;
        }
        Operation i10 = i(d0Var.k());
        if (i10 != null && (lifecycleImpact == null || lifecycleImpact == Operation.LifecycleImpact.NONE)) {
            return i10.g();
        }
        return lifecycleImpact;
    }

    public ViewGroup m() {
        return this.f5358a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        synchronized (this.f5359b) {
            q();
            this.f5362e = false;
            int size = this.f5359b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Operation operation = this.f5359b.get(size);
                Operation.State from = Operation.State.from(operation.f().mView);
                Operation.State e10 = operation.e();
                Operation.State state = Operation.State.VISIBLE;
                if (e10 == state && from != state) {
                    this.f5362e = operation.f().isPostponed();
                    break;
                }
                size--;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(boolean z10) {
        this.f5361d = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Operation {

        /* renamed from: a  reason: collision with root package name */
        private State f5363a;

        /* renamed from: b  reason: collision with root package name */
        private LifecycleImpact f5364b;

        /* renamed from: c  reason: collision with root package name */
        private final Fragment f5365c;

        /* renamed from: d  reason: collision with root package name */
        private final List<Runnable> f5366d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private final HashSet<androidx.core.os.e> f5367e = new HashSet<>();

        /* renamed from: f  reason: collision with root package name */
        private boolean f5368f = false;

        /* renamed from: g  reason: collision with root package name */
        private boolean f5369g = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        /* loaded from: classes.dex */
        class a implements e.b {
            a() {
            }

            @Override // androidx.core.os.e.b
            public void onCancel() {
                Operation.this.b();
            }
        }

        Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment, androidx.core.os.e eVar) {
            this.f5363a = state;
            this.f5364b = lifecycleImpact;
            this.f5365c = fragment;
            eVar.c(new a());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final void a(Runnable runnable) {
            this.f5366d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f5368f = true;
            if (this.f5367e.isEmpty()) {
                c();
                return;
            }
            Iterator it2 = new ArrayList(this.f5367e).iterator();
            while (it2.hasNext()) {
                ((androidx.core.os.e) it2.next()).a();
            }
        }

        public void c() {
            if (this.f5369g) {
                return;
            }
            if (w.K0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f5369g = true;
            for (Runnable runnable : this.f5366d) {
                runnable.run();
            }
        }

        public final void d(androidx.core.os.e eVar) {
            if (this.f5367e.remove(eVar) && this.f5367e.isEmpty()) {
                c();
            }
        }

        public State e() {
            return this.f5363a;
        }

        public final Fragment f() {
            return this.f5365c;
        }

        LifecycleImpact g() {
            return this.f5364b;
        }

        final boolean h() {
            return this.f5368f;
        }

        final boolean i() {
            return this.f5369g;
        }

        public final void j(androidx.core.os.e eVar) {
            l();
            this.f5367e.add(eVar);
        }

        final void k(State state, LifecycleImpact lifecycleImpact) {
            int i10 = c.f5376b[lifecycleImpact.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && this.f5363a != State.REMOVED) {
                        if (w.K0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5365c + " mFinalState = " + this.f5363a + " -> " + state + ". ");
                        }
                        this.f5363a = state;
                        return;
                    }
                    return;
                }
                if (w.K0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5365c + " mFinalState = " + this.f5363a + " -> REMOVED. mLifecycleImpact  = " + this.f5364b + " to REMOVING.");
                }
                this.f5363a = State.REMOVED;
                this.f5364b = LifecycleImpact.REMOVING;
            } else if (this.f5363a == State.REMOVED) {
                if (w.K0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5365c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f5364b + " to ADDING.");
                }
                this.f5363a = State.VISIBLE;
                this.f5364b = LifecycleImpact.ADDING;
            }
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f5363a + "} {mLifecycleImpact = " + this.f5364b + "} {mFragment = " + this.f5365c + "}";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* JADX INFO: Access modifiers changed from: package-private */
            public static State from(View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return from(view.getVisibility());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public void applyState(View view) {
                int i10 = c.f5375a[ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                if (w.K0(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                                }
                                view.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        if (w.K0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                        }
                        view.setVisibility(8);
                        return;
                    }
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                    }
                    viewGroup.removeView(view);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static State from(int i10) {
                if (i10 != 0) {
                    if (i10 != 4) {
                        if (i10 == 8) {
                            return GONE;
                        }
                        throw new IllegalArgumentException("Unknown visibility " + i10);
                    }
                    return INVISIBLE;
                }
                return VISIBLE;
            }
        }

        void l() {
        }
    }
}
