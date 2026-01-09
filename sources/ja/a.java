package ja;

import ja.e;
import java.util.Arrays;
/* compiled from: AutoValue_BackendRequest.java */
/* loaded from: classes2.dex */
final class a extends e {

    /* renamed from: a  reason: collision with root package name */
    private final Iterable<ia.i> f47072a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f47073b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_BackendRequest.java */
    /* loaded from: classes2.dex */
    public static final class b extends e.a {

        /* renamed from: a  reason: collision with root package name */
        private Iterable<ia.i> f47074a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f47075b;

        @Override // ja.e.a
        public e a() {
            String str = "";
            if (this.f47074a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f47074a, this.f47075b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ja.e.a
        public e.a b(Iterable<ia.i> iterable) {
            if (iterable != null) {
                this.f47074a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        @Override // ja.e.a
        public e.a c(byte[] bArr) {
            this.f47075b = bArr;
            return this;
        }
    }

    @Override // ja.e
    public Iterable<ia.i> b() {
        return this.f47072a;
    }

    @Override // ja.e
    public byte[] c() {
        return this.f47073b;
    }

    public boolean equals(Object obj) {
        byte[] c10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f47072a.equals(eVar.b())) {
            byte[] bArr = this.f47073b;
            if (eVar instanceof a) {
                c10 = ((a) eVar).f47073b;
            } else {
                c10 = eVar.c();
            }
            if (Arrays.equals(bArr, c10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f47072a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f47073b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f47072a + ", extras=" + Arrays.toString(this.f47073b) + "}";
    }

    private a(Iterable<ia.i> iterable, byte[] bArr) {
        this.f47072a = iterable;
        this.f47073b = bArr;
    }
}
