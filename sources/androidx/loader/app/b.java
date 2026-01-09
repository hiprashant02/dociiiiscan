package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.i;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.l;
import androidx.lifecycle.l0;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.loader.app.a;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoaderManagerImpl.java */
/* loaded from: classes.dex */
public class b extends androidx.loader.app.a {

    /* renamed from: c  reason: collision with root package name */
    static boolean f5794c = false;

    /* renamed from: a  reason: collision with root package name */
    private final l f5795a;

    /* renamed from: b  reason: collision with root package name */
    private final c f5796b;

    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class a<D> extends t<D> implements c.InterfaceC0083c<D> {

        /* renamed from: l  reason: collision with root package name */
        private final int f5797l;

        /* renamed from: m  reason: collision with root package name */
        private final Bundle f5798m;

        /* renamed from: n  reason: collision with root package name */
        private final androidx.loader.content.c<D> f5799n;

        /* renamed from: o  reason: collision with root package name */
        private l f5800o;

        /* renamed from: p  reason: collision with root package name */
        private C0081b<D> f5801p;

        /* renamed from: q  reason: collision with root package name */
        private androidx.loader.content.c<D> f5802q;

        a(int i10, Bundle bundle, androidx.loader.content.c<D> cVar, androidx.loader.content.c<D> cVar2) {
            this.f5797l = i10;
            this.f5798m = bundle;
            this.f5799n = cVar;
            this.f5802q = cVar2;
            cVar.registerListener(i10, this);
        }

        @Override // androidx.loader.content.c.InterfaceC0083c
        public void a(androidx.loader.content.c<D> cVar, D d10) {
            if (b.f5794c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                o(d10);
                return;
            }
            if (b.f5794c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            m(d10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        public void k() {
            if (b.f5794c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f5799n.startLoading();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        public void l() {
            if (b.f5794c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f5799n.stopLoading();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void n(u<? super D> uVar) {
            super.n(uVar);
            this.f5800o = null;
            this.f5801p = null;
        }

        @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
        public void o(D d10) {
            super.o(d10);
            androidx.loader.content.c<D> cVar = this.f5802q;
            if (cVar != null) {
                cVar.reset();
                this.f5802q = null;
            }
        }

        androidx.loader.content.c<D> p(boolean z10) {
            if (b.f5794c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f5799n.cancelLoad();
            this.f5799n.abandon();
            C0081b<D> c0081b = this.f5801p;
            if (c0081b != null) {
                n(c0081b);
                if (z10) {
                    c0081b.d();
                }
            }
            this.f5799n.unregisterListener(this);
            if ((c0081b != null && !c0081b.c()) || z10) {
                this.f5799n.reset();
                return this.f5802q;
            }
            return this.f5799n;
        }

        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f5797l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f5798m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f5799n);
            androidx.loader.content.c<D> cVar = this.f5799n;
            cVar.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f5801p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f5801p);
                C0081b<D> c0081b = this.f5801p;
                c0081b.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(r().dataToString(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        androidx.loader.content.c<D> r() {
            return this.f5799n;
        }

        void s() {
            l lVar = this.f5800o;
            C0081b<D> c0081b = this.f5801p;
            if (lVar != null && c0081b != null) {
                super.n(c0081b);
                i(lVar, c0081b);
            }
        }

        androidx.loader.content.c<D> t(l lVar, a.InterfaceC0080a<D> interfaceC0080a) {
            C0081b<D> c0081b = new C0081b<>(this.f5799n, interfaceC0080a);
            i(lVar, c0081b);
            C0081b<D> c0081b2 = this.f5801p;
            if (c0081b2 != null) {
                n(c0081b2);
            }
            this.f5800o = lVar;
            this.f5801p = c0081b;
            return this.f5799n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f5797l);
            sb2.append(" : ");
            androidx.core.util.b.a(this.f5799n, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.app.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0081b<D> implements u<D> {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.loader.content.c<D> f5803a;

        /* renamed from: b  reason: collision with root package name */
        private final a.InterfaceC0080a<D> f5804b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5805c = false;

        C0081b(androidx.loader.content.c<D> cVar, a.InterfaceC0080a<D> interfaceC0080a) {
            this.f5803a = cVar;
            this.f5804b = interfaceC0080a;
        }

        @Override // androidx.lifecycle.u
        public void a(D d10) {
            if (b.f5794c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f5803a + ": " + this.f5803a.dataToString(d10));
            }
            this.f5804b.onLoadFinished(this.f5803a, d10);
            this.f5805c = true;
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f5805c);
        }

        boolean c() {
            return this.f5805c;
        }

        void d() {
            if (this.f5805c) {
                if (b.f5794c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f5803a);
                }
                this.f5804b.onLoaderReset(this.f5803a);
            }
        }

        public String toString() {
            return this.f5804b.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class c extends i0 {

        /* renamed from: f  reason: collision with root package name */
        private static final j0.b f5806f = new a();

        /* renamed from: d  reason: collision with root package name */
        private i<a> f5807d = new i<>();

        /* renamed from: e  reason: collision with root package name */
        private boolean f5808e = false;

        /* compiled from: LoaderManagerImpl.java */
        /* loaded from: classes.dex */
        static class a implements j0.b {
            a() {
            }

            @Override // androidx.lifecycle.j0.b
            public <T extends i0> T b(Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        static c i(l0 l0Var) {
            return (c) new j0(l0Var, f5806f).a(c.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.i0
        public void e() {
            super.e();
            int k10 = this.f5807d.k();
            for (int i10 = 0; i10 < k10; i10++) {
                this.f5807d.l(i10).p(true);
            }
            this.f5807d.b();
        }

        public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f5807d.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f5807d.k(); i10++) {
                    a l10 = this.f5807d.l(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f5807d.i(i10));
                    printWriter.print(": ");
                    printWriter.println(l10.toString());
                    l10.q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void h() {
            this.f5808e = false;
        }

        <D> a<D> j(int i10) {
            return this.f5807d.e(i10);
        }

        boolean k() {
            return this.f5808e;
        }

        void l() {
            int k10 = this.f5807d.k();
            for (int i10 = 0; i10 < k10; i10++) {
                this.f5807d.l(i10).s();
            }
        }

        void m(int i10, a aVar) {
            this.f5807d.j(i10, aVar);
        }

        void n() {
            this.f5808e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(l lVar, l0 l0Var) {
        this.f5795a = lVar;
        this.f5796b = c.i(l0Var);
    }

    private <D> androidx.loader.content.c<D> f(int i10, Bundle bundle, a.InterfaceC0080a<D> interfaceC0080a, androidx.loader.content.c<D> cVar) {
        try {
            this.f5796b.n();
            androidx.loader.content.c<D> onCreateLoader = interfaceC0080a.onCreateLoader(i10, bundle);
            if (onCreateLoader != null) {
                if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                }
                a aVar = new a(i10, bundle, onCreateLoader, cVar);
                if (f5794c) {
                    Log.v("LoaderManager", "  Created new loader " + aVar);
                }
                this.f5796b.m(i10, aVar);
                this.f5796b.h();
                return aVar.t(this.f5795a, interfaceC0080a);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th2) {
            this.f5796b.h();
            throw th2;
        }
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f5796b.g(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public <D> androidx.loader.content.c<D> c(int i10, Bundle bundle, a.InterfaceC0080a<D> interfaceC0080a) {
        if (!this.f5796b.k()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                a<D> j10 = this.f5796b.j(i10);
                if (f5794c) {
                    Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
                }
                if (j10 == null) {
                    return f(i10, bundle, interfaceC0080a, null);
                }
                if (f5794c) {
                    Log.v("LoaderManager", "  Re-using existing loader " + j10);
                }
                return j10.t(this.f5795a, interfaceC0080a);
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f5796b.l();
    }

    @Override // androidx.loader.app.a
    public <D> androidx.loader.content.c<D> e(int i10, Bundle bundle, a.InterfaceC0080a<D> interfaceC0080a) {
        androidx.loader.content.c<D> cVar;
        if (!this.f5796b.k()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                if (f5794c) {
                    Log.v("LoaderManager", "restartLoader in " + this + ": args=" + bundle);
                }
                a<D> j10 = this.f5796b.j(i10);
                if (j10 != null) {
                    cVar = j10.p(false);
                } else {
                    cVar = null;
                }
                return f(i10, bundle, interfaceC0080a, cVar);
            }
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.core.util.b.a(this.f5795a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
