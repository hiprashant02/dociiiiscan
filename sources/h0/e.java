package h0;

import android.graphics.Rect;
import android.util.Size;
import f0.n0;
import java.util.UUID;
import y.m;
/* compiled from: OutConfig.java */
/* loaded from: classes.dex */
public abstract class e {
    public static e h(int i10, int i11, Rect rect, Size size, int i12, boolean z10) {
        return i(i10, i11, rect, size, i12, z10, false);
    }

    public static e i(int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        return new b(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }

    public static e j(n0 n0Var) {
        return h(n0Var.t(), n0Var.p(), n0Var.n(), m.f(n0Var.n(), n0Var.q()), n0Var.q(), n0Var.w());
    }

    public abstract Rect a();

    public abstract int b();

    public abstract int c();

    public abstract Size d();

    public abstract int e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract UUID f();

    public abstract boolean g();

    public abstract boolean k();
}
