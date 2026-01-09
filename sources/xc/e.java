package xc;

import com.google.firebase.firestore.util.AsyncQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsyncQueue.b f54711a;

    public /* synthetic */ e(AsyncQueue.b bVar) {
        this.f54711a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54711a.d();
    }
}
