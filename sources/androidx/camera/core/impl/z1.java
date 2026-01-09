package androidx.camera.core.impl;
/* compiled from: RestrictedCameraInfo.java */
/* loaded from: classes.dex */
public class z1 extends s0 {

    /* renamed from: b  reason: collision with root package name */
    private final w f3145b;

    /* renamed from: c  reason: collision with root package name */
    private final c2 f3146c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3147d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3148e;

    /* renamed from: f  reason: collision with root package name */
    private final q f3149f;

    public z1(w wVar, q qVar) {
        super(wVar);
        this.f3147d = false;
        this.f3148e = false;
        this.f3145b = wVar;
        this.f3149f = qVar;
        this.f3146c = qVar.X(null);
        n(qVar.L());
        m(qVar.S());
    }

    @Override // androidx.camera.core.impl.s0, androidx.camera.core.impl.w
    public w i() {
        return this.f3145b;
    }

    public q l() {
        return this.f3149f;
    }

    public void m(boolean z10) {
        this.f3148e = z10;
    }

    public void n(boolean z10) {
        this.f3147d = z10;
    }
}
