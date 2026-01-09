package tc;

import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.c0 f52992a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f52993b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f52994c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Map f52995d;

    public /* synthetic */ a0(com.google.firebase.firestore.local.c0 c0Var, byte[] bArr, int i10, Map map) {
        this.f52992a = c0Var;
        this.f52993b = bArr;
        this.f52994c = i10;
        this.f52995d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.firebase.firestore.local.c0.j(this.f52992a, this.f52993b, this.f52994c, this.f52995d);
    }
}
