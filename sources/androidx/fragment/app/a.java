package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.f0;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.PrintWriter;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class a extends f0 implements w.n {

    /* renamed from: t  reason: collision with root package name */
    final w f5378t;

    /* renamed from: u  reason: collision with root package name */
    boolean f5379u;

    /* renamed from: v  reason: collision with root package name */
    int f5380v;

    /* renamed from: w  reason: collision with root package name */
    boolean f5381w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(androidx.fragment.app.w r3) {
        /*
            r2 = this;
            androidx.fragment.app.n r0 = r3.v0()
            androidx.fragment.app.o r1 = r3.x0()
            if (r1 == 0) goto L17
            androidx.fragment.app.o r1 = r3.x0()
            android.content.Context r1 = r1.f()
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L18
        L17:
            r1 = 0
        L18:
            r2.<init>(r0, r1)
            r0 = -1
            r2.f5380v = r0
            r0 = 0
            r2.f5381w = r0
            r2.f5378t = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.<init>(androidx.fragment.app.w):void");
    }

    int A(boolean z10) {
        if (!this.f5379u) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new k0("FragmentManager"));
                B("  ", printWriter);
                printWriter.close();
            }
            this.f5379u = true;
            if (this.f5489i) {
                this.f5380v = this.f5378t.n();
            } else {
                this.f5380v = -1;
            }
            this.f5378t.a0(this, z10);
            return this.f5380v;
        }
        throw new IllegalStateException("commit already called");
    }

    public void B(String str, PrintWriter printWriter) {
        C(str, printWriter, true);
    }

    public void C(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5491k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5380v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5379u);
            if (this.f5488h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5488h));
            }
            if (this.f5484d != 0 || this.f5485e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5484d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5485e));
            }
            if (this.f5486f != 0 || this.f5487g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5486f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5487g));
            }
            if (this.f5492l != 0 || this.f5493m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5492l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5493m);
            }
            if (this.f5494n != 0 || this.f5495o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5494n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5495o);
            }
        }
        if (!this.f5483c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f5483c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f0.a aVar = this.f5483c.get(i10);
                switch (aVar.f5500a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f5500a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(TokenAuthenticationScheme.SCHEME_DELIMITER);
                printWriter.println(aVar.f5501b);
                if (z10) {
                    if (aVar.f5503d != 0 || aVar.f5504e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5503d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5504e));
                    }
                    if (aVar.f5505f != 0 || aVar.f5506g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5505f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5506g));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D() {
        int size = this.f5483c.size();
        for (int i10 = 0; i10 < size; i10++) {
            f0.a aVar = this.f5483c.get(i10);
            Fragment fragment = aVar.f5501b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5381w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f5488h);
                fragment.setSharedElementNames(this.f5496p, this.f5497q);
            }
            switch (aVar.f5500a) {
                case 1:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, false);
                    this.f5378t.j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f5500a);
                case 3:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.l1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.H0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, false);
                    this.f5378t.y1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.y(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, false);
                    this.f5378t.p(fragment);
                    break;
                case 8:
                    this.f5378t.w1(fragment);
                    break;
                case 9:
                    this.f5378t.w1(null);
                    break;
                case 10:
                    this.f5378t.v1(fragment, aVar.f5508i);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        for (int size = this.f5483c.size() - 1; size >= 0; size--) {
            f0.a aVar = this.f5483c.get(size);
            Fragment fragment = aVar.f5501b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5381w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(w.q1(this.f5488h));
                fragment.setSharedElementNames(this.f5497q, this.f5496p);
            }
            switch (aVar.f5500a) {
                case 1:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, true);
                    this.f5378t.l1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f5500a);
                case 3:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.y1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, true);
                    this.f5378t.H0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.p(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5503d, aVar.f5504e, aVar.f5505f, aVar.f5506g);
                    this.f5378t.u1(fragment, true);
                    this.f5378t.y(fragment);
                    break;
                case 8:
                    this.f5378t.w1(null);
                    break;
                case 9:
                    this.f5378t.w1(fragment);
                    break;
                case 10:
                    this.f5378t.v1(fragment, aVar.f5507h);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment F(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f5483c.size()) {
            f0.a aVar = this.f5483c.get(i10);
            int i11 = aVar.f5500a;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3 && i11 != 6) {
                        if (i11 != 7) {
                            if (i11 == 8) {
                                this.f5483c.add(i10, new f0.a(9, fragment2, true));
                                aVar.f5502c = true;
                                i10++;
                                fragment2 = aVar.f5501b;
                            }
                        }
                    } else {
                        arrayList.remove(aVar.f5501b);
                        Fragment fragment3 = aVar.f5501b;
                        if (fragment3 == fragment2) {
                            this.f5483c.add(i10, new f0.a(9, fragment3));
                            i10++;
                            fragment2 = null;
                        }
                    }
                } else {
                    Fragment fragment4 = aVar.f5501b;
                    int i12 = fragment4.mContainerId;
                    boolean z10 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = arrayList.get(size);
                        if (fragment5.mContainerId == i12) {
                            if (fragment5 == fragment4) {
                                z10 = true;
                            } else {
                                if (fragment5 == fragment2) {
                                    this.f5483c.add(i10, new f0.a(9, fragment5, true));
                                    i10++;
                                    fragment2 = null;
                                }
                                f0.a aVar2 = new f0.a(3, fragment5, true);
                                aVar2.f5503d = aVar.f5503d;
                                aVar2.f5505f = aVar.f5505f;
                                aVar2.f5504e = aVar.f5504e;
                                aVar2.f5506g = aVar.f5506g;
                                this.f5483c.add(i10, aVar2);
                                arrayList.remove(fragment5);
                                i10++;
                            }
                        }
                    }
                    if (z10) {
                        this.f5483c.remove(i10);
                        i10--;
                    } else {
                        aVar.f5500a = 1;
                        aVar.f5502c = true;
                        arrayList.add(fragment4);
                    }
                }
                i10++;
            }
            arrayList.add(aVar.f5501b);
            i10++;
        }
        return fragment2;
    }

    public String G() {
        return this.f5491k;
    }

    public void H() {
        if (this.f5499s != null) {
            for (int i10 = 0; i10 < this.f5499s.size(); i10++) {
                this.f5499s.get(i10).run();
            }
            this.f5499s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment I(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f5483c.size() - 1; size >= 0; size--) {
            f0.a aVar = this.f5483c.get(size);
            int i10 = aVar.f5500a;
            if (i10 != 1) {
                if (i10 != 3) {
                    switch (i10) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f5501b;
                            break;
                        case 10:
                            aVar.f5508i = aVar.f5507h;
                            break;
                    }
                }
                arrayList.add(aVar.f5501b);
            }
            arrayList.remove(aVar.f5501b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.w.n
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (w.K0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f5489i) {
            this.f5378t.i(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.f0
    public int i() {
        return A(false);
    }

    @Override // androidx.fragment.app.f0
    public int j() {
        return A(true);
    }

    @Override // androidx.fragment.app.f0
    public void k() {
        n();
        this.f5378t.d0(this, false);
    }

    @Override // androidx.fragment.app.f0
    public void l() {
        n();
        this.f5378t.d0(this, true);
    }

    @Override // androidx.fragment.app.f0
    public f0 m(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar != null && wVar != this.f5378t) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        return super.m(fragment);
    }

    @Override // androidx.fragment.app.f0
    void o(int i10, Fragment fragment, String str, int i11) {
        super.o(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f5378t;
    }

    @Override // androidx.fragment.app.f0
    public f0 p(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar != null && wVar != this.f5378t) {
            throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        return super.p(fragment);
    }

    @Override // androidx.fragment.app.f0
    public boolean q() {
        return this.f5483c.isEmpty();
    }

    @Override // androidx.fragment.app.f0
    public f0 r(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar != null && wVar != this.f5378t) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        return super.r(fragment);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5380v >= 0) {
            sb2.append(" #");
            sb2.append(this.f5380v);
        }
        if (this.f5491k != null) {
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            sb2.append(this.f5491k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // androidx.fragment.app.f0
    public f0 v(Fragment fragment, Lifecycle.State state) {
        if (fragment.mFragmentManager == this.f5378t) {
            if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
                throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
            } else if (state != Lifecycle.State.DESTROYED) {
                return super.v(fragment, state);
            } else {
                throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            }
        }
        throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f5378t);
    }

    @Override // androidx.fragment.app.f0
    public f0 y(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar != null && wVar != this.f5378t) {
            throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        return super.y(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(int i10) {
        f0.a aVar;
        if (!this.f5489i) {
            return;
        }
        if (w.K0(2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
        }
        int size = this.f5483c.size();
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = this.f5483c.get(i11).f5501b;
            if (fragment != null) {
                fragment.mBackStackNesting += i10;
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Bump nesting of " + aVar.f5501b + " to " + aVar.f5501b.mBackStackNesting);
                }
            }
        }
    }
}
