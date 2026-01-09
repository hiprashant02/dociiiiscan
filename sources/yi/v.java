package yi;

import com.yubico.yubikit.piv.KeyType;
import com.yubico.yubikit.piv.PinPolicy;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.TouchPolicy;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import javax.security.auth.Destroyable;
/* compiled from: PivPrivateKey.java */
/* loaded from: classes5.dex */
public abstract class v implements PrivateKey, Destroyable {

    /* renamed from: a */
    final Slot f55319a;

    /* renamed from: b */
    final KeyType f55320b;

    /* renamed from: c */
    private final PinPolicy f55321c;

    /* renamed from: d */
    private final TouchPolicy f55322d;

    /* renamed from: e */
    protected char[] f55323e;

    /* renamed from: f */
    private boolean f55324f = false;

    /* compiled from: PivPrivateKey.java */
    /* loaded from: classes5.dex */
    public static class b extends v implements ECKey {

        /* renamed from: g */
        private final ECPublicKey f55325g;

        public /* synthetic */ byte[] j(wi.d dVar, ECPublicKey eCPublicKey) {
            com.yubico.yubikit.piv.a aVar = (com.yubico.yubikit.piv.a) dVar.b();
            char[] cArr = this.f55323e;
            if (cArr != null) {
                aVar.G0(cArr);
            }
            return aVar.k(this.f55319a, eCPublicKey);
        }

        public /* synthetic */ void k(BlockingQueue blockingQueue, ECPublicKey eCPublicKey, wi.d dVar) {
            blockingQueue.add(wi.d.c(new x(this, dVar, eCPublicKey)));
        }

        @Override // java.security.interfaces.ECKey
        public ECParameterSpec getParams() {
            return this.f55325g.getParams();
        }

        public byte[] i(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, ECPublicKey eCPublicKey) {
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            aVar.invoke(new w(this, arrayBlockingQueue, eCPublicKey));
            return (byte[]) ((wi.d) arrayBlockingQueue.take()).b();
        }

        private b(Slot slot, KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy, ECPublicKey eCPublicKey, char[] cArr) {
            super(slot, keyType, pinPolicy, touchPolicy, cArr);
            this.f55325g = eCPublicKey;
        }
    }

    /* compiled from: PivPrivateKey.java */
    /* loaded from: classes5.dex */
    public static class c extends v implements RSAKey {

        /* renamed from: g */
        private final BigInteger f55326g;

        @Override // java.security.interfaces.RSAKey
        public BigInteger getModulus() {
            return this.f55326g;
        }

        private c(Slot slot, KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy, BigInteger bigInteger, char[] cArr) {
            super(slot, keyType, pinPolicy, touchPolicy, cArr);
            this.f55326g = bigInteger;
        }
    }

    protected v(Slot slot, KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy, char[] cArr) {
        char[] cArr2;
        this.f55319a = slot;
        this.f55320b = keyType;
        this.f55321c = pinPolicy;
        this.f55322d = touchPolicy;
        if (cArr != null) {
            cArr2 = Arrays.copyOf(cArr, cArr.length);
        } else {
            cArr2 = null;
        }
        this.f55323e = cArr2;
    }

    public static v c(PublicKey publicKey, Slot slot, PinPolicy pinPolicy, TouchPolicy touchPolicy, char[] cArr) {
        KeyType fromKey = KeyType.fromKey(publicKey);
        if (fromKey.params.f41216a == KeyType.Algorithm.RSA) {
            return new c(slot, fromKey, pinPolicy, touchPolicy, ((RSAPublicKey) publicKey).getModulus(), cArr);
        }
        return new b(slot, fromKey, pinPolicy, touchPolicy, (ECPublicKey) publicKey, cArr);
    }

    public /* synthetic */ byte[] d(wi.d dVar, byte[] bArr) {
        com.yubico.yubikit.piv.a aVar = (com.yubico.yubikit.piv.a) dVar.b();
        char[] cArr = this.f55323e;
        if (cArr != null) {
            aVar.G0(cArr);
        }
        return aVar.B0(this.f55319a, this.f55320b, bArr);
    }

    public /* synthetic */ void e(BlockingQueue blockingQueue, byte[] bArr, wi.d dVar) {
        blockingQueue.add(wi.d.c(new u(this, dVar, bArr)));
    }

    @Override // javax.security.auth.Destroyable
    public void destroy() {
        char[] cArr = this.f55323e;
        if (cArr != null) {
            Arrays.fill(cArr, (char) 0);
        }
        this.f55324f = true;
    }

    public byte[] f(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, byte[] bArr) {
        if (!this.f55324f) {
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            aVar.invoke(new t(this, arrayBlockingQueue, bArr));
            return (byte[]) ((wi.d) arrayBlockingQueue.take()).b();
        }
        throw new IllegalStateException("PivPrivateKey has been destroyed");
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f55320b.params.f41216a.name();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return null;
    }

    @Override // javax.security.auth.Destroyable
    public boolean isDestroyed() {
        return this.f55324f;
    }
}
