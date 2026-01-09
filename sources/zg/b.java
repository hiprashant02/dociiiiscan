package zg;

import java.util.List;
import sg.i;
import sg.j;
/* compiled from: DefaultIdDistributor.java */
/* loaded from: classes2.dex */
public abstract class b<Identifiable extends j> implements i<Identifiable> {
    @Override // sg.i
    public Identifiable a(Identifiable identifiable) {
        if (identifiable.getIdentifier() == -1) {
            identifiable.withIdentifier(c(identifiable));
        }
        return identifiable;
    }

    @Override // sg.i
    public List<Identifiable> b(List<Identifiable> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(list.get(i10));
        }
        return list;
    }
}
