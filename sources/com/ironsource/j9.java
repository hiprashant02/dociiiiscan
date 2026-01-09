package com.ironsource;
/* loaded from: classes4.dex */
public interface j9 {

    /* loaded from: classes4.dex */
    public static final class a implements j9 {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f24926a;

        public a(boolean z10) {
            this.f24926a = z10;
        }

        @Override // com.ironsource.j9
        public void a() {
            mh.a(fr.f24404x, new hh().a(cc.f23852y, Boolean.valueOf(this.f24926a)).a());
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements j9 {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f24927a;

        /* renamed from: b  reason: collision with root package name */
        private final long f24928b;

        /* renamed from: c  reason: collision with root package name */
        private final q9 f24929c;

        public b(boolean z10, long j10, q9 currentTimeProvider) {
            kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
            this.f24927a = z10;
            this.f24928b = j10;
            this.f24929c = currentTimeProvider;
        }

        @Override // com.ironsource.j9
        public void a() {
            hh a10 = new hh().a(cc.f23852y, Boolean.valueOf(this.f24927a));
            if (this.f24928b > 0) {
                a10.a(cc.B, Long.valueOf(this.f24929c.a() - this.f24928b));
            }
            mh.a(fr.f24403w, a10.a());
        }

        public final q9 b() {
            return this.f24929c;
        }
    }

    void a();
}
