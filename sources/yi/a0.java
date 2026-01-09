package yi;

import com.yubico.yubikit.piv.KeyType;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Map;
import javax.crypto.Cipher;
import yi.v;
/* compiled from: PivRsaSignatureSpi.java */
/* loaded from: classes5.dex */
public class a0 extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55252a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<KeyType, KeyPair> f55253b;

    /* renamed from: c  reason: collision with root package name */
    private final String f55254c;

    /* renamed from: d  reason: collision with root package name */
    private v.c f55255d;

    /* renamed from: e  reason: collision with root package name */
    private Signature f55256e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, Map<KeyType, KeyPair> map, String str) {
        this.f55252a = aVar;
        this.f55253b = map;
        this.f55254c = str;
    }

    private Signature a(boolean z10) {
        if (this.f55256e == null) {
            Signature signature = Signature.getInstance(this.f55254c);
            this.f55256e = signature;
            if (z10) {
                try {
                    signature.initSign(this.f55253b.get(KeyType.RSA2048).getPrivate());
                } catch (InvalidKeyException unused) {
                    throw new NoSuchAlgorithmException();
                }
            }
        }
        return this.f55256e;
    }

    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String str) {
        Signature signature = this.f55256e;
        if (signature != null) {
            return signature.getParameter(str);
        }
        throw new InvalidParameterException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected AlgorithmParameters engineGetParameters() {
        Signature signature = this.f55256e;
        if (signature != null) {
            return signature.getParameters();
        }
        throw new InvalidParameterException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey) {
        if (privateKey instanceof v.c) {
            v.c cVar = (v.c) privateKey;
            this.f55255d = cVar;
            try {
                a(false).initSign(this.f55253b.get(cVar.f55320b).getPrivate());
                return;
            } catch (NoSuchAlgorithmException e10) {
                throw new InvalidKeyException(e10);
            }
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey publicKey) {
        throw new InvalidKeyException("Can only be used for signing.");
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String str, Object obj) {
        try {
            a(true).setParameter(str, obj);
        } catch (NoSuchAlgorithmException unused) {
            throw new InvalidParameterException("Not initialized");
        }
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() {
        if (this.f55255d != null && this.f55256e != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                cipher.init(1, this.f55253b.get(this.f55255d.f55320b).getPublic());
                return this.f55255d.f(this.f55252a, cipher.doFinal(this.f55256e.sign()));
            } catch (Exception e10) {
                throw new SignatureException(e10);
            }
        }
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte b10) {
        Signature signature = this.f55256e;
        if (signature != null) {
            signature.update(b10);
            return;
        }
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] bArr) {
        throw new SignatureException("Not initialized");
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        try {
            a(true).setParameter(algorithmParameterSpec);
        } catch (NoSuchAlgorithmException unused) {
            throw new InvalidParameterException("Not initialized");
        }
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] bArr, int i10, int i11) {
        Signature signature = this.f55256e;
        if (signature != null) {
            signature.update(bArr, i10, i11);
            return;
        }
        throw new SignatureException("Not initialized");
    }
}
