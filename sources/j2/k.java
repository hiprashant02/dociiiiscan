package j2;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f46895a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f46896b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f46897c;

    public /* synthetic */ k(l lVar, int i10, int i11) {
        this.f46895a = lVar;
        this.f46896b = i10;
        this.f46897c = i11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Integer f10;
        f10 = l.f(this.f46895a, this.f46896b, this.f46897c);
        return f10;
    }
}
