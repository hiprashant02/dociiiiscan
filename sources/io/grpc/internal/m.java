package io.grpc.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CallTracer.java */
/* loaded from: classes5.dex */
public final class m {

    /* renamed from: f  reason: collision with root package name */
    static final b f45828f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final e2 f45829a;

    /* renamed from: b  reason: collision with root package name */
    private final z0 f45830b = a1.a();

    /* renamed from: c  reason: collision with root package name */
    private final z0 f45831c = a1.a();

    /* renamed from: d  reason: collision with root package name */
    private final z0 f45832d = a1.a();

    /* renamed from: e  reason: collision with root package name */
    private volatile long f45833e;

    /* compiled from: CallTracer.java */
    /* loaded from: classes5.dex */
    class a implements b {
        a() {
        }

        @Override // io.grpc.internal.m.b
        public m create() {
            return new m(e2.f45706a);
        }
    }

    /* compiled from: CallTracer.java */
    /* loaded from: classes5.dex */
    public interface b {
        m create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(e2 e2Var) {
        this.f45829a = e2Var;
    }

    public void a(boolean z10) {
        if (z10) {
            this.f45831c.add(1L);
        } else {
            this.f45832d.add(1L);
        }
    }

    public void b() {
        this.f45830b.add(1L);
        this.f45833e = this.f45829a.a();
    }
}
