package pa;

import pa.e;
/* compiled from: AutoValue_EventStoreConfig.java */
/* loaded from: classes2.dex */
final class a extends e {

    /* renamed from: b  reason: collision with root package name */
    private final long f50099b;

    /* renamed from: c  reason: collision with root package name */
    private final int f50100c;

    /* renamed from: d  reason: collision with root package name */
    private final int f50101d;

    /* renamed from: e  reason: collision with root package name */
    private final long f50102e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50103f;

    /* compiled from: AutoValue_EventStoreConfig.java */
    /* loaded from: classes2.dex */
    static final class b extends e.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f50104a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f50105b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f50106c;

        /* renamed from: d  reason: collision with root package name */
        private Long f50107d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f50108e;

        @Override // pa.e.a
        e a() {
            String str = "";
            if (this.f50104a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f50105b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f50106c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f50107d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f50108e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f50104a.longValue(), this.f50105b.intValue(), this.f50106c.intValue(), this.f50107d.longValue(), this.f50108e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pa.e.a
        e.a b(int i10) {
            this.f50106c = Integer.valueOf(i10);
            return this;
        }

        @Override // pa.e.a
        e.a c(long j10) {
            this.f50107d = Long.valueOf(j10);
            return this;
        }

        @Override // pa.e.a
        e.a d(int i10) {
            this.f50105b = Integer.valueOf(i10);
            return this;
        }

        @Override // pa.e.a
        e.a e(int i10) {
            this.f50108e = Integer.valueOf(i10);
            return this;
        }

        @Override // pa.e.a
        e.a f(long j10) {
            this.f50104a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // pa.e
    int b() {
        return this.f50101d;
    }

    @Override // pa.e
    long c() {
        return this.f50102e;
    }

    @Override // pa.e
    int d() {
        return this.f50100c;
    }

    @Override // pa.e
    int e() {
        return this.f50103f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f50099b == eVar.f() && this.f50100c == eVar.d() && this.f50101d == eVar.b() && this.f50102e == eVar.c() && this.f50103f == eVar.e()) {
            return true;
        }
        return false;
    }

    @Override // pa.e
    long f() {
        return this.f50099b;
    }

    public int hashCode() {
        long j10 = this.f50099b;
        long j11 = this.f50102e;
        return ((((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50100c) * 1000003) ^ this.f50101d) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f50103f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f50099b + ", loadBatchSize=" + this.f50100c + ", criticalSectionEnterTimeoutMs=" + this.f50101d + ", eventCleanUpAge=" + this.f50102e + ", maxBlobByteSizePerRow=" + this.f50103f + "}";
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f50099b = j10;
        this.f50100c = i10;
        this.f50101d = i11;
        this.f50102e = j11;
        this.f50103f = i12;
    }
}
