package com.ironsource;

import com.ironsource.gf;
import kotlin.NoWhenBranchMatchedException;
import xj.p;
/* loaded from: classes4.dex */
public final class j8 implements gf, gf.a {

    /* renamed from: a  reason: collision with root package name */
    private final ap f24923a;

    /* renamed from: b  reason: collision with root package name */
    private final nt f24924b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24925a;

        static {
            int[] iArr = new int[n8.values().length];
            try {
                iArr[n8.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n8.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n8.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24925a = iArr;
        }
    }

    public j8() {
        this(null, null, null, 7, null);
    }

    @Override // com.ironsource.gf
    public synchronized l8 a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        l8 a10 = this.f24923a.a(identifier);
        if (a10.d()) {
            return a10;
        }
        return this.f24924b.a(identifier);
    }

    @Override // com.ironsource.gf.a
    public synchronized void b(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f24923a.b(identifier);
        this.f24924b.b(identifier);
    }

    public j8(q9 currentTimeProvider, zf pacingDataRepository, fi showCountDataRepository) {
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(pacingDataRepository, "pacingDataRepository");
        kotlin.jvm.internal.r.g(showCountDataRepository, "showCountDataRepository");
        this.f24923a = new ap(currentTimeProvider, pacingDataRepository);
        this.f24924b = new nt(currentTimeProvider, showCountDataRepository);
    }

    @Override // com.ironsource.gf.a
    public synchronized Object a(String identifier, n8 cappingType, ef cappingConfig) {
        Object a10;
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        kotlin.jvm.internal.r.g(cappingConfig, "cappingConfig");
        int i10 = a.f24925a[cappingType.ordinal()];
        if (i10 == 1) {
            a10 = this.f24923a.a(identifier, cappingType, cappingConfig);
        } else if (i10 == 2) {
            a10 = this.f24924b.a(identifier, cappingType, cappingConfig);
        } else if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            p.a aVar = xj.p.f54856b;
            a10 = xj.p.b(xj.e0.f54843a);
        }
        return a10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ j8(com.ironsource.q9 r8, com.ironsource.zf r9, com.ironsource.fi r10, int r11, kotlin.jvm.internal.j r12) {
        /*
            r7 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L9
            com.ironsource.q9$a r8 = new com.ironsource.q9$a
            r8.<init>()
        L9:
            r12 = r11 & 2
            java.lang.String r0 = "getInstance().applicationContext"
            if (r12 == 0) goto L2a
            com.ironsource.bp r9 = new com.ironsource.bp
            com.ironsource.ht r12 = new com.ironsource.ht
            com.ironsource.environment.ContextProvider r1 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r1.getApplicationContext()
            kotlin.jvm.internal.r.f(r2, r0)
            java.lang.String r3 = "pacing_service"
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r9.<init>(r12)
        L2a:
            r11 = r11 & 4
            if (r11 == 0) goto L49
            com.ironsource.lt r10 = new com.ironsource.lt
            com.ironsource.ht r11 = new com.ironsource.ht
            com.ironsource.environment.ContextProvider r12 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r12.getApplicationContext()
            kotlin.jvm.internal.r.f(r2, r0)
            java.lang.String r3 = "capping_service"
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r10.<init>(r11)
        L49:
            r7.<init>(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.j8.<init>(com.ironsource.q9, com.ironsource.zf, com.ironsource.fi, int, kotlin.jvm.internal.j):void");
    }
}
