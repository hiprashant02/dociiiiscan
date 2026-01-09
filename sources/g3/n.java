package g3;

import java.util.Queue;
/* compiled from: ModelCache.java */
/* loaded from: classes.dex */
public class n<A, B> {

    /* renamed from: a  reason: collision with root package name */
    private final t3.h<b<A>, B> f42797a;

    /* compiled from: ModelCache.java */
    /* loaded from: classes.dex */
    class a extends t3.h<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t3.h
        /* renamed from: n */
        public void j(b<A> bVar, B b10) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    /* loaded from: classes.dex */
    public static final class b<A> {

        /* renamed from: d  reason: collision with root package name */
        private static final Queue<b<?>> f42799d = t3.l.g(0);

        /* renamed from: a  reason: collision with root package name */
        private int f42800a;

        /* renamed from: b  reason: collision with root package name */
        private int f42801b;

        /* renamed from: c  reason: collision with root package name */
        private A f42802c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> bVar;
            Queue<b<?>> queue = f42799d;
            synchronized (queue) {
                bVar = (b<A>) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a10, i10, i11);
            return bVar;
        }

        private void b(A a10, int i10, int i11) {
            this.f42802c = a10;
            this.f42801b = i10;
            this.f42800a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f42799d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f42801b != bVar.f42801b || this.f42800a != bVar.f42800a || !this.f42802c.equals(bVar.f42802c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f42800a * 31) + this.f42801b) * 31) + this.f42802c.hashCode();
        }
    }

    public n(long j10) {
        this.f42797a = new a(j10);
    }

    public B a(A a10, int i10, int i11) {
        b<A> a11 = b.a(a10, i10, i11);
        B g10 = this.f42797a.g(a11);
        a11.c();
        return g10;
    }

    public void b(A a10, int i10, int i11, B b10) {
        this.f42797a.k(b.a(a10, i10, i11), b10);
    }
}
