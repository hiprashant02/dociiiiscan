package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.e;
import androidx.core.app.a1;
import androidx.core.view.t0;
import androidx.fragment.R$id;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import t1.b;
/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
public abstract class w {
    private static boolean S = false;
    private androidx.activity.result.c<Intent> D;
    private androidx.activity.result.c<androidx.activity.result.e> E;
    private androidx.activity.result.c<String[]> F;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList<androidx.fragment.app.a> M;
    private ArrayList<Boolean> N;
    private ArrayList<Fragment> O;
    private z P;
    private FragmentStrictMode.b Q;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5584b;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f5586d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<Fragment> f5587e;

    /* renamed from: g  reason: collision with root package name */
    private OnBackPressedDispatcher f5589g;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<m> f5595m;

    /* renamed from: v  reason: collision with root package name */
    private androidx.fragment.app.o<?> f5604v;

    /* renamed from: w  reason: collision with root package name */
    private androidx.fragment.app.l f5605w;

    /* renamed from: x  reason: collision with root package name */
    private Fragment f5606x;

    /* renamed from: y  reason: collision with root package name */
    Fragment f5607y;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<n> f5583a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final e0 f5585c = new e0();

    /* renamed from: f  reason: collision with root package name */
    private final p f5588f = new p(this);

    /* renamed from: h  reason: collision with root package name */
    private final androidx.activity.h f5590h = new b(false);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f5591i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, androidx.fragment.app.c> f5592j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, Bundle> f5593k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, Object> f5594l = Collections.synchronizedMap(new HashMap());

    /* renamed from: n  reason: collision with root package name */
    private final q f5596n = new q(this);

    /* renamed from: o  reason: collision with root package name */
    private final CopyOnWriteArrayList<a0> f5597o = new CopyOnWriteArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private final androidx.core.util.a<Configuration> f5598p = new androidx.core.util.a() { // from class: androidx.fragment.app.r
        @Override // androidx.core.util.a
        public final void accept(Object obj) {
            w.this.T0((Configuration) obj);
        }
    };

    /* renamed from: q  reason: collision with root package name */
    private final androidx.core.util.a<Integer> f5599q = new androidx.core.util.a() { // from class: androidx.fragment.app.s
        @Override // androidx.core.util.a
        public final void accept(Object obj) {
            w.this.U0((Integer) obj);
        }
    };

    /* renamed from: r  reason: collision with root package name */
    private final androidx.core.util.a<androidx.core.app.i> f5600r = new androidx.core.util.a() { // from class: androidx.fragment.app.t
        @Override // androidx.core.util.a
        public final void accept(Object obj) {
            w.this.V0((androidx.core.app.i) obj);
        }
    };

    /* renamed from: s  reason: collision with root package name */
    private final androidx.core.util.a<a1> f5601s = new androidx.core.util.a() { // from class: androidx.fragment.app.u
        @Override // androidx.core.util.a
        public final void accept(Object obj) {
            w.this.W0((a1) obj);
        }
    };

    /* renamed from: t  reason: collision with root package name */
    private final t0 f5602t = new c();

    /* renamed from: u  reason: collision with root package name */
    int f5603u = -1;

    /* renamed from: z  reason: collision with root package name */
    private androidx.fragment.app.n f5608z = null;
    private androidx.fragment.app.n A = new d();
    private l0 B = null;
    private l0 C = new e();
    ArrayDeque<l> G = new ArrayDeque<>();
    private Runnable R = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class a implements androidx.activity.result.b<Map<String, Boolean>> {
        a() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b */
        public void a(Map<String, Boolean> map) {
            int i10;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((Boolean) arrayList.get(i11)).booleanValue()) {
                    i10 = 0;
                } else {
                    i10 = -1;
                }
                iArr[i11] = i10;
            }
            l pollFirst = w.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = pollFirst.f5619a;
            int i12 = pollFirst.f5620b;
            Fragment i13 = w.this.f5585c.i(str);
            if (i13 == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            i13.onRequestPermissionsResult(i12, strArr, iArr);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    class b extends androidx.activity.h {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.h
        public void handleOnBackPressed() {
            w.this.G0();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    class c implements t0 {
        c() {
        }

        @Override // androidx.core.view.t0
        public void a(Menu menu) {
            w.this.M(menu);
        }

        @Override // androidx.core.view.t0
        public void b(Menu menu) {
            w.this.Q(menu);
        }

        @Override // androidx.core.view.t0
        public boolean c(MenuItem menuItem) {
            return w.this.L(menuItem);
        }

        @Override // androidx.core.view.t0
        public void d(Menu menu, MenuInflater menuInflater) {
            w.this.E(menu, menuInflater);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    class d extends androidx.fragment.app.n {
        d() {
        }

        @Override // androidx.fragment.app.n
        public Fragment a(ClassLoader classLoader, String str) {
            return w.this.x0().b(w.this.x0().f(), str, null);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    class e implements l0 {
        e() {
        }

        @Override // androidx.fragment.app.l0
        public SpecialEffectsController a(ViewGroup viewGroup) {
            return new androidx.fragment.app.d(viewGroup);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.c0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class g implements a0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f5615a;

        g(Fragment fragment) {
            this.f5615a = fragment;
        }

        @Override // androidx.fragment.app.a0
        public void a(w wVar, Fragment fragment) {
            this.f5615a.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class h implements androidx.activity.result.b<androidx.activity.result.a> {
        h() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            l pollFirst = w.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollFirst.f5619a;
            int i10 = pollFirst.f5620b;
            Fragment i11 = w.this.f5585c.i(str);
            if (i11 == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, aVar.e(), aVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class i implements androidx.activity.result.b<androidx.activity.result.a> {
        i() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            l pollFirst = w.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f5619a;
            int i10 = pollFirst.f5620b;
            Fragment i11 = w.this.f5585c.i(str);
            if (i11 == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, aVar.e(), aVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class j extends f.a<androidx.activity.result.e, androidx.activity.result.a> {
        j() {
        }

        @Override // f.a
        /* renamed from: d */
        public Intent a(Context context, androidx.activity.result.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a10 = eVar.a();
            if (a10 != null && (bundleExtra = a10.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a10.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a10.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.b(eVar.g()).b(null).c(eVar.f(), eVar.e()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (w.K0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // f.a
        /* renamed from: e */
        public androidx.activity.result.a c(int i10, Intent intent) {
            return new androidx.activity.result.a(i10, intent);
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface m {
        void onBackStackChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface n {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public class o implements n {

        /* renamed from: a  reason: collision with root package name */
        final String f5621a;

        /* renamed from: b  reason: collision with root package name */
        final int f5622b;

        /* renamed from: c  reason: collision with root package name */
        final int f5623c;

        o(String str, int i10, int i11) {
            this.f5621a = str;
            this.f5622b = i10;
            this.f5623c = i11;
        }

        @Override // androidx.fragment.app.w.n
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = w.this.f5607y;
            if (fragment != null && this.f5622b < 0 && this.f5621a == null && fragment.getChildFragmentManager().f1()) {
                return false;
            }
            return w.this.i1(arrayList, arrayList2, this.f5621a, this.f5622b, this.f5623c);
        }
    }

    private void A1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new k0("FragmentManager"));
        androidx.fragment.app.o<?> oVar = this.f5604v;
        if (oVar != null) {
            try {
                oVar.h("  ", null, printWriter, new String[0]);
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
            }
        } else {
            try {
                Y("  ", null, printWriter, new String[0]);
            } catch (Exception e11) {
                Log.e("FragmentManager", "Failed dumping state", e11);
            }
        }
        throw runtimeException;
    }

    private void C1() {
        synchronized (this.f5583a) {
            boolean z10 = true;
            if (!this.f5583a.isEmpty()) {
                this.f5590h.setEnabled(true);
            } else {
                this.f5590h.setEnabled((q0() <= 0 || !P0(this.f5606x)) ? false : false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Fragment E0(View view) {
        Object tag = view.getTag(R$id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean K0(int i10) {
        if (!S && !Log.isLoggable("FragmentManager", i10)) {
            return false;
        }
        return true;
    }

    private boolean L0(Fragment fragment) {
        if ((fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.r()) {
            return true;
        }
        return false;
    }

    private boolean M0() {
        Fragment fragment = this.f5606x;
        if (fragment == null) {
            return true;
        }
        if (fragment.isAdded() && this.f5606x.getParentFragmentManager().M0()) {
            return true;
        }
        return false;
    }

    private void N(Fragment fragment) {
        if (fragment != null && fragment.equals(h0(fragment.mWho))) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(Configuration configuration) {
        if (M0()) {
            B(configuration, false);
        }
    }

    private void U(int i10) {
        try {
            this.f5584b = true;
            this.f5585c.d(i10);
            a1(i10, false);
            for (SpecialEffectsController specialEffectsController : v()) {
                specialEffectsController.j();
            }
            this.f5584b = false;
            c0(true);
        } catch (Throwable th2) {
            this.f5584b = false;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(Integer num) {
        if (M0() && num.intValue() == 80) {
            H(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(androidx.core.app.i iVar) {
        if (M0()) {
            I(iVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(a1 a1Var) {
        if (M0()) {
            P(a1Var.a(), false);
        }
    }

    private void X() {
        if (this.L) {
            this.L = false;
            z1();
        }
    }

    private void Z() {
        for (SpecialEffectsController specialEffectsController : v()) {
            specialEffectsController.j();
        }
    }

    private void b0(boolean z10) {
        if (!this.f5584b) {
            if (this.f5604v == null) {
                if (this.K) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (Looper.myLooper() == this.f5604v.g().getLooper()) {
                if (!z10) {
                    s();
                }
                if (this.M == null) {
                    this.M = new ArrayList<>();
                    this.N = new ArrayList<>();
                    return;
                }
                return;
            } else {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    private static void e0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                aVar.z(-1);
                aVar.E();
            } else {
                aVar.z(1);
                aVar.D();
            }
            i10++;
        }
    }

    private void f0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f5498r;
        ArrayList<Fragment> arrayList3 = this.O;
        if (arrayList3 == null) {
            this.O = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.O.addAll(this.f5585c.o());
        Fragment B0 = B0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.a aVar = arrayList.get(i12);
            if (!arrayList2.get(i12).booleanValue()) {
                B0 = aVar.F(this.O, B0);
            } else {
                B0 = aVar.I(this.O, B0);
            }
            if (!z11 && !aVar.f5489i) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        this.O.clear();
        if (!z10 && this.f5603u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<f0.a> it2 = arrayList.get(i13).f5483c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = it2.next().f5501b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f5585c.r(x(fragment));
                    }
                }
            }
        }
        e0(arrayList, arrayList2, i10, i11);
        boolean booleanValue = arrayList2.get(i11 - 1).booleanValue();
        for (int i14 = i10; i14 < i11; i14++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i14);
            if (booleanValue) {
                for (int size = aVar2.f5483c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.f5483c.get(size).f5501b;
                    if (fragment2 != null) {
                        x(fragment2).m();
                    }
                }
            } else {
                Iterator<f0.a> it3 = aVar2.f5483c.iterator();
                while (it3.hasNext()) {
                    Fragment fragment3 = it3.next().f5501b;
                    if (fragment3 != null) {
                        x(fragment3).m();
                    }
                }
            }
        }
        a1(this.f5603u, true);
        for (SpecialEffectsController specialEffectsController : w(arrayList, i10, i11)) {
            specialEffectsController.r(booleanValue);
            specialEffectsController.p();
            specialEffectsController.g();
        }
        while (i10 < i11) {
            androidx.fragment.app.a aVar3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && aVar3.f5380v >= 0) {
                aVar3.f5380v = -1;
            }
            aVar3.H();
            i10++;
        }
        if (z11) {
            o1();
        }
    }

    private boolean h1(String str, int i10, int i11) {
        c0(false);
        b0(true);
        Fragment fragment = this.f5607y;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().f1()) {
            return true;
        }
        boolean i12 = i1(this.M, this.N, str, i10, i11);
        if (i12) {
            this.f5584b = true;
            try {
                m1(this.M, this.N);
            } finally {
                t();
            }
        }
        C1();
        X();
        this.f5585c.b();
        return i12;
    }

    private int i0(String str, int i10, boolean z10) {
        ArrayList<androidx.fragment.app.a> arrayList = this.f5586d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f5586d.size() - 1;
        }
        int size = this.f5586d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = this.f5586d.get(size);
            if ((str != null && str.equals(aVar.G())) || (i10 >= 0 && i10 == aVar.f5380v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (z10) {
            while (size > 0) {
                androidx.fragment.app.a aVar2 = this.f5586d.get(size - 1);
                if ((str != null && str.equals(aVar2.G())) || (i10 >= 0 && i10 == aVar2.f5380v)) {
                    size--;
                } else {
                    return size;
                }
            }
            return size;
        } else if (size == this.f5586d.size() - 1) {
            return -1;
        } else {
            return size + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w m0(View view) {
        androidx.fragment.app.j jVar;
        Fragment n02 = n0(view);
        if (n02 != null) {
            if (n02.isAdded()) {
                return n02.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + n02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof androidx.fragment.app.j) {
                    jVar = (androidx.fragment.app.j) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                jVar = null;
                break;
            }
        }
        if (jVar != null) {
            return jVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    private void m1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == arrayList2.size()) {
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                if (!arrayList.get(i10).f5498r) {
                    if (i11 != i10) {
                        f0(arrayList, arrayList2, i11, i10);
                    }
                    i11 = i10 + 1;
                    if (arrayList2.get(i10).booleanValue()) {
                        while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f5498r) {
                            i11++;
                        }
                    }
                    f0(arrayList, arrayList2, i10, i11);
                    i10 = i11 - 1;
                }
                i10++;
            }
            if (i11 != size) {
                f0(arrayList, arrayList2, i11, size);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error with the back stack records");
    }

    private static Fragment n0(View view) {
        while (view != null) {
            Fragment E0 = E0(view);
            if (E0 != null) {
                return E0;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    private void o0() {
        for (SpecialEffectsController specialEffectsController : v()) {
            specialEffectsController.k();
        }
    }

    private void o1() {
        if (this.f5595m != null) {
            for (int i10 = 0; i10 < this.f5595m.size(); i10++) {
                this.f5595m.get(i10).onBackStackChanged();
            }
        }
    }

    private boolean p0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f5583a) {
            if (this.f5583a.isEmpty()) {
                return false;
            }
            int size = this.f5583a.size();
            boolean z10 = false;
            for (int i10 = 0; i10 < size; i10++) {
                z10 |= this.f5583a.get(i10).a(arrayList, arrayList2);
            }
            this.f5583a.clear();
            this.f5604v.g().removeCallbacks(this.R);
            return z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q1(int i10) {
        int i11 = 4097;
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 != 8194) {
            i11 = 8197;
            if (i10 == 8197) {
                return IronSourceConstants.NT_DESTROY;
            }
            if (i10 == 4099) {
                return 4099;
            }
            if (i10 != 4100) {
                return 0;
            }
        }
        return i11;
    }

    private z r0(Fragment fragment) {
        return this.P.l(fragment);
    }

    private void s() {
        if (!R0()) {
            return;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    private void t() {
        this.f5584b = false;
        this.N.clear();
        this.M.clear();
    }

    private void u() {
        boolean z10;
        androidx.fragment.app.o<?> oVar = this.f5604v;
        if (oVar instanceof androidx.lifecycle.m0) {
            z10 = this.f5585c.p().p();
        } else if (oVar.f() instanceof Activity) {
            z10 = !((Activity) this.f5604v.f()).isChangingConfigurations();
        } else {
            z10 = true;
        }
        if (z10) {
            for (androidx.fragment.app.c cVar : this.f5592j.values()) {
                for (String str : cVar.f5401a) {
                    this.f5585c.p().i(str);
                }
            }
        }
    }

    private ViewGroup u0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f5605w.d()) {
            View c10 = this.f5605w.c(fragment.mContainerId);
            if (c10 instanceof ViewGroup) {
                return (ViewGroup) c10;
            }
        }
        return null;
    }

    private Set<SpecialEffectsController> v() {
        HashSet hashSet = new HashSet();
        for (d0 d0Var : this.f5585c.k()) {
            ViewGroup viewGroup = d0Var.k().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.o(viewGroup, C0()));
            }
        }
        return hashSet;
    }

    private Set<SpecialEffectsController> w(ArrayList<androidx.fragment.app.a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<f0.a> it2 = arrayList.get(i10).f5483c.iterator();
            while (it2.hasNext()) {
                Fragment fragment = it2.next().f5501b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.n(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    private void x1(Fragment fragment) {
        ViewGroup u02 = u0(fragment);
        if (u02 != null && fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() > 0) {
            int i10 = R$id.visible_removing_fragment_view_tag;
            if (u02.getTag(i10) == null) {
                u02.setTag(i10, fragment);
            }
            ((Fragment) u02.getTag(i10)).setPopDirection(fragment.getPopDirection());
        }
    }

    private void z1() {
        for (d0 d0Var : this.f5585c.k()) {
            d1(d0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        this.I = false;
        this.J = false;
        this.P.r(false);
        U(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment A0() {
        return this.f5606x;
    }

    void B(Configuration configuration, boolean z10) {
        if (z10 && (this.f5604v instanceof androidx.core.content.i)) {
            A1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.B(configuration, true);
                }
            }
        }
    }

    public Fragment B0() {
        return this.f5607y;
    }

    public void B1(k kVar) {
        this.f5596n.p(kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C(MenuItem menuItem) {
        if (this.f5603u < 1) {
            return false;
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0 C0() {
        l0 l0Var = this.B;
        if (l0Var != null) {
            return l0Var;
        }
        Fragment fragment = this.f5606x;
        if (fragment != null) {
            return fragment.mFragmentManager.C0();
        }
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D() {
        this.I = false;
        this.J = false;
        this.P.r(false);
        U(1);
    }

    public FragmentStrictMode.b D0() {
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E(Menu menu, MenuInflater menuInflater) {
        if (this.f5603u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null && O0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f5587e != null) {
            for (int i10 = 0; i10 < this.f5587e.size(); i10++) {
                Fragment fragment2 = this.f5587e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f5587e = arrayList;
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        this.K = true;
        c0(true);
        Z();
        u();
        U(-1);
        androidx.fragment.app.o<?> oVar = this.f5604v;
        if (oVar instanceof androidx.core.content.j) {
            ((androidx.core.content.j) oVar).removeOnTrimMemoryListener(this.f5599q);
        }
        androidx.fragment.app.o<?> oVar2 = this.f5604v;
        if (oVar2 instanceof androidx.core.content.i) {
            ((androidx.core.content.i) oVar2).removeOnConfigurationChangedListener(this.f5598p);
        }
        androidx.fragment.app.o<?> oVar3 = this.f5604v;
        if (oVar3 instanceof androidx.core.app.i0) {
            ((androidx.core.app.i0) oVar3).removeOnMultiWindowModeChangedListener(this.f5600r);
        }
        androidx.fragment.app.o<?> oVar4 = this.f5604v;
        if (oVar4 instanceof androidx.core.app.j0) {
            ((androidx.core.app.j0) oVar4).removeOnPictureInPictureModeChangedListener(this.f5601s);
        }
        androidx.fragment.app.o<?> oVar5 = this.f5604v;
        if ((oVar5 instanceof androidx.core.view.b0) && this.f5606x == null) {
            ((androidx.core.view.b0) oVar5).removeMenuProvider(this.f5602t);
        }
        this.f5604v = null;
        this.f5605w = null;
        this.f5606x = null;
        if (this.f5589g != null) {
            this.f5590h.remove();
            this.f5589g = null;
        }
        androidx.activity.result.c<Intent> cVar = this.D;
        if (cVar != null) {
            cVar.c();
            this.E.c();
            this.F.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.l0 F0(Fragment fragment) {
        return this.P.o(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G() {
        U(1);
    }

    void G0() {
        c0(true);
        if (this.f5590h.isEnabled()) {
            f1();
        } else {
            this.f5589g.f();
        }
    }

    void H(boolean z10) {
        if (z10 && (this.f5604v instanceof androidx.core.content.j)) {
            A1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.H(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H0(Fragment fragment) {
        if (K0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            x1(fragment);
        }
    }

    void I(boolean z10, boolean z11) {
        if (z11 && (this.f5604v instanceof androidx.core.app.i0)) {
            A1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.I(z10, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I0(Fragment fragment) {
        if (fragment.mAdded && L0(fragment)) {
            this.H = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(Fragment fragment) {
        Iterator<a0> it2 = this.f5597o.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, fragment);
        }
    }

    public boolean J0() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K() {
        for (Fragment fragment : this.f5585c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.K();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean L(MenuItem menuItem) {
        if (this.f5603u < 1) {
            return false;
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(Menu menu) {
        if (this.f5603u < 1) {
            return;
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean N0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O() {
        U(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void P(boolean z10, boolean z11) {
        if (z11 && (this.f5604v instanceof androidx.core.app.j0)) {
            A1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.P(z10, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean P0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        w wVar = fragment.mFragmentManager;
        if (fragment.equals(wVar.B0()) && P0(wVar.f5606x)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Q(Menu menu) {
        boolean z10 = false;
        if (this.f5603u < 1) {
            return false;
        }
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null && O0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Q0(int i10) {
        if (this.f5603u >= i10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R() {
        C1();
        N(this.f5607y);
    }

    public boolean R0() {
        if (!this.I && !this.J) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S() {
        this.I = false;
        this.J = false;
        this.P.r(false);
        U(7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T() {
        this.I = false;
        this.J = false;
        this.P.r(false);
        U(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V() {
        this.J = true;
        this.P.r(true);
        U(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W() {
        U(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X0(Fragment fragment, String[] strArr, int i10) {
        if (this.F != null) {
            this.G.addLast(new l(fragment.mWho, i10));
            this.F.a(strArr);
            return;
        }
        this.f5604v.k(fragment, strArr, i10);
    }

    public void Y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f5585c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f5587e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f5587e.get(i10).toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f5586d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                androidx.fragment.app.a aVar = this.f5586d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.B(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f5591i.get());
        synchronized (this.f5583a) {
            int size3 = this.f5583a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i12 = 0; i12 < size3; i12++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i12);
                    printWriter.print(": ");
                    printWriter.println(this.f5583a.get(i12));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5604v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5605w);
        if (this.f5606x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5606x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5603u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.D != null) {
            this.G.addLast(new l(fragment.mWho, i10));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.D.a(intent);
            return;
        }
        this.f5604v.m(fragment, intent, i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        Intent intent2;
        if (this.E != null) {
            if (bundle != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                } else {
                    intent2 = intent;
                }
                if (K0(2)) {
                    Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                }
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            } else {
                intent2 = intent;
            }
            androidx.activity.result.e a10 = new e.b(intentSender).b(intent2).c(i12, i11).a();
            this.G.addLast(new l(fragment.mWho, i10));
            if (K0(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
            }
            this.E.a(a10);
            return;
        }
        this.f5604v.n(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(n nVar, boolean z10) {
        if (!z10) {
            if (this.f5604v == null) {
                if (this.K) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            s();
        }
        synchronized (this.f5583a) {
            if (this.f5604v == null) {
                if (z10) {
                    return;
                }
                throw new IllegalStateException("Activity has been destroyed");
            }
            this.f5583a.add(nVar);
            t1();
        }
    }

    void a1(int i10, boolean z10) {
        androidx.fragment.app.o<?> oVar;
        if (this.f5604v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (!z10 && i10 == this.f5603u) {
            return;
        }
        this.f5603u = i10;
        this.f5585c.t();
        z1();
        if (this.H && (oVar = this.f5604v) != null && this.f5603u == 7) {
            oVar.o();
            this.H = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b1() {
        if (this.f5604v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.r(false);
        for (Fragment fragment : this.f5585c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c0(boolean z10) {
        b0(z10);
        boolean z11 = false;
        while (p0(this.M, this.N)) {
            z11 = true;
            this.f5584b = true;
            try {
                m1(this.M, this.N);
            } finally {
                t();
            }
        }
        C1();
        X();
        this.f5585c.b();
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c1(FragmentContainerView fragmentContainerView) {
        View view;
        for (d0 d0Var : this.f5585c.k()) {
            Fragment k10 = d0Var.k();
            if (k10.mContainerId == fragmentContainerView.getId() && (view = k10.mView) != null && view.getParent() == null) {
                k10.mContainer = fragmentContainerView;
                d0Var.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(n nVar, boolean z10) {
        if (z10 && (this.f5604v == null || this.K)) {
            return;
        }
        b0(z10);
        if (nVar.a(this.M, this.N)) {
            this.f5584b = true;
            try {
                m1(this.M, this.N);
            } finally {
                t();
            }
        }
        C1();
        X();
        this.f5585c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d1(d0 d0Var) {
        Fragment k10 = d0Var.k();
        if (k10.mDeferStart) {
            if (this.f5584b) {
                this.L = true;
                return;
            }
            k10.mDeferStart = false;
            d0Var.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            a0(new o(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean f1() {
        return h1(null, -1, 0);
    }

    public boolean g0() {
        boolean c02 = c0(true);
        o0();
        return c02;
    }

    public boolean g1(int i10, int i11) {
        if (i10 >= 0) {
            return h1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h0(String str) {
        return this.f5585c.f(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(androidx.fragment.app.a aVar) {
        if (this.f5586d == null) {
            this.f5586d = new ArrayList<>();
        }
        this.f5586d.add(aVar);
    }

    boolean i1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        boolean z10;
        if ((i11 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i02 = i0(str, i10, z10);
        if (i02 < 0) {
            return false;
        }
        for (int size = this.f5586d.size() - 1; size >= i02; size--) {
            arrayList.add(this.f5586d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0 j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.f(fragment, str);
        }
        if (K0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        d0 x10 = x(fragment);
        fragment.mFragmentManager = this;
        this.f5585c.r(x10);
        if (!fragment.mDetached) {
            this.f5585c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (L0(fragment)) {
                this.H = true;
            }
        }
        return x10;
    }

    public Fragment j0(int i10) {
        return this.f5585c.g(i10);
    }

    public void j1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            A1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    public void k(a0 a0Var) {
        this.f5597o.add(a0Var);
    }

    public Fragment k0(String str) {
        return this.f5585c.h(str);
    }

    public void k1(k kVar, boolean z10) {
        this.f5596n.o(kVar, z10);
    }

    public void l(m mVar) {
        if (this.f5595m == null) {
            this.f5595m = new ArrayList<>();
        }
        this.f5595m.add(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment l0(String str) {
        return this.f5585c.i(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l1(Fragment fragment) {
        if (K0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z10 = !fragment.isInBackStack();
        if (!fragment.mDetached || z10) {
            this.f5585c.u(fragment);
            if (L0(fragment)) {
                this.H = true;
            }
            fragment.mRemoving = true;
            x1(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment) {
        this.P.g(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f5591i.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n1(Fragment fragment) {
        this.P.q(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(androidx.fragment.app.o<?> oVar, androidx.fragment.app.l lVar, Fragment fragment) {
        String str;
        if (this.f5604v == null) {
            this.f5604v = oVar;
            this.f5605w = lVar;
            this.f5606x = fragment;
            if (fragment != null) {
                k(new g(fragment));
            } else if (oVar instanceof a0) {
                k((a0) oVar);
            }
            if (this.f5606x != null) {
                C1();
            }
            if (oVar instanceof androidx.activity.p) {
                androidx.activity.p pVar = (androidx.activity.p) oVar;
                OnBackPressedDispatcher onBackPressedDispatcher = pVar.getOnBackPressedDispatcher();
                this.f5589g = onBackPressedDispatcher;
                androidx.lifecycle.l lVar2 = pVar;
                if (fragment != null) {
                    lVar2 = fragment;
                }
                onBackPressedDispatcher.b(lVar2, this.f5590h);
            }
            if (fragment != null) {
                this.P = fragment.mFragmentManager.r0(fragment);
            } else if (oVar instanceof androidx.lifecycle.m0) {
                this.P = z.m(((androidx.lifecycle.m0) oVar).getViewModelStore());
            } else {
                this.P = new z(false);
            }
            this.P.r(R0());
            this.f5585c.A(this.P);
            androidx.fragment.app.o<?> oVar2 = this.f5604v;
            if ((oVar2 instanceof t1.d) && fragment == null) {
                t1.b savedStateRegistry = ((t1.d) oVar2).getSavedStateRegistry();
                savedStateRegistry.h("android:support:fragments", new b.c() { // from class: androidx.fragment.app.v
                    @Override // t1.b.c
                    public final Bundle saveState() {
                        Bundle S0;
                        S0 = w.this.S0();
                        return S0;
                    }
                });
                Bundle b10 = savedStateRegistry.b("android:support:fragments");
                if (b10 != null) {
                    p1(b10);
                }
            }
            androidx.fragment.app.o<?> oVar3 = this.f5604v;
            if (oVar3 instanceof androidx.activity.result.d) {
                ActivityResultRegistry activityResultRegistry = ((androidx.activity.result.d) oVar3).getActivityResultRegistry();
                if (fragment != null) {
                    str = fragment.mWho + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                this.D = activityResultRegistry.j(str2 + "StartActivityForResult", new f.e(), new h());
                this.E = activityResultRegistry.j(str2 + "StartIntentSenderForResult", new j(), new i());
                this.F = activityResultRegistry.j(str2 + "RequestPermissions", new f.d(), new a());
            }
            androidx.fragment.app.o<?> oVar4 = this.f5604v;
            if (oVar4 instanceof androidx.core.content.i) {
                ((androidx.core.content.i) oVar4).addOnConfigurationChangedListener(this.f5598p);
            }
            androidx.fragment.app.o<?> oVar5 = this.f5604v;
            if (oVar5 instanceof androidx.core.content.j) {
                ((androidx.core.content.j) oVar5).addOnTrimMemoryListener(this.f5599q);
            }
            androidx.fragment.app.o<?> oVar6 = this.f5604v;
            if (oVar6 instanceof androidx.core.app.i0) {
                ((androidx.core.app.i0) oVar6).addOnMultiWindowModeChangedListener(this.f5600r);
            }
            androidx.fragment.app.o<?> oVar7 = this.f5604v;
            if (oVar7 instanceof androidx.core.app.j0) {
                ((androidx.core.app.j0) oVar7).addOnPictureInPictureModeChangedListener(this.f5601s);
            }
            androidx.fragment.app.o<?> oVar8 = this.f5604v;
            if ((oVar8 instanceof androidx.core.view.b0) && fragment == null) {
                ((androidx.core.view.b0) oVar8).addMenuProvider(this.f5602t);
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(Fragment fragment) {
        if (K0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.f5585c.a(fragment);
                if (K0(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (L0(fragment)) {
                    this.H = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p1(Parcelable parcelable) {
        d0 d0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f5604v.f().getClassLoader());
                this.f5593k.put(str.substring(7), bundle2);
            }
        }
        ArrayList<c0> arrayList = new ArrayList<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f5604v.f().getClassLoader());
                arrayList.add((c0) bundle.getParcelable("state"));
            }
        }
        this.f5585c.x(arrayList);
        y yVar = (y) bundle3.getParcelable("state");
        if (yVar == null) {
            return;
        }
        this.f5585c.v();
        Iterator<String> it2 = yVar.f5625a.iterator();
        while (it2.hasNext()) {
            c0 B = this.f5585c.B(it2.next(), null);
            if (B != null) {
                Fragment k10 = this.P.k(B.f5404b);
                if (k10 != null) {
                    if (K0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + k10);
                    }
                    d0Var = new d0(this.f5596n, this.f5585c, k10, B);
                } else {
                    d0Var = new d0(this.f5596n, this.f5585c, this.f5604v.f().getClassLoader(), v0(), B);
                }
                Fragment k11 = d0Var.k();
                k11.mFragmentManager = this;
                if (K0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + k11.mWho + "): " + k11);
                }
                d0Var.o(this.f5604v.f().getClassLoader());
                this.f5585c.r(d0Var);
                d0Var.u(this.f5603u);
            }
        }
        for (Fragment fragment : this.P.n()) {
            if (!this.f5585c.c(fragment.mWho)) {
                if (K0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + yVar.f5625a);
                }
                this.P.q(fragment);
                fragment.mFragmentManager = this;
                d0 d0Var2 = new d0(this.f5596n, this.f5585c, fragment);
                d0Var2.u(1);
                d0Var2.m();
                fragment.mRemoving = true;
                d0Var2.m();
            }
        }
        this.f5585c.w(yVar.f5626b);
        if (yVar.f5627c != null) {
            this.f5586d = new ArrayList<>(yVar.f5627c.length);
            int i10 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = yVar.f5627c;
                if (i10 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a e10 = bVarArr[i10].e(this);
                if (K0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + e10.f5380v + "): " + e10);
                    PrintWriter printWriter = new PrintWriter(new k0("FragmentManager"));
                    e10.C("  ", printWriter, false);
                    printWriter.close();
                }
                this.f5586d.add(e10);
                i10++;
            }
        } else {
            this.f5586d = null;
        }
        this.f5591i.set(yVar.f5628d);
        String str3 = yVar.f5629e;
        if (str3 != null) {
            Fragment h02 = h0(str3);
            this.f5607y = h02;
            N(h02);
        }
        ArrayList<String> arrayList2 = yVar.f5630f;
        if (arrayList2 != null) {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                this.f5592j.put(arrayList2.get(i11), yVar.f5631g.get(i11));
            }
        }
        this.G = new ArrayDeque<>(yVar.f5632h);
    }

    public f0 q() {
        return new androidx.fragment.app.a(this);
    }

    public int q0() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f5586d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    boolean r() {
        boolean z10 = false;
        for (Fragment fragment : this.f5585c.l()) {
            if (fragment != null) {
                z10 = L0(fragment);
                continue;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r1 */
    public Bundle S0() {
        androidx.fragment.app.b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        o0();
        Z();
        c0(true);
        this.I = true;
        this.P.r(true);
        ArrayList<String> y10 = this.f5585c.y();
        ArrayList<c0> m10 = this.f5585c.m();
        if (m10.isEmpty()) {
            if (K0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
        } else {
            ArrayList<String> z10 = this.f5585c.z();
            ArrayList<androidx.fragment.app.a> arrayList = this.f5586d;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                bVarArr = new androidx.fragment.app.b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bVarArr[i10] = new androidx.fragment.app.b(this.f5586d.get(i10));
                    if (K0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f5586d.get(i10));
                    }
                }
            } else {
                bVarArr = null;
            }
            y yVar = new y();
            yVar.f5625a = y10;
            yVar.f5626b = z10;
            yVar.f5627c = bVarArr;
            yVar.f5628d = this.f5591i.get();
            Fragment fragment = this.f5607y;
            if (fragment != null) {
                yVar.f5629e = fragment.mWho;
            }
            yVar.f5630f.addAll(this.f5592j.keySet());
            yVar.f5631g.addAll(this.f5592j.values());
            yVar.f5632h = new ArrayList<>(this.G);
            bundle.putParcelable("state", yVar);
            for (String str : this.f5593k.keySet()) {
                bundle.putBundle("result_" + str, this.f5593k.get(str));
            }
            Iterator<c0> it2 = m10.iterator();
            while (it2.hasNext()) {
                c0 next = it2.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", next);
                bundle.putBundle("fragment_" + next.f5404b, bundle2);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.fragment.app.l s0() {
        return this.f5605w;
    }

    public Fragment.m s1(Fragment fragment) {
        d0 n10 = this.f5585c.n(fragment.mWho);
        if (n10 == null || !n10.k().equals(fragment)) {
            A1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return n10.r();
    }

    public Fragment t0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment h02 = h0(string);
        if (h02 == null) {
            A1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return h02;
    }

    void t1() {
        synchronized (this.f5583a) {
            boolean z10 = true;
            if (this.f5583a.size() != 1) {
                z10 = false;
            }
            if (z10) {
                this.f5604v.g().removeCallbacks(this.R);
                this.f5604v.g().post(this.R);
                C1();
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f5606x;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f5606x)));
            sb2.append("}");
        } else {
            androidx.fragment.app.o<?> oVar = this.f5604v;
            if (oVar != null) {
                sb2.append(oVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f5604v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u1(Fragment fragment, boolean z10) {
        ViewGroup u02 = u0(fragment);
        if (u02 != null && (u02 instanceof FragmentContainerView)) {
            ((FragmentContainerView) u02).setDrawDisappearingViewsLast(!z10);
        }
    }

    public androidx.fragment.app.n v0() {
        androidx.fragment.app.n nVar = this.f5608z;
        if (nVar != null) {
            return nVar;
        }
        Fragment fragment = this.f5606x;
        if (fragment != null) {
            return fragment.mFragmentManager.v0();
        }
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(h0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public List<Fragment> w0() {
        return this.f5585c.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w1(Fragment fragment) {
        if (fragment != null && (!fragment.equals(h0(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this))) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        Fragment fragment2 = this.f5607y;
        this.f5607y = fragment;
        N(fragment2);
        N(this.f5607y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0 x(Fragment fragment) {
        d0 n10 = this.f5585c.n(fragment.mWho);
        if (n10 != null) {
            return n10;
        }
        d0 d0Var = new d0(this.f5596n, this.f5585c, fragment);
        d0Var.o(this.f5604v.f().getClassLoader());
        d0Var.u(this.f5603u);
        return d0Var;
    }

    public androidx.fragment.app.o<?> x0() {
        return this.f5604v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(Fragment fragment) {
        if (K0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (K0(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.f5585c.u(fragment);
                if (L0(fragment)) {
                    this.H = true;
                }
                x1(fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater.Factory2 y0() {
        return this.f5588f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y1(Fragment fragment) {
        if (K0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        this.I = false;
        this.J = false;
        this.P.r(false);
        U(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q z0() {
        return this.f5596n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f5619a;

        /* renamed from: b  reason: collision with root package name */
        int f5620b;

        /* compiled from: FragmentManager.java */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f5619a = str;
            this.f5620b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f5619a);
            parcel.writeInt(this.f5620b);
        }

        l(Parcel parcel) {
            this.f5619a = parcel.readString();
            this.f5620b = parcel.readInt();
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static abstract class k {
        public abstract void m(w wVar, Fragment fragment, View view, Bundle bundle);

        public void d(w wVar, Fragment fragment) {
        }

        public void e(w wVar, Fragment fragment) {
        }

        public void f(w wVar, Fragment fragment) {
        }

        public void i(w wVar, Fragment fragment) {
        }

        public void k(w wVar, Fragment fragment) {
        }

        public void l(w wVar, Fragment fragment) {
        }

        public void n(w wVar, Fragment fragment) {
        }

        @Deprecated
        public void a(w wVar, Fragment fragment, Bundle bundle) {
        }

        public void b(w wVar, Fragment fragment, Context context) {
        }

        public void c(w wVar, Fragment fragment, Bundle bundle) {
        }

        public void g(w wVar, Fragment fragment, Context context) {
        }

        public void h(w wVar, Fragment fragment, Bundle bundle) {
        }

        public void j(w wVar, Fragment fragment, Bundle bundle) {
        }
    }
}
