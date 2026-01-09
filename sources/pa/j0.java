package pa;

import android.database.sqlite.SQLiteDatabase;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0 implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f50127b;

    public /* synthetic */ j0(m0 m0Var, long j10) {
        this.f50126a = m0Var;
        this.f50127b = j10;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Integer x12;
        x12 = this.f50126a.x1(this.f50127b, (SQLiteDatabase) obj);
        return x12;
    }
}
