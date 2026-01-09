package pa;

import android.database.Cursor;
import java.util.Map;
import ka.a;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f50112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f50113b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a.C0610a f50114c;

    public /* synthetic */ b0(m0 m0Var, Map map, a.C0610a c0610a) {
        this.f50112a = m0Var;
        this.f50113b = map;
        this.f50114c = c0610a;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        ka.a J1;
        J1 = this.f50112a.J1(this.f50113b, this.f50114c, (Cursor) obj);
        return J1;
    }
}
