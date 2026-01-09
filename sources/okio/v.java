package okio;
/* compiled from: PeekSource.kt */
/* loaded from: classes5.dex */
public final class v implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private final g f49641a;

    /* renamed from: b  reason: collision with root package name */
    private final e f49642b;

    /* renamed from: c  reason: collision with root package name */
    private y f49643c;

    /* renamed from: d  reason: collision with root package name */
    private int f49644d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49645e;

    /* renamed from: f  reason: collision with root package name */
    private long f49646f;

    public v(g upstream) {
        int i10;
        kotlin.jvm.internal.r.g(upstream, "upstream");
        this.f49641a = upstream;
        e z10 = upstream.z();
        this.f49642b = z10;
        y yVar = z10.f49599a;
        this.f49643c = yVar;
        if (yVar != null) {
            i10 = yVar.f49657b;
        } else {
            i10 = -1;
        }
        this.f49644d = i10;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49645e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r5 == r6.f49657b) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    @Override // okio.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(okio.e r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.r.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 < 0) goto Lf
            r5 = r4
            goto L10
        Lf:
            r5 = r3
        L10:
            if (r5 == 0) goto L87
            boolean r5 = r8.f49645e
            r5 = r5 ^ r4
            if (r5 == 0) goto L7b
            okio.y r5 = r8.f49643c
            if (r5 == 0) goto L2a
            okio.e r6 = r8.f49642b
            okio.y r6 = r6.f49599a
            if (r5 != r6) goto L2b
            int r5 = r8.f49644d
            kotlin.jvm.internal.r.d(r6)
            int r6 = r6.f49657b
            if (r5 != r6) goto L2b
        L2a:
            r3 = r4
        L2b:
            if (r3 == 0) goto L6f
            if (r2 != 0) goto L30
            return r0
        L30:
            okio.g r0 = r8.f49641a
            long r1 = r8.f49646f
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.U(r1)
            if (r0 != 0) goto L40
            r9 = -1
            return r9
        L40:
            okio.y r0 = r8.f49643c
            if (r0 != 0) goto L53
            okio.e r0 = r8.f49642b
            okio.y r0 = r0.f49599a
            if (r0 == 0) goto L53
            r8.f49643c = r0
            kotlin.jvm.internal.r.d(r0)
            int r0 = r0.f49657b
            r8.f49644d = r0
        L53:
            okio.e r0 = r8.f49642b
            long r0 = r0.C0()
            long r2 = r8.f49646f
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            okio.e r2 = r8.f49642b
            long r4 = r8.f49646f
            r3 = r9
            r6 = r10
            r2.r(r3, r4, r6)
            long r0 = r8.f49646f
            long r0 = r0 + r10
            r8.f49646f = r0
            return r10
        L6f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L87:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.v.read(okio.e, long):long");
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f49641a.timeout();
    }
}
