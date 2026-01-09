package yi;

import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class t implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f55313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ byte[] f55315c;

    public /* synthetic */ t(v vVar, BlockingQueue blockingQueue, byte[] bArr) {
        this.f55313a = vVar;
        this.f55314b = blockingQueue;
        this.f55315c = bArr;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        this.f55313a.e(this.f55314b, this.f55315c, (wi.d) obj);
    }
}
