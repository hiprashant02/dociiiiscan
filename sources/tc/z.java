package tc;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class z implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.c0 f53045a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xc.g f53046b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f53047c;

    public /* synthetic */ z(com.google.firebase.firestore.local.c0 c0Var, xc.g gVar, Map map) {
        this.f53045a = c0Var;
        this.f53046b = gVar;
        this.f53047c = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f53045a.o(this.f53046b, this.f53047c, (Cursor) obj);
    }
}
