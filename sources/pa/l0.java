package pa;

import android.database.sqlite.SQLiteDatabase;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50128a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ia.o f50129b;

    public /* synthetic */ l0(m0 m0Var, ia.o oVar) {
        this.f50128a = m0Var;
        this.f50129b = oVar;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Boolean F1;
        F1 = this.f50128a.F1(this.f50129b, (SQLiteDatabase) obj);
        return F1;
    }
}
