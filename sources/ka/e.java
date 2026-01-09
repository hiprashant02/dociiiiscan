package ka;

import com.google.firebase.encoders.proto.Protobuf;
/* compiled from: TimeWindow.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    private static final e f47589c = new a().a();

    /* renamed from: a  reason: collision with root package name */
    private final long f47590a;

    /* renamed from: b  reason: collision with root package name */
    private final long f47591b;

    /* compiled from: TimeWindow.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f47592a = 0;

        /* renamed from: b  reason: collision with root package name */
        private long f47593b = 0;

        a() {
        }

        public e a() {
            return new e(this.f47592a, this.f47593b);
        }

        public a b(long j10) {
            this.f47593b = j10;
            return this;
        }

        public a c(long j10) {
            this.f47592a = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f47590a = j10;
        this.f47591b = j11;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long a() {
        return this.f47591b;
    }

    @Protobuf(tag = 1)
    public long b() {
        return this.f47590a;
    }
}
