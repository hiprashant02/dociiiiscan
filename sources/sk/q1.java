package sk;
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public class q1 extends v1 implements v {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f52568c;

    public q1(o1 o1Var) {
        super(true);
        h0(o1Var);
        this.f52568c = M0();
    }

    private final boolean M0() {
        t tVar;
        v1 z10;
        t tVar2;
        s Z = Z();
        if (Z instanceof t) {
            tVar = (t) Z;
        } else {
            tVar = null;
        }
        if (tVar != null && (z10 = tVar.z()) != null) {
            while (!z10.W()) {
                s Z2 = z10.Z();
                if (Z2 instanceof t) {
                    tVar2 = (t) Z2;
                } else {
                    tVar2 = null;
                }
                if (tVar2 != null) {
                    z10 = tVar2.z();
                    if (z10 == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // sk.v1
    public boolean W() {
        return this.f52568c;
    }

    @Override // sk.v1
    public boolean X() {
        return true;
    }
}
