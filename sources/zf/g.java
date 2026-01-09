package zf;

import java.util.List;
import zf.e;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e.b f56745a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f56746b;

    public /* synthetic */ g(e.b bVar, List list) {
        this.f56745a = bVar;
        this.f56746b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56745a.f(this.f56746b);
    }
}
