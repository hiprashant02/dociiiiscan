package xc;

import com.google.firebase.firestore.util.AsyncQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Throwable f54709a;

    public /* synthetic */ c(Throwable th2) {
        this.f54709a = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AsyncQueue.m(this.f54709a);
    }
}
