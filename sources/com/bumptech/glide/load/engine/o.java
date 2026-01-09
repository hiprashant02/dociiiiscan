package com.bumptech.glide.load.engine;
/* compiled from: EngineResource.java */
/* loaded from: classes.dex */
class o<Z> implements t<Z> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f9753a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f9754b;

    /* renamed from: c  reason: collision with root package name */
    private final t<Z> f9755c;

    /* renamed from: d  reason: collision with root package name */
    private final a f9756d;

    /* renamed from: e  reason: collision with root package name */
    private final b3.b f9757e;

    /* renamed from: f  reason: collision with root package name */
    private int f9758f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f9759g;

    /* compiled from: EngineResource.java */
    /* loaded from: classes.dex */
    interface a {
        void b(b3.b bVar, o<?> oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(t<Z> tVar, boolean z10, boolean z11, b3.b bVar, a aVar) {
        this.f9755c = (t) t3.k.d(tVar);
        this.f9753a = z10;
        this.f9754b = z11;
        this.f9757e = bVar;
        this.f9756d = (a) t3.k.d(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a() {
        if (!this.f9759g) {
            this.f9758f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Z> b() {
        return this.f9755c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t<Z> c() {
        return this.f9755c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f9753a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f9758f;
            if (i10 > 0) {
                z10 = true;
                int i11 = i10 - 1;
                this.f9758f = i11;
                if (i11 != 0) {
                    z10 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z10) {
            this.f9756d.b(this.f9757e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    public Z get() {
        return this.f9755c.get();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.f9755c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.t
    public synchronized void recycle() {
        if (this.f9758f <= 0) {
            if (!this.f9759g) {
                this.f9759g = true;
                if (this.f9754b) {
                    this.f9755c.recycle();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f9753a + ", listener=" + this.f9756d + ", key=" + this.f9757e + ", acquired=" + this.f9758f + ", isRecycled=" + this.f9759g + ", resource=" + this.f9755c + '}';
    }
}
