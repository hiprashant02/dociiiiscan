package qb;

import android.os.IBinder;
import java.util.List;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class w extends q {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ IBinder f51048b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ z f51049c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(z zVar, IBinder iBinder) {
        this.f51049c = zVar;
        this.f51048b = iBinder;
    }

    @Override // qb.q
    public final void a() {
        List<Runnable> list;
        List list2;
        this.f51049c.f51051a.f51023m = j.U(this.f51048b);
        a0.q(this.f51049c.f51051a);
        this.f51049c.f51051a.f51017g = false;
        list = this.f51049c.f51051a.f51014d;
        for (Runnable runnable : list) {
            runnable.run();
        }
        list2 = this.f51049c.f51051a.f51014d;
        list2.clear();
    }
}
