package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: Quirks.java */
/* loaded from: classes.dex */
public class v1 {

    /* renamed from: a  reason: collision with root package name */
    private final List<q1> f3121a;

    public v1(List<q1> list) {
        this.f3121a = new ArrayList(list);
    }

    public static String d(v1 v1Var) {
        ArrayList arrayList = new ArrayList();
        for (q1 q1Var : v1Var.f3121a) {
            arrayList.add(q1Var.getClass().getSimpleName());
        }
        return u1.a(" | ", arrayList);
    }

    public boolean a(Class<? extends q1> cls) {
        for (q1 q1Var : this.f3121a) {
            if (cls.isAssignableFrom(q1Var.getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends q1> T b(Class<T> cls) {
        Iterator<q1> it2 = this.f3121a.iterator();
        while (it2.hasNext()) {
            T t10 = (T) it2.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    public <T extends q1> List<T> c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (q1 q1Var : this.f3121a) {
            if (cls.isAssignableFrom(q1Var.getClass())) {
                arrayList.add(q1Var);
            }
        }
        return arrayList;
    }
}
