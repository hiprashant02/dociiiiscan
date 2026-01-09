package com.ironsource;
/* loaded from: classes4.dex */
public final class s8 {

    /* renamed from: a  reason: collision with root package name */
    private final zq f27051a;

    /* renamed from: b  reason: collision with root package name */
    private final nj f27052b;

    /* renamed from: c  reason: collision with root package name */
    private final u6 f27053c;

    /* renamed from: d  reason: collision with root package name */
    private final sm f27054d;

    /* renamed from: e  reason: collision with root package name */
    private final a4 f27055e;

    /* renamed from: f  reason: collision with root package name */
    private final qu f27056f;

    /* renamed from: g  reason: collision with root package name */
    private final g1 f27057g;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private zq f27058a;

        /* renamed from: b  reason: collision with root package name */
        private nj f27059b;

        /* renamed from: c  reason: collision with root package name */
        private u6 f27060c;

        /* renamed from: d  reason: collision with root package name */
        private sm f27061d;

        /* renamed from: e  reason: collision with root package name */
        private a4 f27062e;

        /* renamed from: f  reason: collision with root package name */
        private qu f27063f;

        /* renamed from: g  reason: collision with root package name */
        private g1 f27064g;

        public a() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public final a a(a4 a4Var) {
            this.f27062e = a4Var;
            return this;
        }

        public final a b(qu quVar) {
            this.f27063f = quVar;
            return this;
        }

        public final nj c() {
            return this.f27059b;
        }

        public final u6 d() {
            return this.f27060c;
        }

        public final sm e() {
            return this.f27061d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (kotlin.jvm.internal.r.b(this.f27058a, aVar.f27058a) && kotlin.jvm.internal.r.b(this.f27059b, aVar.f27059b) && kotlin.jvm.internal.r.b(this.f27060c, aVar.f27060c) && kotlin.jvm.internal.r.b(this.f27061d, aVar.f27061d) && kotlin.jvm.internal.r.b(this.f27062e, aVar.f27062e) && kotlin.jvm.internal.r.b(this.f27063f, aVar.f27063f) && kotlin.jvm.internal.r.b(this.f27064g, aVar.f27064g)) {
                return true;
            }
            return false;
        }

        public final a4 f() {
            return this.f27062e;
        }

        public final qu g() {
            return this.f27063f;
        }

        public final g1 h() {
            return this.f27064g;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int hashCode6;
            zq zqVar = this.f27058a;
            int i10 = 0;
            if (zqVar == null) {
                hashCode = 0;
            } else {
                hashCode = zqVar.hashCode();
            }
            int i11 = hashCode * 31;
            nj njVar = this.f27059b;
            if (njVar == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = njVar.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            u6 u6Var = this.f27060c;
            if (u6Var == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = u6Var.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            sm smVar = this.f27061d;
            if (smVar == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = smVar.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            a4 a4Var = this.f27062e;
            if (a4Var == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = a4Var.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            qu quVar = this.f27063f;
            if (quVar == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = quVar.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            g1 g1Var = this.f27064g;
            if (g1Var != null) {
                i10 = g1Var.hashCode();
            }
            return i16 + i10;
        }

        public final g1 i() {
            return this.f27064g;
        }

        public final a4 j() {
            return this.f27062e;
        }

        public final u6 k() {
            return this.f27060c;
        }

        public final nj l() {
            return this.f27059b;
        }

        public final sm m() {
            return this.f27061d;
        }

        public final zq n() {
            return this.f27058a;
        }

        public final qu o() {
            return this.f27063f;
        }

        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.f27058a + ", interstitialConfigurations=" + this.f27059b + ", bannerConfigurations=" + this.f27060c + ", nativeAdConfigurations=" + this.f27061d + ", applicationConfigurations=" + this.f27062e + ", testSuiteSettings=" + this.f27063f + ", adQualityConfigurations=" + this.f27064g + ')';
        }

        public a(zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var) {
            this.f27058a = zqVar;
            this.f27059b = njVar;
            this.f27060c = u6Var;
            this.f27061d = smVar;
            this.f27062e = a4Var;
            this.f27063f = quVar;
            this.f27064g = g1Var;
        }

        public final a a(g1 g1Var) {
            this.f27064g = g1Var;
            return this;
        }

        public final zq b() {
            return this.f27058a;
        }

        public /* synthetic */ a(zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? null : zqVar, (i10 & 2) != 0 ? null : njVar, (i10 & 4) != 0 ? null : u6Var, (i10 & 8) != 0 ? null : smVar, (i10 & 16) != 0 ? null : a4Var, (i10 & 32) != 0 ? null : quVar, (i10 & 64) != 0 ? null : g1Var);
        }

        public final a a(nj njVar) {
            this.f27059b = njVar;
            return this;
        }

        public final void b(a4 a4Var) {
            this.f27062e = a4Var;
        }

        public static /* synthetic */ a a(a aVar, zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                zqVar = aVar.f27058a;
            }
            if ((i10 & 2) != 0) {
                njVar = aVar.f27059b;
            }
            nj njVar2 = njVar;
            if ((i10 & 4) != 0) {
                u6Var = aVar.f27060c;
            }
            u6 u6Var2 = u6Var;
            if ((i10 & 8) != 0) {
                smVar = aVar.f27061d;
            }
            sm smVar2 = smVar;
            if ((i10 & 16) != 0) {
                a4Var = aVar.f27062e;
            }
            a4 a4Var2 = a4Var;
            if ((i10 & 32) != 0) {
                quVar = aVar.f27063f;
            }
            qu quVar2 = quVar;
            if ((i10 & 64) != 0) {
                g1Var = aVar.f27064g;
            }
            return aVar.a(zqVar, njVar2, u6Var2, smVar2, a4Var2, quVar2, g1Var);
        }

        public final void b(g1 g1Var) {
            this.f27064g = g1Var;
        }

        public final a a(sm smVar) {
            this.f27061d = smVar;
            return this;
        }

        public final void b(nj njVar) {
            this.f27059b = njVar;
        }

        public final a a(u6 u6Var) {
            this.f27060c = u6Var;
            return this;
        }

        public final void b(sm smVar) {
            this.f27061d = smVar;
        }

        public final a a(zq zqVar) {
            this.f27058a = zqVar;
            return this;
        }

        public final void b(u6 u6Var) {
            this.f27060c = u6Var;
        }

        public final a a(zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var) {
            return new a(zqVar, njVar, u6Var, smVar, a4Var, quVar, g1Var);
        }

        public final void b(zq zqVar) {
            this.f27058a = zqVar;
        }

        public final s8 a() {
            return new s8(this.f27058a, this.f27059b, this.f27060c, this.f27061d, this.f27062e, this.f27063f, this.f27064g, null);
        }

        public final void a(qu quVar) {
            this.f27063f = quVar;
        }
    }

    private s8(zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var) {
        this.f27051a = zqVar;
        this.f27052b = njVar;
        this.f27053c = u6Var;
        this.f27054d = smVar;
        this.f27055e = a4Var;
        this.f27056f = quVar;
        this.f27057g = g1Var;
    }

    public final g1 a() {
        return this.f27057g;
    }

    public final a4 b() {
        return this.f27055e;
    }

    public final u6 c() {
        return this.f27053c;
    }

    public final nj d() {
        return this.f27052b;
    }

    public final sm e() {
        return this.f27054d;
    }

    public final zq f() {
        return this.f27051a;
    }

    public final qu g() {
        return this.f27056f;
    }

    public String toString() {
        return "configurations(\n" + this.f27051a + '\n' + this.f27052b + '\n' + this.f27053c + '\n' + this.f27054d + ')';
    }

    public /* synthetic */ s8(zq zqVar, nj njVar, u6 u6Var, sm smVar, a4 a4Var, qu quVar, g1 g1Var, kotlin.jvm.internal.j jVar) {
        this(zqVar, njVar, u6Var, smVar, a4Var, quVar, g1Var);
    }
}
