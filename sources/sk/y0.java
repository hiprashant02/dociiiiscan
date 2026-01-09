package sk;
/* compiled from: EventLoop.common.kt */
/* loaded from: classes5.dex */
public abstract class y0 extends d0 {

    /* renamed from: c  reason: collision with root package name */
    private long f52609c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52610d;

    /* renamed from: e  reason: collision with root package name */
    private yj.h<r0<?>> f52611e;

    public static /* synthetic */ void I0(y0 y0Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            y0Var.G0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    private final long R0(boolean z10) {
        if (z10) {
            return 4294967296L;
        }
        return 1L;
    }

    public static /* synthetic */ void a1(y0 y0Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            y0Var.Z0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public final void G0(boolean z10) {
        long R0 = this.f52609c - R0(z10);
        this.f52609c = R0;
        if (R0 <= 0 && this.f52610d) {
            shutdown();
        }
    }

    public final void T0(r0<?> r0Var) {
        yj.h<r0<?>> hVar = this.f52611e;
        if (hVar == null) {
            hVar = new yj.h<>();
            this.f52611e = hVar;
        }
        hVar.addLast(r0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long X0() {
        yj.h<r0<?>> hVar = this.f52611e;
        if (hVar == null || hVar.isEmpty()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final void Z0(boolean z10) {
        this.f52609c += R0(z10);
        if (!z10) {
            this.f52610d = true;
        }
    }

    public final boolean b1() {
        if (this.f52609c >= R0(true)) {
            return true;
        }
        return false;
    }

    public final boolean e1() {
        yj.h<r0<?>> hVar = this.f52611e;
        if (hVar != null) {
            return hVar.isEmpty();
        }
        return true;
    }

    public long f1() {
        if (!k1()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final boolean k1() {
        r0<?> m10;
        yj.h<r0<?>> hVar = this.f52611e;
        if (hVar == null || (m10 = hVar.m()) == null) {
            return false;
        }
        m10.run();
        return true;
    }

    public boolean m1() {
        return false;
    }

    public void shutdown() {
    }
}
