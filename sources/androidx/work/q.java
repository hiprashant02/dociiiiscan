package androidx.work;
/* compiled from: Operation.java */
/* loaded from: classes.dex */
public interface q {

    /* renamed from: a  reason: collision with root package name */
    public static final b.c f7328a = new b.c();

    /* renamed from: b  reason: collision with root package name */
    public static final b.C0106b f7329b = new b.C0106b();

    /* compiled from: Operation.java */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* compiled from: Operation.java */
        /* loaded from: classes.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f7330a;

            public a(Throwable th2) {
                this.f7330a = th2;
            }

            public Throwable a() {
                return this.f7330a;
            }

            public String toString() {
                return "FAILURE (" + this.f7330a.getMessage() + ")";
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.q$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0106b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0106b() {
            }
        }

        /* compiled from: Operation.java */
        /* loaded from: classes.dex */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }
}
