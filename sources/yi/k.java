package yi;

import com.yubico.yubikit.piv.Slot;
import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55290b;

    public /* synthetic */ k(BlockingQueue blockingQueue, Slot slot) {
        this.f55289a = blockingQueue;
        this.f55290b = slot;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        s.l(this.f55289a, this.f55290b, (wi.d) obj);
    }
}
