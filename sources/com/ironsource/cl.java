package com.ironsource;
/* loaded from: classes4.dex */
public abstract class cl {

    /* renamed from: a  reason: collision with root package name */
    private final o1 f23878a;

    /* renamed from: b  reason: collision with root package name */
    private String f23879b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f23880c;

    public cl(o1 adTools) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        this.f23878a = adTools;
        this.f23879b = "";
    }

    public final o1 a() {
        return this.f23878a;
    }

    public final String b() {
        return this.f23879b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean c() {
        return this.f23880c;
    }

    public abstract boolean d();

    public final void a(f1 adProperties) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        this.f23878a.e().a(new c2(this.f23878a, adProperties, null, 4, null));
    }

    public final void b(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        this.f23878a.e(callback);
    }

    public final void a(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        this.f23878a.d(runnable);
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f23879b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(boolean z10) {
        this.f23880c = z10;
    }
}
