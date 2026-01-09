package yi;

import com.yubico.yubikit.piv.KeyType;
import com.yubico.yubikit.piv.PinPolicy;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.TouchPolicy;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.security.auth.Destroyable;
/* compiled from: PivAlgorithmParameterSpec.java */
/* loaded from: classes5.dex */
public class a implements AlgorithmParameterSpec, Destroyable {

    /* renamed from: a  reason: collision with root package name */
    final Slot f55246a;

    /* renamed from: b  reason: collision with root package name */
    final KeyType f55247b;

    /* renamed from: c  reason: collision with root package name */
    final PinPolicy f55248c;

    /* renamed from: d  reason: collision with root package name */
    final TouchPolicy f55249d;

    /* renamed from: e  reason: collision with root package name */
    final char[] f55250e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f55251f;

    @Override // javax.security.auth.Destroyable
    public void destroy() {
        char[] cArr = this.f55250e;
        if (cArr != null) {
            Arrays.fill(cArr, (char) 0);
        }
        this.f55251f = true;
    }

    @Override // javax.security.auth.Destroyable
    public boolean isDestroyed() {
        return this.f55251f;
    }
}
