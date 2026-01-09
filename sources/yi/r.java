package yi;

import com.yubico.yubikit.piv.Slot;
import java.security.cert.X509Certificate;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class r implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.d f55310a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55311b;

    public /* synthetic */ r(wi.d dVar, Slot slot) {
        this.f55310a = dVar;
        this.f55311b = slot;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        X509Certificate m10;
        m10 = s.m(this.f55310a, this.f55311b);
        return m10;
    }
}
