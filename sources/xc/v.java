package xc;

import java.util.Comparator;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Comparator f54726a;

    public /* synthetic */ v(Comparator comparator) {
        this.f54726a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int v10;
        v10 = w.v(this.f54726a, (Map.Entry) obj, (Map.Entry) obj2);
        return v10;
    }
}
