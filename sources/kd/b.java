package kd;

import com.google.firebase.components.ComponentRegistrar;
import hc.d;
import hc.i;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ComponentMonitor.java */
/* loaded from: classes2.dex */
public class b implements i {
    public static /* synthetic */ Object c(String str, hc.c cVar, d dVar) {
        try {
            c.b(str);
            return cVar.h().a(dVar);
        } finally {
            c.a();
        }
    }

    @Override // hc.i
    public List<hc.c<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (hc.c<?> cVar : componentRegistrar.getComponents()) {
            String i10 = cVar.i();
            if (i10 != null) {
                cVar = cVar.t(new a(i10, cVar));
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
