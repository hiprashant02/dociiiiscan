package ia;

import ia.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SendRequest.java */
/* loaded from: classes2.dex */
public abstract class n {

    /* compiled from: SendRequest.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract n a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a b(ga.b bVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a c(ga.c<?> cVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract a d(ga.d<?, byte[]> dVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    public static a a() {
        return new c.b();
    }

    public abstract ga.b b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract ga.c<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract ga.d<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
