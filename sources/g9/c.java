package g9;

import com.facebook.soloader.z;
/* compiled from: CompositeRecoveryStrategy.java */
/* loaded from: classes2.dex */
public class c implements f {

    /* renamed from: a  reason: collision with root package name */
    private final f[] f43744a;

    /* renamed from: b  reason: collision with root package name */
    private int f43745b = 0;

    public c(f... fVarArr) {
        this.f43744a = fVarArr;
    }

    @Override // g9.f
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, z[] zVarArr) {
        int i10;
        f[] fVarArr;
        do {
            i10 = this.f43745b;
            fVarArr = this.f43744a;
            if (i10 < fVarArr.length) {
                this.f43745b = i10 + 1;
            } else {
                return false;
            }
        } while (!fVarArr[i10].a(unsatisfiedLinkError, zVarArr));
        return true;
    }
}
