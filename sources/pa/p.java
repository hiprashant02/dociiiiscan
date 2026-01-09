package pa;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50149a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ia.o f50150b;

    public /* synthetic */ p(m0 m0Var, ia.o oVar) {
        this.f50149a = m0Var;
        this.f50150b = oVar;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        List I1;
        I1 = this.f50149a.I1(this.f50150b, (SQLiteDatabase) obj);
        return I1;
    }
}
