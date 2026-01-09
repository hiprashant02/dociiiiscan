package q1;

import q1.q;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f50846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f50847b;

    public /* synthetic */ r(q qVar, String[] strArr) {
        this.f50846a = qVar;
        this.f50847b = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q.b.V(this.f50846a, this.f50847b);
    }
}
