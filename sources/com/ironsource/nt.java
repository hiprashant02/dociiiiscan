package com.ironsource;

import com.ironsource.gf;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class nt implements gf, gf.a {

    /* renamed from: a  reason: collision with root package name */
    private final q9 f26414a;

    /* renamed from: b  reason: collision with root package name */
    private final fi f26415b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, kt> f26416c;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private int f26417a;

        /* renamed from: b  reason: collision with root package name */
        private long f26418b;

        /* renamed from: c  reason: collision with root package name */
        private Long f26419c;

        public a(int i10, long j10, Long l10) {
            this.f26417a = i10;
            this.f26418b = j10;
            this.f26419c = l10;
        }

        public final int a() {
            return this.f26417a;
        }

        public final long b() {
            return this.f26418b;
        }

        public final Long c() {
            return this.f26419c;
        }

        public final int d() {
            return this.f26417a;
        }

        public final long e() {
            return this.f26418b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f26417a == aVar.f26417a && this.f26418b == aVar.f26418b && kotlin.jvm.internal.r.b(this.f26419c, aVar.f26419c)) {
                return true;
            }
            return false;
        }

        public final Long f() {
            return this.f26419c;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = ((Integer.hashCode(this.f26417a) * 31) + Long.hashCode(this.f26418b)) * 31;
            Long l10 = this.f26419c;
            if (l10 == null) {
                hashCode = 0;
            } else {
                hashCode = l10.hashCode();
            }
            return hashCode2 + hashCode;
        }

        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.f26417a + ", currentTime=" + this.f26418b + ", currentTimeThreshold=" + this.f26419c + ')';
        }

        public final a a(int i10, long j10, Long l10) {
            return new a(i10, j10, l10);
        }

        public static /* synthetic */ a a(a aVar, int i10, long j10, Long l10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.f26417a;
            }
            if ((i11 & 2) != 0) {
                j10 = aVar.f26418b;
            }
            if ((i11 & 4) != 0) {
                l10 = aVar.f26419c;
            }
            return aVar.a(i10, j10, l10);
        }

        public final void a(int i10) {
            this.f26417a = i10;
        }

        public final void a(long j10) {
            this.f26418b = j10;
        }

        public final void a(Long l10) {
            this.f26419c = l10;
        }
    }

    public nt(q9 currentTimeProvider, fi serviceDataRepository) {
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(serviceDataRepository, "serviceDataRepository");
        this.f26414a = currentTimeProvider;
        this.f26415b = serviceDataRepository;
        this.f26416c = new LinkedHashMap();
    }

    private final a c(String str) {
        return new a(this.f26415b.a(str), this.f26414a.a(), this.f26415b.b(str));
    }

    @Override // com.ironsource.gf
    public l8 a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kt ktVar = this.f26416c.get(identifier);
        if (ktVar != null && a(ktVar, identifier)) {
            return new l8(true, n8.ShowCount);
        }
        return new l8(false, null, 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r4 >= r6) goto L15;
     */
    @Override // com.ironsource.gf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.r.g(r9, r0)
            java.util.Map<java.lang.String, com.ironsource.kt> r0 = r8.f26416c
            java.lang.Object r0 = r0.get(r9)
            com.ironsource.kt r0 = (com.ironsource.kt) r0
            if (r0 != 0) goto L10
            return
        L10:
            com.ironsource.nt$a r1 = r8.c(r9)
            int r2 = r1.d()
            r3 = 1
            if (r2 == 0) goto L30
            long r4 = r1.e()
            java.lang.Long r2 = r1.f()
            if (r2 == 0) goto L2a
            long r6 = r2.longValue()
            goto L2c
        L2a:
            r6 = 0
        L2c:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L47
        L30:
            long r4 = r1.e()
            com.ironsource.m8 r0 = r0.b()
            r2 = 0
            long r6 = com.ironsource.m8.a(r0, r2, r3, r2)
            long r4 = r4 + r6
            com.ironsource.fi r0 = r8.f26415b
            r0.a(r4, r9)
            r0 = 0
            r1.a(r0)
        L47:
            int r0 = r1.d()
            int r0 = r0 + r3
            r1.a(r0)
            com.ironsource.fi r0 = r8.f26415b
            int r1 = r1.d()
            r0.a(r1, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.nt.b(java.lang.String):void");
    }

    @Override // com.ironsource.gf.a
    public Object a(String identifier, n8 cappingType, ef cappingConfig) {
        Object a10;
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        kotlin.jvm.internal.r.g(cappingConfig, "cappingConfig");
        Object c10 = cappingConfig.c();
        if (xj.p.h(c10)) {
            kt ktVar = (kt) c10;
            if (ktVar != null) {
                this.f26416c.put(identifier, ktVar);
            }
        } else {
            Throwable e10 = xj.p.e(c10);
            if (e10 != null) {
                a10 = xj.q.a(e10);
                return xj.p.b(a10);
            }
        }
        a10 = xj.e0.f54843a;
        return xj.p.b(a10);
    }

    public final Map<String, kt> a() {
        return this.f26416c;
    }

    private final boolean a(kt ktVar, String str) {
        a c10 = c(str);
        Long f10 = c10.f();
        if (f10 != null) {
            return c10.d() >= ktVar.a() && this.f26414a.a() < f10.longValue();
        }
        return false;
    }
}
