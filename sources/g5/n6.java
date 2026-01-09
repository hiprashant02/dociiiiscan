package g5;

import android.view.View;
import g5.o6;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6 implements xg.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.c f43267a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o6.a f43268b;

    public /* synthetic */ n6(androidx.appcompat.app.c cVar, o6.a aVar) {
        this.f43267a = cVar;
        this.f43268b = aVar;
    }

    @Override // xg.h
    public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean f10;
        f10 = o6.f(this.f43267a, this.f43268b, view, cVar, (com.mikepenz.fastadapter.items.a) lVar, i10);
        return f10;
    }
}
