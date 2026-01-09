package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentManagerViewModel.java */
/* loaded from: classes.dex */
public final class z extends androidx.lifecycle.i0 {

    /* renamed from: k  reason: collision with root package name */
    private static final j0.b f5633k = new a();

    /* renamed from: g  reason: collision with root package name */
    private final boolean f5637g;

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, Fragment> f5634d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, z> f5635e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.l0> f5636f = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f5638h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5639i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f5640j = false;

    /* compiled from: FragmentManagerViewModel.java */
    /* loaded from: classes.dex */
    class a implements j0.b {
        a() {
        }

        @Override // androidx.lifecycle.j0.b
        public <T extends androidx.lifecycle.i0> T b(Class<T> cls) {
            return new z(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(boolean z10) {
        this.f5637g = z10;
    }

    private void j(String str) {
        z zVar = this.f5635e.get(str);
        if (zVar != null) {
            zVar.e();
            this.f5635e.remove(str);
        }
        androidx.lifecycle.l0 l0Var = this.f5636f.get(str);
        if (l0Var != null) {
            l0Var.a();
            this.f5636f.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z m(androidx.lifecycle.l0 l0Var) {
        return (z) new androidx.lifecycle.j0(l0Var, f5633k).a(z.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.i0
    public void e() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f5638h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        if (this.f5634d.equals(zVar.f5634d) && this.f5635e.equals(zVar.f5635e) && this.f5636f.equals(zVar.f5636f)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment) {
        if (this.f5640j) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.f5634d.containsKey(fragment.mWho)) {
        } else {
            this.f5634d.put(fragment.mWho, fragment);
            if (w.K0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Fragment fragment) {
        if (w.K0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        j(fragment.mWho);
    }

    public int hashCode() {
        return (((this.f5634d.hashCode() * 31) + this.f5635e.hashCode()) * 31) + this.f5636f.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(String str) {
        if (w.K0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        j(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k(String str) {
        return this.f5634d.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z l(Fragment fragment) {
        z zVar = this.f5635e.get(fragment.mWho);
        if (zVar == null) {
            z zVar2 = new z(this.f5637g);
            this.f5635e.put(fragment.mWho, zVar2);
            return zVar2;
        }
        return zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Collection<Fragment> n() {
        return new ArrayList(this.f5634d.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.l0 o(Fragment fragment) {
        androidx.lifecycle.l0 l0Var = this.f5636f.get(fragment.mWho);
        if (l0Var == null) {
            androidx.lifecycle.l0 l0Var2 = new androidx.lifecycle.l0();
            this.f5636f.put(fragment.mWho, l0Var2);
            return l0Var2;
        }
        return l0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f5638h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Fragment fragment) {
        boolean z10;
        if (this.f5640j) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if (this.f5634d.remove(fragment.mWho) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && w.K0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(boolean z10) {
        this.f5640j = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s(Fragment fragment) {
        if (!this.f5634d.containsKey(fragment.mWho)) {
            return true;
        }
        if (this.f5637g) {
            return this.f5638h;
        }
        return !this.f5639i;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it2 = this.f5634d.values().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it3 = this.f5635e.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it4 = this.f5636f.keySet().iterator();
        while (it4.hasNext()) {
            sb2.append(it4.next());
            if (it4.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
