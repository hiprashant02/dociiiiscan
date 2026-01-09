package com.bumptech.glide.load.engine;

import u3.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LockedResource.java */
/* loaded from: classes.dex */
public final class s<Z> implements t<Z>, a.f {

    /* renamed from: e  reason: collision with root package name */
    private static final androidx.core.util.f<s<?>> f9766e = u3.a.d(20, new a());

    /* renamed from: a  reason: collision with root package name */
    private final u3.c f9767a = u3.c.a();

    /* renamed from: b  reason: collision with root package name */
    private t<Z> f9768b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9769c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9770d;

    /* compiled from: LockedResource.java */
    /* loaded from: classes.dex */
    class a implements a.d<s<?>> {
        a() {
        }

        @Override // u3.a.d
        /* renamed from: a */
        public s<?> create() {
            return new s<>();
        }
    }

    s() {
    }

    private void c(t<Z> tVar) {
        this.f9770d = false;
        this.f9769c = true;
        this.f9768b = tVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <Z> s<Z> d(t<Z> tVar) {
        s<Z> sVar = (s) t3.k.d(f9766e.b());
        sVar.c(tVar);
        return sVar;
    }

    private void e() {
        this.f9768b = null;
        f9766e.a(this);
    }

    @Override // u3.a.f
    public u3.c a() {
        return this.f9767a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Z> b() {
        return this.f9768b.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void f() {
        this.f9767a.c();
        if (this.f9769c) {
            this.f9769c = false;
            if (this.f9770d) {
                recycle();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    public Z get() {
        return this.f9768b.get();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.f9768b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.t
    public synchronized void recycle() {
        this.f9767a.c();
        this.f9770d = true;
        if (!this.f9769c) {
            this.f9768b.recycle();
            e();
        }
    }
}
