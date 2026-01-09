package zk;

import kotlinx.coroutines.scheduling.CoroutineScheduler;
import sk.e1;
/* compiled from: Dispatcher.kt */
/* loaded from: classes5.dex */
public class e extends e1 {

    /* renamed from: d  reason: collision with root package name */
    private final int f56810d;

    /* renamed from: e  reason: collision with root package name */
    private final int f56811e;

    /* renamed from: f  reason: collision with root package name */
    private final long f56812f;

    /* renamed from: g  reason: collision with root package name */
    private final String f56813g;

    /* renamed from: h  reason: collision with root package name */
    private CoroutineScheduler f56814h = G0();

    public e(int i10, int i11, long j10, String str) {
        this.f56810d = i10;
        this.f56811e = i11;
        this.f56812f = j10;
        this.f56813g = str;
    }

    private final CoroutineScheduler G0() {
        return new CoroutineScheduler(this.f56810d, this.f56811e, this.f56812f, this.f56813g);
    }

    public final void I0(Runnable runnable, h hVar, boolean z10) {
        this.f56814h.n(runnable, hVar, z10);
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        CoroutineScheduler.q(this.f56814h, runnable, null, false, 6, null);
    }

    @Override // sk.d0
    public void u0(bk.i iVar, Runnable runnable) {
        CoroutineScheduler.q(this.f56814h, runnable, null, true, 2, null);
    }
}
