package im;

import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class b extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private x f45188a;

    private b(x xVar) {
        this.f45188a = xVar;
    }

    public static b i(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(x.s(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        return this.f45188a;
    }

    public a h() {
        if (this.f45188a.size() == 0) {
            return null;
        }
        return a.h(this.f45188a.u(0));
    }

    public a[] j() {
        int size = this.f45188a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.h(this.f45188a.u(i10));
        }
        return aVarArr;
    }

    public boolean k() {
        if (this.f45188a.size() > 1) {
            return true;
        }
        return false;
    }

    public int size() {
        return this.f45188a.size();
    }
}
