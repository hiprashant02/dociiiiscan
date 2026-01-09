package tc;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements xc.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.i f53028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ wc.l f53029b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.model.t f53030c;

    public /* synthetic */ p(com.google.firebase.firestore.local.i iVar, wc.l lVar, com.google.firebase.firestore.model.t tVar) {
        this.f53028a = iVar;
        this.f53029b = lVar;
        this.f53030c = tVar;
    }

    @Override // xc.o
    public final Object get() {
        com.google.firebase.database.collection.b B;
        B = this.f53028a.B(this.f53029b, this.f53030c);
        return B;
    }
}
