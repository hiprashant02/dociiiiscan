package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class s0 implements pv {

    /* renamed from: a  reason: collision with root package name */
    private final String f26965a;

    /* renamed from: b  reason: collision with root package name */
    private final vi f26966b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f26967c;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f26968a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.r();
        }
    }

    /* loaded from: classes4.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f26969a = new b();

        b() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.o();
        }
    }

    /* loaded from: classes4.dex */
    static final class c extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f26970a = new c();

        c() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.n();
        }
    }

    /* loaded from: classes4.dex */
    static final class d extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f26971a = new d();

        d() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.q();
        }
    }

    /* loaded from: classes4.dex */
    static final class e extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final e f26972a = new e();

        e() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.o();
        }
    }

    /* loaded from: classes4.dex */
    static final class f extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final f f26973a = new f();

        f() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.g();
        }
    }

    public s0(String adm, vi viVar, boolean z10) {
        kotlin.jvm.internal.r.g(adm, "adm");
        this.f26965a = adm;
        this.f26966b = viVar;
        this.f26967c = z10;
    }

    @Override // com.ironsource.pv
    public void a() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        a(this.f26967c, a.f26968a);
        boolean z14 = true;
        if (this.f26966b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(z10, b.f26969a);
        vi viVar = this.f26966b;
        if (viVar != null) {
            if (viVar.c() == xi.NonBidder) {
                if (this.f26965a.length() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                a(z13, c.f26970a);
            }
            if (viVar.c() == xi.Bidder) {
                if (this.f26965a.length() > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                a(z12, d.f26971a);
            }
            if (viVar.c() != xi.NotSupported) {
                z11 = true;
            } else {
                z11 = false;
            }
            a(z11, e.f26972a);
            if (viVar.b().length() <= 0) {
                z14 = false;
            }
            a(z14, f.f26973a);
        }
    }
}
