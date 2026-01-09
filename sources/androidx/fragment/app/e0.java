package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentStore.java */
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Fragment> f5476a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, d0> f5477b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, c0> f5478c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private z f5479d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(z zVar) {
        this.f5479d = zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0 B(String str, c0 c0Var) {
        if (c0Var != null) {
            return this.f5478c.put(str, c0Var);
        }
        return this.f5478c.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment) {
        if (!this.f5476a.contains(fragment)) {
            synchronized (this.f5476a) {
                this.f5476a.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f5477b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(String str) {
        if (this.f5477b.get(str) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i10) {
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null) {
                d0Var.u(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f5477b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (d0 d0Var : this.f5477b.values()) {
                printWriter.print(str);
                if (d0Var != null) {
                    Fragment k10 = d0Var.k();
                    printWriter.println(k10);
                    k10.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f5476a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f5476a.get(i10).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment f(String str) {
        d0 d0Var = this.f5477b.get(str);
        if (d0Var != null) {
            return d0Var.k();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment g(int i10) {
        for (int size = this.f5476a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f5476a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null) {
                Fragment k10 = d0Var.k();
                if (k10.mFragmentId == i10) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.f5476a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f5476a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (d0 d0Var : this.f5477b.values()) {
                if (d0Var != null) {
                    Fragment k10 = d0Var.k();
                    if (str.equals(k10.mTag)) {
                        return k10;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment i(String str) {
        Fragment findFragmentByWho;
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null && (findFragmentByWho = d0Var.k().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f5476a.indexOf(fragment);
        for (int i10 = indexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f5476a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f5476a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f5476a.get(indexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<d0> k() {
        ArrayList arrayList = new ArrayList();
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null) {
                arrayList.add(d0Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null) {
                arrayList.add(d0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<c0> m() {
        return new ArrayList<>(this.f5478c.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0 n(String str) {
        return this.f5477b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Fragment> o() {
        ArrayList arrayList;
        if (this.f5476a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f5476a) {
            arrayList = new ArrayList(this.f5476a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z p() {
        return this.f5479d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0 q(String str) {
        return this.f5478c.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(d0 d0Var) {
        Fragment k10 = d0Var.k();
        if (c(k10.mWho)) {
            return;
        }
        this.f5477b.put(k10.mWho, d0Var);
        if (k10.mRetainInstanceChangedWhileDetached) {
            if (k10.mRetainInstance) {
                this.f5479d.g(k10);
            } else {
                this.f5479d.q(k10);
            }
            k10.mRetainInstanceChangedWhileDetached = false;
        }
        if (w.K0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + k10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(d0 d0Var) {
        Fragment k10 = d0Var.k();
        if (k10.mRetainInstance) {
            this.f5479d.q(k10);
        }
        if (this.f5477b.put(k10.mWho, null) != null && w.K0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        boolean z10;
        Iterator<Fragment> it2 = this.f5476a.iterator();
        while (it2.hasNext()) {
            d0 d0Var = this.f5477b.get(it2.next().mWho);
            if (d0Var != null) {
                d0Var.m();
            }
        }
        for (d0 d0Var2 : this.f5477b.values()) {
            if (d0Var2 != null) {
                d0Var2.m();
                Fragment k10 = d0Var2.k();
                if (k10.mRemoving && !k10.isInBackStack()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (k10.mBeingSaved && !this.f5478c.containsKey(k10.mWho)) {
                        d0Var2.s();
                    }
                    s(d0Var2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(Fragment fragment) {
        synchronized (this.f5476a) {
            this.f5476a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v() {
        this.f5477b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(List<String> list) {
        this.f5476a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment f10 = f(str);
                if (f10 != null) {
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + f10);
                    }
                    a(f10);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(ArrayList<c0> arrayList) {
        this.f5478c.clear();
        Iterator<c0> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            c0 next = it2.next();
            this.f5478c.put(next.f5404b, next);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f5477b.size());
        for (d0 d0Var : this.f5477b.values()) {
            if (d0Var != null) {
                Fragment k10 = d0Var.k();
                d0Var.s();
                arrayList.add(k10.mWho);
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k10 + ": " + k10.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> z() {
        synchronized (this.f5476a) {
            if (this.f5476a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f5476a.size());
            Iterator<Fragment> it2 = this.f5476a.iterator();
            while (it2.hasNext()) {
                Fragment next = it2.next();
                arrayList.add(next.mWho);
                if (w.K0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
