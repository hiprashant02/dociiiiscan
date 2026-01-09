package co;
/* loaded from: classes5.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    private final int f8245a;

    /* renamed from: b  reason: collision with root package name */
    private final long f8246b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8247c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8248d;

    /* loaded from: classes5.dex */
    protected static abstract class a<T extends a> {

        /* renamed from: a  reason: collision with root package name */
        private final int f8249a;

        /* renamed from: b  reason: collision with root package name */
        private int f8250b = 0;

        /* renamed from: c  reason: collision with root package name */
        private long f8251c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f8252d = 0;

        /* JADX INFO: Access modifiers changed from: protected */
        public a(int i10) {
            this.f8249a = i10;
        }

        protected abstract T e();

        /* JADX INFO: Access modifiers changed from: protected */
        public T f(int i10) {
            this.f8252d = i10;
            return e();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public T g(int i10) {
            this.f8250b = i10;
            return e();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public T h(long j10) {
            this.f8251c = j10;
            return e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public o(a aVar) {
        this.f8245a = aVar.f8250b;
        this.f8246b = aVar.f8251c;
        this.f8247c = aVar.f8249a;
        this.f8248d = aVar.f8252d;
    }

    public final int a() {
        return this.f8248d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int b() {
        return this.f8245a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long c() {
        return this.f8246b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] d() {
        byte[] bArr = new byte[32];
        oo.g.d(this.f8245a, bArr, 0);
        oo.g.j(this.f8246b, bArr, 4);
        oo.g.d(this.f8247c, bArr, 12);
        oo.g.d(this.f8248d, bArr, 28);
        return bArr;
    }
}
