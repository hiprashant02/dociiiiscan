package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
/* compiled from: FragmentTransaction.java */
/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final n f5481a;

    /* renamed from: b  reason: collision with root package name */
    private final ClassLoader f5482b;

    /* renamed from: d  reason: collision with root package name */
    int f5484d;

    /* renamed from: e  reason: collision with root package name */
    int f5485e;

    /* renamed from: f  reason: collision with root package name */
    int f5486f;

    /* renamed from: g  reason: collision with root package name */
    int f5487g;

    /* renamed from: h  reason: collision with root package name */
    int f5488h;

    /* renamed from: i  reason: collision with root package name */
    boolean f5489i;

    /* renamed from: k  reason: collision with root package name */
    String f5491k;

    /* renamed from: l  reason: collision with root package name */
    int f5492l;

    /* renamed from: m  reason: collision with root package name */
    CharSequence f5493m;

    /* renamed from: n  reason: collision with root package name */
    int f5494n;

    /* renamed from: o  reason: collision with root package name */
    CharSequence f5495o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<String> f5496p;

    /* renamed from: q  reason: collision with root package name */
    ArrayList<String> f5497q;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Runnable> f5499s;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<a> f5483c = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    boolean f5490j = true;

    /* renamed from: r  reason: collision with root package name */
    boolean f5498r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransaction.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f5500a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f5501b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5502c;

        /* renamed from: d  reason: collision with root package name */
        int f5503d;

        /* renamed from: e  reason: collision with root package name */
        int f5504e;

        /* renamed from: f  reason: collision with root package name */
        int f5505f;

        /* renamed from: g  reason: collision with root package name */
        int f5506g;

        /* renamed from: h  reason: collision with root package name */
        Lifecycle.State f5507h;

        /* renamed from: i  reason: collision with root package name */
        Lifecycle.State f5508i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10, Fragment fragment) {
            this.f5500a = i10;
            this.f5501b = fragment;
            this.f5502c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f5507h = state;
            this.f5508i = state;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10, Fragment fragment, boolean z10) {
            this.f5500a = i10;
            this.f5501b = fragment;
            this.f5502c = z10;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f5507h = state;
            this.f5508i = state;
        }

        a(int i10, Fragment fragment, Lifecycle.State state) {
            this.f5500a = i10;
            this.f5501b = fragment;
            this.f5502c = false;
            this.f5507h = fragment.mMaxState;
            this.f5508i = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(n nVar, ClassLoader classLoader) {
        this.f5481a = nVar;
        this.f5482b = classLoader;
    }

    public f0 b(int i10, Fragment fragment) {
        o(i10, fragment, null, 1);
        return this;
    }

    public f0 c(int i10, Fragment fragment, String str) {
        o(i10, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0 d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    public f0 e(Fragment fragment, String str) {
        o(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(a aVar) {
        this.f5483c.add(aVar);
        aVar.f5503d = this.f5484d;
        aVar.f5504e = this.f5485e;
        aVar.f5505f = this.f5486f;
        aVar.f5506g = this.f5487g;
    }

    public f0 g(String str) {
        if (this.f5490j) {
            this.f5489i = true;
            this.f5491k = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public f0 h(Fragment fragment) {
        f(new a(7, fragment));
        return this;
    }

    public abstract int i();

    public abstract int j();

    public abstract void k();

    public abstract void l();

    public f0 m(Fragment fragment) {
        f(new a(6, fragment));
        return this;
    }

    public f0 n() {
        if (!this.f5489i) {
            this.f5490j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = fragment.mTag;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
                }
                fragment.mTag = str;
            }
            if (i10 != 0) {
                if (i10 != -1) {
                    int i12 = fragment.mFragmentId;
                    if (i12 != 0 && i12 != i10) {
                        throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
                    }
                    fragment.mFragmentId = i10;
                    fragment.mContainerId = i10;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
                }
            }
            f(new a(i11, fragment));
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public f0 p(Fragment fragment) {
        f(new a(4, fragment));
        return this;
    }

    public abstract boolean q();

    public f0 r(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public f0 s(int i10, Fragment fragment) {
        return t(i10, fragment, null);
    }

    public f0 t(int i10, Fragment fragment, String str) {
        if (i10 != 0) {
            o(i10, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public f0 u(int i10, int i11, int i12, int i13) {
        this.f5484d = i10;
        this.f5485e = i11;
        this.f5486f = i12;
        this.f5487g = i13;
        return this;
    }

    public f0 v(Fragment fragment, Lifecycle.State state) {
        f(new a(10, fragment, state));
        return this;
    }

    public f0 w(boolean z10) {
        this.f5498r = z10;
        return this;
    }

    public f0 y(Fragment fragment) {
        f(new a(5, fragment));
        return this;
    }

    @Deprecated
    public f0 x(int i10) {
        return this;
    }
}
