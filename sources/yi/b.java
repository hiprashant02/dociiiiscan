package yi;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.yubico.yubikit.piv.KeyType;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
/* compiled from: PivCipherSpi.java */
/* loaded from: classes5.dex */
public class b extends CipherSpi {

    /* renamed from: a  reason: collision with root package name */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55257a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<KeyType, KeyPair> f55258b;

    /* renamed from: d  reason: collision with root package name */
    private v f55260d;

    /* renamed from: e  reason: collision with root package name */
    private String f55261e;

    /* renamed from: f  reason: collision with root package name */
    private String f55262f;

    /* renamed from: c  reason: collision with root package name */
    private final ByteArrayOutputStream f55259c = new ByteArrayOutputStream();

    /* renamed from: g  reason: collision with root package name */
    private int f55263g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar, Map<KeyType, KeyPair> map) {
        this.f55257a = aVar;
        this.f55258b = map;
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] bArr, int i10, int i11) {
        if (this.f55260d != null) {
            if (i11 > 0) {
                this.f55259c.write(bArr, i10, i11);
            }
            byte[] byteArray = this.f55259c.toByteArray();
            try {
                KeyPair keyPair = this.f55258b.get(this.f55260d.f55320b);
                Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                cipher.init(this.f55263g, keyPair.getPublic());
                Cipher cipher2 = Cipher.getInstance("RSA/" + this.f55261e + "/" + this.f55262f);
                cipher2.init(this.f55263g, keyPair.getPrivate());
                int i12 = this.f55263g;
                if (i12 != 1) {
                    if (i12 == 2) {
                        return cipher2.doFinal(cipher.doFinal(this.f55260d.f(this.f55257a, byteArray)));
                    }
                    throw new UnsupportedOperationException();
                }
                try {
                    return this.f55260d.f(this.f55257a, cipher.doFinal(cipher2.doFinal(byteArray)));
                } catch (BadPaddingException | IllegalBlockSizeException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (NoSuchPaddingException e11) {
                throw new UnsupportedOperationException("SecurityProvider doesn't support RSA without padding", e11);
            } catch (Exception e12) {
                throw new IllegalStateException(e12);
            }
        }
        throw new IllegalStateException("Cipher not initialized");
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
        v vVar = this.f55260d;
        if (vVar != null) {
            return vVar.f55320b.params.f41217b / 8;
        }
        throw new IllegalStateException("Cipher not initialized");
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
        return new byte[0];
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetOutputSize(int i10) {
        return engineGetBlockSize();
    }

    @Override // javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int i10, Key key, SecureRandom secureRandom) {
        si.a.a("ENGINE INIT " + this.f55261e + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f55262f);
        if (key instanceof v) {
            if (KeyType.Algorithm.RSA.name().equals(key.getAlgorithm())) {
                this.f55260d = (v) key;
                this.f55263g = i10;
                this.f55259c.reset();
                return;
            }
            throw new InvalidKeyException("Cipher only supports RSA.");
        }
        throw new InvalidKeyException("Unsupported key type");
    }

    @Override // javax.crypto.CipherSpi
    protected void engineSetMode(String str) {
        this.f55261e = str;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineSetPadding(String str) {
        this.f55262f = str;
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f55259c.write(bArr, i10, i11);
        return new byte[0];
    }

    @Override // javax.crypto.CipherSpi
    protected int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f55259c.write(bArr, i10, i11);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        if (algorithmParameterSpec == null) {
            engineInit(i10, key, secureRandom);
            return;
        }
        throw new InvalidAlgorithmParameterException("Cipher must be initialized with params = null");
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) {
        if (algorithmParameters == null) {
            engineInit(i10, key, secureRandom);
            return;
        }
        throw new InvalidAlgorithmParameterException("Cipher must be initialized with params = null");
    }

    @Override // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] engineDoFinal = engineDoFinal(bArr, i10, i11);
        try {
            System.arraycopy(engineDoFinal, 0, bArr2, i12, engineDoFinal.length);
            return engineDoFinal.length;
        } catch (IndexOutOfBoundsException unused) {
            throw new ShortBufferException();
        }
    }
}
