package pa;

import android.database.Cursor;
import java.util.List;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50175a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f50176b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ia.o f50177c;

    public /* synthetic */ y(m0 m0Var, List list, ia.o oVar) {
        this.f50175a = m0Var;
        this.f50176b = list;
        this.f50177c = oVar;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Object L1;
        L1 = this.f50175a.L1(this.f50176b, this.f50177c, (Cursor) obj);
        return L1;
    }
}
