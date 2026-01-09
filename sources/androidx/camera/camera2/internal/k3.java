package androidx.camera.camera2.internal;
/* compiled from: ExposureStateImpl.java */
/* loaded from: classes.dex */
class k3 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2358a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final q.c0 f2359b;

    /* renamed from: c  reason: collision with root package name */
    private int f2360c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k3(q.c0 c0Var, int i10) {
        this.f2359b = c0Var;
        this.f2360c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f2358a) {
            i10 = this.f2360c;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i10) {
        synchronized (this.f2358a) {
            this.f2360c = i10;
        }
    }
}
