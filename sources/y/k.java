package y;

import androidx.camera.core.d0;
import androidx.camera.core.impl.c2;
import java.util.ArrayList;
/* compiled from: SessionProcessorUtil.java */
/* loaded from: classes.dex */
public final class k {
    public static d0 a(c2 c2Var, d0 d0Var) {
        boolean z10;
        if (c2Var == null) {
            return d0Var;
        }
        d0.a aVar = new d0.a(d0Var);
        boolean z11 = true;
        if (!d0Var.c().isEmpty() && !b(c2Var, 1, 2)) {
            aVar.d(1);
            z10 = true;
        } else {
            z10 = false;
        }
        if (!d0Var.b().isEmpty() && !b(c2Var, 3)) {
            aVar.d(2);
            z10 = true;
        }
        if (!d0Var.d().isEmpty() && !b(c2Var, 4)) {
            aVar.d(4);
        } else {
            z11 = z10;
        }
        if (!z11) {
            return d0Var;
        }
        d0 b10 = aVar.b();
        if (b10.c().isEmpty() && b10.b().isEmpty() && b10.d().isEmpty()) {
            return null;
        }
        return aVar.b();
    }

    public static boolean b(c2 c2Var, int... iArr) {
        if (c2Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return c2Var.g().containsAll(arrayList);
    }
}
