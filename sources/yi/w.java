package yi;

import java.security.interfaces.ECPublicKey;
import java.util.concurrent.BlockingQueue;
import yi.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class w implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.b f55327a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55328b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ECPublicKey f55329c;

    public /* synthetic */ w(v.b bVar, BlockingQueue blockingQueue, ECPublicKey eCPublicKey) {
        this.f55327a = bVar;
        this.f55328b = blockingQueue;
        this.f55329c = eCPublicKey;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        this.f55327a.k(this.f55328b, this.f55329c, (wi.d) obj);
    }
}
