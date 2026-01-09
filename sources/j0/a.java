package j0;

import androidx.camera.core.b0;
import androidx.camera.core.impl.p2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: DynamicRangeUtils.java */
/* loaded from: classes.dex */
public class a {
    private static b0 a(List<b0> list) {
        if (list.isEmpty()) {
            return null;
        }
        b0 b0Var = list.get(0);
        Integer valueOf = Integer.valueOf(b0Var.b());
        Integer valueOf2 = Integer.valueOf(b0Var.a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            b0 b0Var2 = list.get(i10);
            valueOf = c(valueOf, Integer.valueOf(b0Var2.b()));
            valueOf2 = b(valueOf2, Integer.valueOf(b0Var2.a()));
            if (valueOf == null || valueOf2 == null) {
                return null;
            }
        }
        return new b0(valueOf.intValue(), valueOf2.intValue());
    }

    private static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0)) {
            return num;
        }
        if (!num.equals(num2)) {
            return null;
        }
        return num;
    }

    private static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0)) {
            return num;
        }
        if (num.equals(2) && !num2.equals(1)) {
            return num2;
        }
        if (num2.equals(2) && !num.equals(1)) {
            return num;
        }
        if (!num.equals(num2)) {
            return null;
        }
        return num;
    }

    public static b0 d(Set<p2<?>> set) {
        ArrayList arrayList = new ArrayList();
        for (p2<?> p2Var : set) {
            arrayList.add(p2Var.G());
        }
        return a(arrayList);
    }
}
