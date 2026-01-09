package tc;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.c0 f53042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xc.g f53043b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f53044c;

    public /* synthetic */ y(com.google.firebase.firestore.local.c0 c0Var, xc.g gVar, Map map) {
        this.f53042a = c0Var;
        this.f53043b = gVar;
        this.f53044c = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f53042a.s(this.f53043b, this.f53044c, (Cursor) obj);
    }
}
