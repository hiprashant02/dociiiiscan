package xc;

import com.google.firebase.firestore.util.AsyncQueue;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f54710a;

    public /* synthetic */ d(Runnable runnable) {
        this.f54710a = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void l10;
        l10 = AsyncQueue.l(this.f54710a);
        return l10;
    }
}
