package gm;

import java.util.Enumeration;
import ol.c;
import ol.d;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private w f43998a;

    private a(w wVar) {
        this.f43998a = wVar;
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(w.t(obj));
        }
        return null;
    }

    private d i(int i10, int i11) {
        Enumeration w10 = this.f43998a.w();
        while (w10.hasMoreElements()) {
            c cVar = (c) w10.nextElement();
            if (cVar instanceof b0) {
                b0 b0Var = (b0) cVar;
                if (b0Var.E(i10)) {
                    if (i11 < 0) {
                        return b0Var.x().d();
                    }
                    return b0Var.v(true, i11);
                }
            }
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        return this.f43998a;
    }

    public d j() {
        return i(0, -1);
    }

    public org.bouncycastle.asn1.c k() {
        return (org.bouncycastle.asn1.c) i(1, 3);
    }
}
