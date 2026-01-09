package androidx.camera.core.impl;

import androidx.camera.core.c2;
/* compiled from: TimeoutRetryPolicy.java */
/* loaded from: classes.dex */
public final class j2 implements androidx.camera.core.c2 {

    /* renamed from: d  reason: collision with root package name */
    private final long f2987d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.camera.core.c2 f2988e;

    public j2(long j10, androidx.camera.core.c2 c2Var) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "Timeout must be non-negative.");
        this.f2987d = j10;
        this.f2988e = c2Var;
    }

    @Override // androidx.camera.core.c2
    public long a() {
        return this.f2987d;
    }

    @Override // androidx.camera.core.c2
    public c2.c b(c2.b bVar) {
        c2.c b10 = this.f2988e.b(bVar);
        if (a() > 0 && bVar.b() >= a() - b10.b()) {
            return c2.c.f2732d;
        }
        return b10;
    }
}
