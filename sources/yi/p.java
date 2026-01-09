package yi;

import com.yubico.yubikit.piv.Slot;
import java.security.KeyStore;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.d f55305a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55306b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ KeyStore.ProtectionParameter f55307c;

    public /* synthetic */ p(wi.d dVar, Slot slot, KeyStore.ProtectionParameter protectionParameter) {
        this.f55305a = dVar;
        this.f55306b = slot;
        this.f55307c = protectionParameter;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return s.e(this.f55305a, this.f55306b, this.f55307c);
    }
}
