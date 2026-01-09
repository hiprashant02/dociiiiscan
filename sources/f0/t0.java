package f0;

import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f42440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f42441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f42442c;

    public /* synthetic */ t0(v0 v0Var, n0 n0Var, Map.Entry entry) {
        this.f42440a = v0Var;
        this.f42441b = n0Var;
        this.f42442c = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42440a.g(this.f42441b, this.f42442c);
    }
}
