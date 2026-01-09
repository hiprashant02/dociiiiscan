package ka;

import com.google.firebase.encoders.proto.Protobuf;
/* compiled from: StorageMetrics.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: c  reason: collision with root package name */
    private static final d f47584c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f47585a;

    /* renamed from: b  reason: collision with root package name */
    private final long f47586b;

    /* compiled from: StorageMetrics.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f47587a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f47588b = 0;

        a() {
        }

        public d a() {
            return new d(this.f47587a, this.f47588b);
        }

        public a b(long j10) {
            this.f47587a = j10;
            return this;
        }

        public a c(long j10) {
            this.f47588b = j10;
            return this;
        }
    }

    d(long j10, long j11) {
        this.f47585a = j10;
        this.f47586b = j11;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f47585a;
    }

    @Protobuf(tag = 2)
    public long b() {
        return this.f47586b;
    }
}
