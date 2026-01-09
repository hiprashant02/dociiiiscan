package yi;

import com.yubico.yubikit.piv.Slot;
import java.security.KeyStore;
import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55280a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55281b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ KeyStore.ProtectionParameter f55282c;

    public /* synthetic */ i(BlockingQueue blockingQueue, Slot slot, KeyStore.ProtectionParameter protectionParameter) {
        this.f55280a = blockingQueue;
        this.f55281b = slot;
        this.f55282c = protectionParameter;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        s.p(this.f55280a, this.f55281b, this.f55282c, (wi.d) obj);
    }
}
