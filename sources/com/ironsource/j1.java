package com.ironsource;
/* loaded from: classes4.dex */
public interface j1 {

    /* loaded from: classes4.dex */
    public static final class a implements j1 {

        /* renamed from: c  reason: collision with root package name */
        public static final C0404a f24871c = new C0404a(null);

        /* renamed from: a  reason: collision with root package name */
        private final String f24872a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f24873b;

        /* renamed from: com.ironsource.j1$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0404a {
            private C0404a() {
            }

            public /* synthetic */ C0404a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final a a(String str) {
                return new a(str);
            }
        }

        public a() {
            this(null, 1, null);
        }

        public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f24872a;
            }
            return aVar.a(str);
        }

        public final String b() {
            return this.f24872a;
        }

        public final String c() {
            return this.f24872a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && kotlin.jvm.internal.r.b(this.f24872a, ((a) obj).f24872a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.f24872a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "NotReady(reason=" + this.f24872a + ')';
        }

        public a(String str) {
            this.f24872a = str;
        }

        public final a a(String str) {
            return new a(str);
        }

        public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : str);
        }

        @Override // com.ironsource.j1
        public boolean a() {
            return this.f24873b;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements j1 {

        /* renamed from: a  reason: collision with root package name */
        public static final b f24874a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final boolean f24875b = true;

        private b() {
        }

        @Override // com.ironsource.j1
        public boolean a() {
            return f24875b;
        }
    }

    boolean a();
}
