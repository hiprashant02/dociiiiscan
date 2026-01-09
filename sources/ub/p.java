package ub;

import android.os.IBinder;
import java.util.List;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
final class p extends j {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ IBinder f53592b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ s f53593c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(s sVar, IBinder iBinder) {
        this.f53593c = sVar;
        this.f53592b = iBinder;
    }

    @Override // ub.j
    public final void a() {
        List<Runnable> list;
        List list2;
        this.f53593c.f53595a.f53609m = e.U(this.f53592b);
        t.n(this.f53593c.f53595a);
        this.f53593c.f53595a.f53603g = false;
        list = this.f53593c.f53595a.f53600d;
        for (Runnable runnable : list) {
            runnable.run();
        }
        list2 = this.f53593c.f53595a.f53600d;
        list2.clear();
    }
}
