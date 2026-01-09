package hc;

import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f44456a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ pc.a f44457b;

    public /* synthetic */ r(Map.Entry entry, pc.a aVar) {
        this.f44456a = entry;
        this.f44457b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.c(this.f44456a, this.f44457b);
    }
}
