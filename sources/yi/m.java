package yi;

import com.yubico.yubikit.piv.Slot;
import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class m implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55293a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55294b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ char[] f55295c;

    public /* synthetic */ m(BlockingQueue blockingQueue, Slot slot, char[] cArr) {
        this.f55293a = blockingQueue;
        this.f55294b = slot;
        this.f55295c = cArr;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        s.r(this.f55293a, this.f55294b, this.f55295c, (wi.d) obj);
    }
}
