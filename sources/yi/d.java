package yi;

import com.yubico.yubikit.piv.KeyType;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import yi.v;
/* compiled from: PivKeyAgreementSpi.java */
/* loaded from: classes5.dex */
public class d extends KeyAgreementSpi {

    /* renamed from: a  reason: collision with root package name */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55268a;

    /* renamed from: b  reason: collision with root package name */
    private v.b f55269b;

    /* renamed from: c  reason: collision with root package name */
    private ECPublicKey f55270c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
        this.f55268a = aVar;
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected Key engineDoPhase(Key key, boolean z10) {
        if (this.f55269b != null) {
            if (z10) {
                if ((key instanceof PublicKey) && KeyType.fromKey(key) == this.f55269b.f55320b) {
                    this.f55270c = (ECPublicKey) key;
                    return null;
                }
                throw new InvalidKeyException("Wrong key type");
            }
            throw new IllegalStateException("Multiple phases not supported");
        }
        throw new IllegalStateException("KeyAgreement not initialized");
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected byte[] engineGenerateSecret() {
        ECPublicKey eCPublicKey;
        v.b bVar = this.f55269b;
        if (bVar != null && (eCPublicKey = this.f55270c) != null) {
            try {
                try {
                    return bVar.i(this.f55268a, eCPublicKey);
                } catch (Exception e10) {
                    throw new IllegalStateException(e10);
                }
            } finally {
                this.f55270c = null;
            }
        }
        throw new IllegalStateException("Not initialized with both private and public keys");
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key, SecureRandom secureRandom) {
        if (key instanceof v.b) {
            this.f55269b = (v.b) key;
            return;
        }
        throw new InvalidKeyException("Key must be instance of PivPrivateKey");
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        engineInit(key, secureRandom);
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected int engineGenerateSecret(byte[] bArr, int i10) {
        byte[] engineGenerateSecret = engineGenerateSecret();
        try {
            System.arraycopy(engineGenerateSecret, 0, bArr, i10, engineGenerateSecret.length);
            return engineGenerateSecret.length;
        } catch (IndexOutOfBoundsException unused) {
            throw new ShortBufferException();
        }
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected SecretKey engineGenerateSecret(String str) {
        throw new IllegalStateException("Not supported");
    }
}
