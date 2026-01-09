package yi;

import java.security.interfaces.ECPublicKey;
import java.util.concurrent.Callable;
import yi.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class x implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.b f55330a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ wi.d f55331b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ECPublicKey f55332c;

    public /* synthetic */ x(v.b bVar, wi.d dVar, ECPublicKey eCPublicKey) {
        this.f55330a = bVar;
        this.f55331b = dVar;
        this.f55332c = eCPublicKey;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte[] j10;
        j10 = this.f55330a.j(this.f55331b, this.f55332c);
        return j10;
    }
}
