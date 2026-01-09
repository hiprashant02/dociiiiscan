package z;

import androidx.concurrent.futures.c;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.a f55465a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f55466b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f55467c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.f f55468d;

    public /* synthetic */ k(c.a aVar, Object obj, boolean z10, com.google.common.util.concurrent.f fVar) {
        this.f55465a = aVar;
        this.f55466b = obj;
        this.f55467c = z10;
        this.f55468d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.t(this.f55465a, this.f55466b, this.f55467c, this.f55468d);
    }
}
