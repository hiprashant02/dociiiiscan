package jm;

import im.d;
import java.util.Enumeration;
import java.util.Hashtable;
/* loaded from: classes5.dex */
public abstract class a implements d {
    private int d(ol.c cVar) {
        return c.d(cVar).hashCode();
    }

    public static Hashtable e(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    private boolean f(boolean z10, im.b bVar, im.b[] bVarArr) {
        if (z10) {
            for (int length = bVarArr.length - 1; length >= 0; length--) {
                im.b bVar2 = bVarArr[length];
                if (bVar2 != null && g(bVar, bVar2)) {
                    bVarArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i10 = 0; i10 != bVarArr.length; i10++) {
                im.b bVar3 = bVarArr[i10];
                if (bVar3 != null && g(bVar, bVar3)) {
                    bVarArr[i10] = null;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // im.d
    public int a(im.c cVar) {
        im.b[] j10 = cVar.j();
        int i10 = 0;
        for (int i11 = 0; i11 != j10.length; i11++) {
            if (j10[i11].k()) {
                im.a[] j11 = j10[i11].j();
                for (int i12 = 0; i12 != j11.length; i12++) {
                    i10 = (i10 ^ j11[i12].i().hashCode()) ^ d(j11[i12].j());
                }
            } else {
                i10 = (i10 ^ j10[i11].h().i().hashCode()) ^ d(j10[i11].h().j());
            }
        }
        return i10;
    }

    @Override // im.d
    public boolean c(im.c cVar, im.c cVar2) {
        im.b[] j10 = cVar.j();
        im.b[] j11 = cVar2.j();
        if (j10.length != j11.length) {
            return false;
        }
        boolean z10 = (j10[0].h() != null && j11[0].h() != null) ? !j10[0].h().i().n(j11[0].h().i()) : false;
        for (int i10 = 0; i10 != j10.length; i10++) {
            if (!f(z10, j10[i10], j11)) {
                return false;
            }
        }
        return true;
    }

    protected boolean g(im.b bVar, im.b bVar2) {
        return c.g(bVar, bVar2);
    }
}
