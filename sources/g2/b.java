package g2;

import i2.u;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class b extends c<Boolean> {

    /* renamed from: b  reason: collision with root package name */
    private final int f42725b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h2.c tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42725b = 5;
    }

    @Override // g2.c
    public int b() {
        return this.f42725b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        return workSpec.f44800j.f();
    }

    @Override // g2.c
    public /* bridge */ /* synthetic */ boolean e(Boolean bool) {
        return g(bool.booleanValue());
    }

    public boolean g(boolean z10) {
        return !z10;
    }
}
