package g5;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class u7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z7 f43514a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f43515b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f43516c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.k3 f43517d;

    public /* synthetic */ u7(z7 z7Var, boolean z10, AtomicBoolean atomicBoolean, com.cv.lufick.common.helper.k3 k3Var) {
        this.f43514a = z7Var;
        this.f43515b = z10;
        this.f43516c = atomicBoolean;
        this.f43517d = k3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f43514a.i(this.f43515b, this.f43516c, this.f43517d);
    }
}
