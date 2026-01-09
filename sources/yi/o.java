package yi;

import com.yubico.yubikit.piv.PinPolicy;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.TouchPolicy;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.d f55299a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PrivateKey f55300b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Slot f55301c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PinPolicy f55302d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TouchPolicy f55303e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X509Certificate f55304f;

    public /* synthetic */ o(wi.d dVar, PrivateKey privateKey, Slot slot, PinPolicy pinPolicy, TouchPolicy touchPolicy, X509Certificate x509Certificate) {
        this.f55299a = dVar;
        this.f55300b = privateKey;
        this.f55301c = slot;
        this.f55302d = pinPolicy;
        this.f55303e = touchPolicy;
        this.f55304f = x509Certificate;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean s10;
        s10 = s.s(this.f55299a, this.f55300b, this.f55301c, this.f55302d, this.f55303e, this.f55304f);
        return s10;
    }
}
