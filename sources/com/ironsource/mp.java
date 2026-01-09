package com.ironsource;
/* loaded from: classes4.dex */
public class mp {

    /* renamed from: a  reason: collision with root package name */
    private boolean f26130a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f26131b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f26132c;

    /* renamed from: d  reason: collision with root package name */
    private qp f26133d;

    /* renamed from: e  reason: collision with root package name */
    private int f26134e;

    /* renamed from: f  reason: collision with root package name */
    private int f26135f;

    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f26136a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f26137b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f26138c = false;

        /* renamed from: d  reason: collision with root package name */
        private qp f26139d = null;

        /* renamed from: e  reason: collision with root package name */
        private int f26140e = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f26141f = 0;

        public b a(boolean z10) {
            this.f26136a = z10;
            return this;
        }

        public b a(boolean z10, int i10) {
            this.f26138c = z10;
            this.f26141f = i10;
            return this;
        }

        public b a(boolean z10, qp qpVar, int i10) {
            this.f26137b = z10;
            if (qpVar == null) {
                qpVar = qp.PER_DAY;
            }
            this.f26139d = qpVar;
            this.f26140e = i10;
            return this;
        }

        public mp a() {
            return new mp(this.f26136a, this.f26137b, this.f26138c, this.f26139d, this.f26140e, this.f26141f);
        }
    }

    private mp(boolean z10, boolean z11, boolean z12, qp qpVar, int i10, int i11) {
        this.f26130a = z10;
        this.f26131b = z11;
        this.f26132c = z12;
        this.f26133d = qpVar;
        this.f26134e = i10;
        this.f26135f = i11;
    }

    public qp a() {
        return this.f26133d;
    }

    public int b() {
        return this.f26134e;
    }

    public int c() {
        return this.f26135f;
    }

    public boolean d() {
        return this.f26131b;
    }

    public boolean e() {
        return this.f26130a;
    }

    public boolean f() {
        return this.f26132c;
    }
}
