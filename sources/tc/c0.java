package tc;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.c0 f53003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xc.g f53004b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f53005c;

    public /* synthetic */ c0(com.google.firebase.firestore.local.c0 c0Var, xc.g gVar, Map map) {
        this.f53003a = c0Var;
        this.f53004b = gVar;
        this.f53005c = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f53003a.q(this.f53004b, this.f53005c, (Cursor) obj);
    }
}
