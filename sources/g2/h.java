package g2;

import i2.u;
import kotlin.jvm.internal.r;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class h extends c<Boolean> {

    /* renamed from: b  reason: collision with root package name */
    private final int f42742b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(h2.h<Boolean> tracker) {
        super(tracker);
        r.g(tracker, "tracker");
        this.f42742b = 9;
    }

    @Override // g2.c
    public int b() {
        return this.f42742b;
    }

    @Override // g2.c
    public boolean c(u workSpec) {
        r.g(workSpec, "workSpec");
        return workSpec.f44800j.i();
    }

    @Override // g2.c
    public /* bridge */ /* synthetic */ boolean e(Boolean bool) {
        return g(bool.booleanValue());
    }

    public boolean g(boolean z10) {
        return !z10;
    }
}
