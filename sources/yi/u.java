package yi;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class u implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f55316a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ wi.d f55317b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ byte[] f55318c;

    public /* synthetic */ u(v vVar, wi.d dVar, byte[] bArr) {
        this.f55316a = vVar;
        this.f55317b = dVar;
        this.f55318c = bArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return v.b(this.f55316a, this.f55317b, this.f55318c);
    }
}
