package q1;

import u1.j;
/* compiled from: AutoClosingRoomOpenHelperFactory.kt */
/* loaded from: classes.dex */
public final class e implements j.c {

    /* renamed from: a  reason: collision with root package name */
    private final j.c f50772a;

    /* renamed from: b  reason: collision with root package name */
    private final c f50773b;

    public e(j.c delegate, c autoCloser) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
        this.f50772a = delegate;
        this.f50773b = autoCloser;
    }

    @Override // u1.j.c
    /* renamed from: b */
    public d a(j.b configuration) {
        kotlin.jvm.internal.r.g(configuration, "configuration");
        return new d(this.f50772a.a(configuration), this.f50773b);
    }
}
