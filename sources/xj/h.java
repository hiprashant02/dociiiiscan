package xj;
/* compiled from: KotlinVersion.kt */
/* loaded from: classes5.dex */
public final class h implements Comparable<h> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f54846e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    public static final h f54847f = i.a();

    /* renamed from: a  reason: collision with root package name */
    private final int f54848a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54849b;

    /* renamed from: c  reason: collision with root package name */
    private final int f54850c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54851d;

    /* compiled from: KotlinVersion.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public h(int i10, int i11, int i12) {
        this.f54848a = i10;
        this.f54849b = i11;
        this.f54850c = i12;
        this.f54851d = b(i10, i11, i12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x001d, code lost:
        if (r0 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int b(int r5, int r6, int r7) {
        /*
            r4 = this;
            r0 = 256(0x100, float:3.59E-43)
            r1 = 1
            r2 = 0
            if (r5 < 0) goto La
            if (r5 >= r0) goto La
            r3 = r1
            goto Lb
        La:
            r3 = r2
        Lb:
            if (r3 == 0) goto L20
            if (r6 < 0) goto L13
            if (r6 >= r0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r2
        L14:
            if (r3 == 0) goto L20
            if (r7 < 0) goto L1c
            if (r7 >= r0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L20
            goto L21
        L20:
            r1 = r2
        L21:
            if (r1 == 0) goto L2a
            int r5 = r5 << 16
            int r6 = r6 << 8
            int r5 = r5 + r6
            int r5 = r5 + r7
            return r5
        L2a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Version components are out of range: "
            r0.append(r1)
            r0.append(r5)
            r5 = 46
            r0.append(r5)
            r0.append(r6)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r5 = r0.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: xj.h.b(int, int, int):int");
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(h other) {
        kotlin.jvm.internal.r.g(other, "other");
        return this.f54851d - other.f54851d;
    }

    public boolean equals(Object obj) {
        h hVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            hVar = (h) obj;
        } else {
            hVar = null;
        }
        if (hVar != null && this.f54851d == hVar.f54851d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f54851d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f54848a);
        sb2.append('.');
        sb2.append(this.f54849b);
        sb2.append('.');
        sb2.append(this.f54850c);
        return sb2.toString();
    }
}
