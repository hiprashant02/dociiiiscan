package wc;

import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.remote.v;
import com.google.firebase.firestore.util.AsyncQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f54220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AsyncQueue f54221b;

    public /* synthetic */ m(v vVar, AsyncQueue asyncQueue) {
        this.f54220a = vVar;
        this.f54221b = asyncQueue;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f54220a.C(this.f54221b, (ConnectivityMonitor.NetworkStatus) obj);
    }
}
