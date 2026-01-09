package ia;

import ia.i;
import java.util.Map;
/* compiled from: AutoValue_EventInternal.java */
/* loaded from: classes2.dex */
final class b extends i {

    /* renamed from: a  reason: collision with root package name */
    private final String f45074a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f45075b;

    /* renamed from: c  reason: collision with root package name */
    private final h f45076c;

    /* renamed from: d  reason: collision with root package name */
    private final long f45077d;

    /* renamed from: e  reason: collision with root package name */
    private final long f45078e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, String> f45079f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_EventInternal.java */
    /* renamed from: ia.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0577b extends i.a {

        /* renamed from: a  reason: collision with root package name */
        private String f45080a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f45081b;

        /* renamed from: c  reason: collision with root package name */
        private h f45082c;

        /* renamed from: d  reason: collision with root package name */
        private Long f45083d;

        /* renamed from: e  reason: collision with root package name */
        private Long f45084e;

        /* renamed from: f  reason: collision with root package name */
        private Map<String, String> f45085f;

        @Override // ia.i.a
        public i d() {
            String str = "";
            if (this.f45080a == null) {
                str = " transportName";
            }
            if (this.f45082c == null) {
                str = str + " encodedPayload";
            }
            if (this.f45083d == null) {
                str = str + " eventMillis";
            }
            if (this.f45084e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f45085f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f45080a, this.f45081b, this.f45082c, this.f45083d.longValue(), this.f45084e.longValue(), this.f45085f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ia.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f45085f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ia.i.a
        public i.a f(Map<String, String> map) {
            if (map != null) {
                this.f45085f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // ia.i.a
        public i.a g(Integer num) {
            this.f45081b = num;
            return this;
        }

        @Override // ia.i.a
        public i.a h(h hVar) {
            if (hVar != null) {
                this.f45082c = hVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // ia.i.a
        public i.a i(long j10) {
            this.f45083d = Long.valueOf(j10);
            return this;
        }

        @Override // ia.i.a
        public i.a j(String str) {
            if (str != null) {
                this.f45080a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // ia.i.a
        public i.a k(long j10) {
            this.f45084e = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ia.i
    public Map<String, String> c() {
        return this.f45079f;
    }

    @Override // ia.i
    public Integer d() {
        return this.f45075b;
    }

    @Override // ia.i
    public h e() {
        return this.f45076c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f45074a.equals(iVar.j()) && ((num = this.f45075b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f45076c.equals(iVar.e()) && this.f45077d == iVar.f() && this.f45078e == iVar.k() && this.f45079f.equals(iVar.c())) {
            return true;
        }
        return false;
    }

    @Override // ia.i
    public long f() {
        return this.f45077d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f45074a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f45075b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j10 = this.f45077d;
        long j11 = this.f45078e;
        return ((((((((hashCode2 ^ hashCode) * 1000003) ^ this.f45076c.hashCode()) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f45079f.hashCode();
    }

    @Override // ia.i
    public String j() {
        return this.f45074a;
    }

    @Override // ia.i
    public long k() {
        return this.f45078e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f45074a + ", code=" + this.f45075b + ", encodedPayload=" + this.f45076c + ", eventMillis=" + this.f45077d + ", uptimeMillis=" + this.f45078e + ", autoMetadata=" + this.f45079f + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map) {
        this.f45074a = str;
        this.f45075b = num;
        this.f45076c = hVar;
        this.f45077d = j10;
        this.f45078e = j11;
        this.f45079f = map;
    }
}
