package wc;

import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.remote.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f54222a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectivityMonitor.NetworkStatus f54223b;

    public /* synthetic */ n(v vVar, ConnectivityMonitor.NetworkStatus networkStatus) {
        this.f54222a = vVar;
        this.f54223b = networkStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.d(this.f54222a, this.f54223b);
    }
}
