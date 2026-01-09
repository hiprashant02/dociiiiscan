package tc;

import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.i f53018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f53019b;

    public /* synthetic */ k(com.google.firebase.firestore.local.i iVar, List list) {
        this.f53018a = iVar;
        this.f53019b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f53018a.D(this.f53019b);
    }
}
