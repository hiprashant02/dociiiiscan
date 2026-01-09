package yi;

import com.yubico.yubikit.piv.Slot;
import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class l implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55291a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55292b;

    public /* synthetic */ l(BlockingQueue blockingQueue, Slot slot) {
        this.f55291a = blockingQueue;
        this.f55292b = slot;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        s.n(this.f55291a, this.f55292b, (wi.d) obj);
    }
}
