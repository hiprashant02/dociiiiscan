package pm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public class b0 implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    private final List f50441a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f50442b = new HashMap();

    public b0(Collection<a0> collection) {
        for (a0 a0Var : collection) {
            z c10 = a0Var.c();
            ArrayList arrayList = (ArrayList) this.f50442b.get(c10);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.f50442b.put(c10, arrayList);
            }
            arrayList.add(a0Var);
        }
        this.f50441a = new ArrayList(collection);
    }

    public Collection<a0> a() {
        return new ArrayList(this.f50441a);
    }

    @Override // java.lang.Iterable
    public Iterator<a0> iterator() {
        return a().iterator();
    }
}
