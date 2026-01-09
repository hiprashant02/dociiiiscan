package com.ironsource;
/* loaded from: classes4.dex */
public abstract class hp {

    /* renamed from: a  reason: collision with root package name */
    private ip f24705a;

    /* renamed from: b  reason: collision with root package name */
    private long f24706b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24707c;

    public hp() {
        this(false, 1, null);
    }

    public final ip a() {
        return this.f24705a;
    }

    public abstract String b();

    public final long c() {
        return this.f24706b;
    }

    public final boolean d() {
        return this.f24707c;
    }

    public hp(boolean z10) {
        this.f24707c = z10;
    }

    public final void a(ip ipVar) {
        this.f24705a = ipVar;
    }

    public /* synthetic */ hp(boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public final void a(boolean z10) {
        this.f24707c = z10;
        if (!z10) {
            ip ipVar = this.f24705a;
            if (ipVar != null) {
                ipVar.b(this);
                return;
            }
            return;
        }
        this.f24706b = System.currentTimeMillis();
        ip ipVar2 = this.f24705a;
        if (ipVar2 != null) {
            ipVar2.a(this);
        }
    }
}
