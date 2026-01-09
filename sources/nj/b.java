package nj;

import io.grpc.okhttp.internal.d;
/* compiled from: Request.java */
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final nj.a f49275a;

    /* renamed from: b  reason: collision with root package name */
    private final d f49276b;

    /* compiled from: Request.java */
    /* renamed from: nj.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0644b {

        /* renamed from: a  reason: collision with root package name */
        private nj.a f49277a;

        /* renamed from: b  reason: collision with root package name */
        private d.b f49278b = new d.b();

        public b c() {
            if (this.f49277a != null) {
                return new b(this);
            }
            throw new IllegalStateException("url == null");
        }

        public C0644b d(String str, String str2) {
            this.f49278b.f(str, str2);
            return this;
        }

        public C0644b e(nj.a aVar) {
            if (aVar != null) {
                this.f49277a = aVar;
                return this;
            }
            throw new IllegalArgumentException("url == null");
        }
    }

    public d a() {
        return this.f49276b;
    }

    public nj.a b() {
        return this.f49275a;
    }

    public String toString() {
        return "Request{url=" + this.f49275a + '}';
    }

    private b(C0644b c0644b) {
        this.f49275a = c0644b.f49277a;
        this.f49276b = c0644b.f49278b.c();
    }
}
