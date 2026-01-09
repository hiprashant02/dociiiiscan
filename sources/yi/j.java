package yi;

import com.yubico.yubikit.piv.PinPolicy;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.TouchPolicy;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.concurrent.BlockingQueue;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j implements wi.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f55283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PrivateKey f55284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Slot f55285c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PinPolicy f55286d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TouchPolicy f55287e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X509Certificate f55288f;

    public /* synthetic */ j(BlockingQueue blockingQueue, PrivateKey privateKey, Slot slot, PinPolicy pinPolicy, TouchPolicy touchPolicy, X509Certificate x509Certificate) {
        this.f55283a = blockingQueue;
        this.f55284b = privateKey;
        this.f55285c = slot;
        this.f55286d = pinPolicy;
        this.f55287e = touchPolicy;
        this.f55288f = x509Certificate;
    }

    @Override // wi.a
    public final void invoke(Object obj) {
        s.t(this.f55283a, this.f55284b, this.f55285c, this.f55286d, this.f55287e, this.f55288f, (wi.d) obj);
    }
}
