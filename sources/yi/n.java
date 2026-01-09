package yi;

import com.yubico.yubikit.piv.Slot;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class n implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.d f55296a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Slot f55297b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ char[] f55298c;

    public /* synthetic */ n(wi.d dVar, Slot slot, char[] cArr) {
        this.f55296a = dVar;
        this.f55297b = slot;
        this.f55298c = cArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        v q10;
        q10 = s.q(this.f55296a, this.f55297b, this.f55298c);
        return q10;
    }
}
