package yi;

import com.yubico.yubikit.piv.Slot;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class q implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.d f55308a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55309b;

    public /* synthetic */ q(wi.d dVar, Slot slot) {
        this.f55308a = dVar;
        this.f55309b = slot;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean k10;
        k10 = s.k(this.f55308a, this.f55309b);
        return k10;
    }
}
