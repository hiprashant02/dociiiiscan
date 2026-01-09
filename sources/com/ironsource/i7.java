package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public abstract class i7 {

    /* renamed from: c  reason: collision with root package name */
    public static final a f24774c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final b f24775a;

    /* renamed from: b  reason: collision with root package name */
    private final j6 f24776b;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: com.ironsource.i7$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0403a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f24777a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.TIMED_LOAD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.TIMED_SHOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f24777a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final i7 a(o1 adTools, w6 bannerContainer, b config, j6 bannerAdProperties, j7 bannerStrategyListener, n6 createBannerAdUnitFactory) {
            kotlin.jvm.internal.r.g(adTools, "adTools");
            kotlin.jvm.internal.r.g(bannerContainer, "bannerContainer");
            kotlin.jvm.internal.r.g(config, "config");
            kotlin.jvm.internal.r.g(bannerAdProperties, "bannerAdProperties");
            kotlin.jvm.internal.r.g(bannerStrategyListener, "bannerStrategyListener");
            kotlin.jvm.internal.r.g(createBannerAdUnitFactory, "createBannerAdUnitFactory");
            int i10 = C0403a.f24777a[config.e().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return new xu(adTools, bannerContainer, config, bannerAdProperties, bannerStrategyListener, createBannerAdUnitFactory);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new wu(adTools, bannerContainer, config, bannerAdProperties, bannerStrategyListener, createBannerAdUnitFactory);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f24778a;

        /* renamed from: b  reason: collision with root package name */
        private final long f24779b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f24780c;

        public b(c strategyType, long j10, boolean z10) {
            kotlin.jvm.internal.r.g(strategyType, "strategyType");
            this.f24778a = strategyType;
            this.f24779b = j10;
            this.f24780c = z10;
        }

        public static /* synthetic */ b a(b bVar, c cVar, long j10, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = bVar.f24778a;
            }
            if ((i10 & 2) != 0) {
                j10 = bVar.f24779b;
            }
            if ((i10 & 4) != 0) {
                z10 = bVar.f24780c;
            }
            return bVar.a(cVar, j10, z10);
        }

        public final long b() {
            return this.f24779b;
        }

        public final boolean c() {
            return this.f24780c;
        }

        public final long d() {
            return this.f24779b;
        }

        public final c e() {
            return this.f24778a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f24778a == bVar.f24778a && this.f24779b == bVar.f24779b && this.f24780c == bVar.f24780c) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            return this.f24780c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = ((this.f24778a.hashCode() * 31) + Long.hashCode(this.f24779b)) * 31;
            boolean z10 = this.f24780c;
            int i10 = z10;
            if (z10 != 0) {
                i10 = 1;
            }
            return hashCode + i10;
        }

        public String toString() {
            return "Config(strategyType=" + this.f24778a + ", refreshInterval=" + this.f24779b + ", isAutoRefreshEnabled=" + this.f24780c + ')';
        }

        public final b a(c strategyType, long j10, boolean z10) {
            kotlin.jvm.internal.r.g(strategyType, "strategyType");
            return new b(strategyType, j10, z10);
        }

        public final c a() {
            return this.f24778a;
        }
    }

    /* loaded from: classes4.dex */
    public enum c {
        TIMED_LOAD,
        TIMED_SHOW
    }

    public i7(b config, j6 bannerAdProperties) {
        kotlin.jvm.internal.r.g(config, "config");
        kotlin.jvm.internal.r.g(bannerAdProperties, "bannerAdProperties");
        this.f24775a = config;
        this.f24776b = bannerAdProperties;
    }

    public abstract void c();

    /* JADX INFO: Access modifiers changed from: protected */
    public final long d() {
        Long i10 = this.f24776b.i();
        if (i10 != null) {
            return i10.longValue();
        }
        return this.f24775a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean e() {
        Boolean h10 = this.f24776b.h();
        if (h10 != null) {
            return h10.booleanValue();
        }
        return this.f24775a.f();
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();
}
