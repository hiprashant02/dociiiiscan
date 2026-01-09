package pa;

import android.database.sqlite.SQLiteDatabase;
import java.util.Map;
import ka.a;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f50167b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f50168c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a.C0610a f50169d;

    public /* synthetic */ u(m0 m0Var, String str, Map map, a.C0610a c0610a) {
        this.f50166a = m0Var;
        this.f50167b = str;
        this.f50168c = map;
        this.f50169d = c0610a;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        ka.a K1;
        K1 = this.f50166a.K1(this.f50167b, this.f50168c, this.f50169d, (SQLiteDatabase) obj);
        return K1;
    }
}
