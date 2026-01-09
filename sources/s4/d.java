package s4;

import java.util.concurrent.Callable;
import s4.f;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f52216a;

    public /* synthetic */ d(f fVar) {
        this.f52216a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return f.a.c(this.f52216a);
    }
}
