package pa;

import android.database.sqlite.SQLiteDatabase;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0 implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50122a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ia.i f50123b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ia.o f50124c;

    public /* synthetic */ i0(m0 m0Var, ia.i iVar, ia.o oVar) {
        this.f50122a = m0Var;
        this.f50123b = iVar;
        this.f50124c = oVar;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Long N1;
        N1 = this.f50122a.N1(this.f50123b, this.f50124c, (SQLiteDatabase) obj);
        return N1;
    }
}
