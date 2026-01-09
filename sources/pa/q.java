package pa;

import android.database.sqlite.SQLiteDatabase;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50151a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f50152b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f50153c;

    public /* synthetic */ q(m0 m0Var, String str, String str2) {
        this.f50151a = m0Var;
        this.f50152b = str;
        this.f50153c = str2;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Object Q1;
        Q1 = this.f50151a.Q1(this.f50152b, this.f50153c, (SQLiteDatabase) obj);
        return Q1;
    }
}
