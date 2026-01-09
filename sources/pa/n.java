package pa;

import android.database.sqlite.SQLiteDatabase;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f50141a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ia.o f50142b;

    public /* synthetic */ n(long j10, ia.o oVar) {
        this.f50141a = j10;
        this.f50142b = oVar;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Object T1;
        T1 = m0.T1(this.f50141a, this.f50142b, (SQLiteDatabase) obj);
        return T1;
    }
}
