package gn;
/* loaded from: classes5.dex */
public class a {
    public static boolean a(c cVar) {
        return b(cVar.j());
    }

    public static boolean b(hn.a aVar) {
        if (aVar.a() > 1 && aVar.b().equals(b.f44027c) && (aVar instanceof hn.f)) {
            return true;
        }
        return false;
    }

    public static boolean c(c cVar) {
        return d(cVar.j());
    }

    public static boolean d(hn.a aVar) {
        if (aVar.a() == 1) {
            return true;
        }
        return false;
    }

    public static void e(d[] dVarArr, int i10, int i11, d dVar) {
        d[] dVarArr2 = new d[i11];
        int i12 = 0;
        dVarArr2[0] = dVarArr[i10];
        while (true) {
            i12++;
            if (i12 >= i11) {
                break;
            }
            dVarArr2[i12] = dVarArr2[i12 - 1].h(dVarArr[i10 + i12]);
        }
        int i13 = i12 - 1;
        if (dVar != null) {
            dVarArr2[i13] = dVarArr2[i13].h(dVar);
        }
        d e10 = dVarArr2[i13].e();
        while (i13 > 0) {
            int i14 = i13 - 1;
            int i15 = i13 + i10;
            d dVar2 = dVarArr[i15];
            dVarArr[i15] = dVarArr2[i14].h(e10);
            e10 = e10.h(dVar2);
            i13 = i14;
        }
        dVarArr[i10] = e10;
    }
}
