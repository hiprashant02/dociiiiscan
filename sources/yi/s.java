package yi;

import com.yubico.yubikit.core.application.BadResponseException;
import com.yubico.yubikit.core.smartcard.ApduException;
import com.yubico.yubikit.piv.PinPolicy;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.TouchPolicy;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
/* compiled from: PivKeyStoreSpi.java */
/* loaded from: classes5.dex */
public class s extends KeyStoreSpi {

    /* renamed from: a */
    private final wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> f55312a;

    public s(wi.a<wi.a<wi.d<com.yubico.yubikit.piv.a, Exception>>> aVar) {
        this.f55312a = aVar;
    }

    public static /* synthetic */ Boolean k(wi.d dVar, Slot slot) {
        ((com.yubico.yubikit.piv.a) dVar.b()).q(slot);
        return Boolean.TRUE;
    }

    public static /* synthetic */ void l(BlockingQueue blockingQueue, Slot slot, wi.d dVar) {
        blockingQueue.add(wi.d.c(new q(dVar, slot)));
    }

    public static /* synthetic */ X509Certificate m(wi.d dVar, Slot slot) {
        return ((com.yubico.yubikit.piv.a) dVar.b()).s(slot);
    }

    public static /* synthetic */ void n(BlockingQueue blockingQueue, Slot slot, wi.d dVar) {
        blockingQueue.add(wi.d.c(new r(dVar, slot)));
    }

    public static /* synthetic */ KeyStore.Entry o(wi.d dVar, Slot slot, KeyStore.ProtectionParameter protectionParameter) {
        char[] cArr;
        v c10;
        com.yubico.yubikit.piv.a aVar = (com.yubico.yubikit.piv.a) dVar.b();
        X509Certificate s10 = aVar.s(slot);
        if (protectionParameter instanceof KeyStore.PasswordProtection) {
            cArr = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
        } else {
            cArr = null;
        }
        if (aVar.d(com.yubico.yubikit.piv.a.f41223j)) {
            com.yubico.yubikit.piv.b y10 = aVar.y(slot);
            c10 = v.c(y10.b(), slot, y10.a(), y10.c(), cArr);
        } else {
            c10 = v.c(s10.getPublicKey(), slot, null, null, cArr);
        }
        return new KeyStore.PrivateKeyEntry(c10, new Certificate[]{s10});
    }

    public static /* synthetic */ void p(BlockingQueue blockingQueue, Slot slot, KeyStore.ProtectionParameter protectionParameter, wi.d dVar) {
        blockingQueue.add(wi.d.c(new p(dVar, slot, protectionParameter)));
    }

    public static /* synthetic */ v q(wi.d dVar, Slot slot, char[] cArr) {
        com.yubico.yubikit.piv.a aVar = (com.yubico.yubikit.piv.a) dVar.b();
        if (aVar.d(com.yubico.yubikit.piv.a.f41223j)) {
            com.yubico.yubikit.piv.b y10 = aVar.y(slot);
            return v.c(y10.b(), slot, y10.a(), y10.c(), cArr);
        }
        return v.c(aVar.s(slot).getPublicKey(), slot, null, null, cArr);
    }

    public static /* synthetic */ void r(BlockingQueue blockingQueue, Slot slot, char[] cArr, wi.d dVar) {
        blockingQueue.add(wi.d.c(new n(dVar, slot, cArr)));
    }

    public static /* synthetic */ Boolean s(wi.d dVar, PrivateKey privateKey, Slot slot, PinPolicy pinPolicy, TouchPolicy touchPolicy, X509Certificate x509Certificate) {
        com.yubico.yubikit.piv.a aVar = (com.yubico.yubikit.piv.a) dVar.b();
        if (privateKey != null) {
            aVar.s0(slot, privateKey, pinPolicy, touchPolicy);
        }
        if (x509Certificate != null) {
            aVar.q0(slot, x509Certificate);
        }
        return Boolean.TRUE;
    }

    public static /* synthetic */ void t(BlockingQueue blockingQueue, PrivateKey privateKey, Slot slot, PinPolicy pinPolicy, TouchPolicy touchPolicy, X509Certificate x509Certificate, wi.d dVar) {
        blockingQueue.add(wi.d.c(new o(dVar, privateKey, slot, pinPolicy, touchPolicy, x509Certificate)));
    }

    private void u(Slot slot, PrivateKey privateKey, PinPolicy pinPolicy, TouchPolicy touchPolicy, X509Certificate x509Certificate) {
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        this.f55312a.invoke(new j(arrayBlockingQueue, privateKey, slot, pinPolicy, touchPolicy, x509Certificate));
        ((wi.d) arrayBlockingQueue.take()).b();
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration<String> engineAliases() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        try {
            Slot.fromStringAlias(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        this.f55312a.invoke(new k(arrayBlockingQueue, fromStringAlias));
        try {
            ((wi.d) arrayBlockingQueue.take()).b();
        } catch (Exception e10) {
            throw new KeyStoreException(e10);
        }
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        this.f55312a.invoke(new l(arrayBlockingQueue, fromStringAlias));
        try {
            return (Certificate) ((wi.d) arrayBlockingQueue.take()).b();
        } catch (BadResponseException unused) {
            return null;
        } catch (ApduException e10) {
            if (e10.a() == 27266) {
                return null;
            }
            throw new RuntimeException(e10);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        for (Slot slot : Slot.values()) {
            String stringAlias = slot.getStringAlias();
            if (certificate.equals(engineGetCertificate(stringAlias))) {
                return stringAlias;
            }
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        return new Certificate[]{engineGetCertificate(str)};
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public KeyStore.Entry engineGetEntry(String str, KeyStore.ProtectionParameter protectionParameter) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        try {
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            this.f55312a.invoke(new i(arrayBlockingQueue, fromStringAlias, protectionParameter));
            return (KeyStore.Entry) ((wi.d) arrayBlockingQueue.take()).b();
        } catch (BadResponseException unused) {
            throw new UnrecoverableEntryException("Make sure the matching certificate is stored");
        } catch (ApduException e10) {
            if (e10.a() == 27266) {
                return null;
            }
            throw new RuntimeException(e10);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        try {
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            this.f55312a.invoke(new m(arrayBlockingQueue, fromStringAlias, cArr));
            return (Key) ((wi.d) arrayBlockingQueue.take()).b();
        } catch (BadResponseException unused) {
            throw new UnrecoverableKeyException("No way to infer KeyType, make sure the matching certificate is stored");
        } catch (ApduException e10) {
            if (e10.a() == 27266) {
                return null;
            }
            throw new RuntimeException(e10);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        if (engineGetCertificate(str) != null) {
            return true;
        }
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return engineContainsAlias(str);
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) {
        throw new InvalidParameterException("KeyStore must be loaded with a null LoadStoreParameter");
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        if (certificate instanceof X509Certificate) {
            try {
                u(fromStringAlias, null, PinPolicy.DEFAULT, TouchPolicy.DEFAULT, (X509Certificate) certificate);
                return;
            } catch (Exception e10) {
                throw new KeyStoreException(e10);
            }
        }
        throw new KeyStoreException("Certificate must be X509Certificate");
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetEntry(String str, KeyStore.Entry entry, KeyStore.ProtectionParameter protectionParameter) {
        Certificate certificate;
        PrivateKey privateKey;
        PinPolicy pinPolicy;
        TouchPolicy touchPolicy;
        Slot fromStringAlias = Slot.fromStringAlias(str);
        if (entry instanceof KeyStore.TrustedCertificateEntry) {
            if (protectionParameter == null) {
                certificate = ((KeyStore.TrustedCertificateEntry) entry).getTrustedCertificate();
                privateKey = null;
            } else {
                throw new KeyStoreException("Certificate cannot use protParam");
            }
        } else if (entry instanceof KeyStore.PrivateKeyEntry) {
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
            certificate = privateKeyEntry.getCertificate();
            privateKey = privateKeyEntry.getPrivateKey();
        } else {
            throw new KeyStoreException("Unsupported KeyStore entry.");
        }
        PrivateKey privateKey2 = privateKey;
        if (certificate != null && !(certificate instanceof X509Certificate)) {
            throw new KeyStoreException("Certificate must be X509Certificate");
        }
        PinPolicy pinPolicy2 = PinPolicy.DEFAULT;
        TouchPolicy touchPolicy2 = TouchPolicy.DEFAULT;
        if (privateKey2 != null && protectionParameter != null) {
            if (protectionParameter instanceof h) {
                h hVar = (h) protectionParameter;
                pinPolicy = hVar.f55278a;
                touchPolicy = hVar.f55279b;
            } else {
                throw new KeyStoreException("protParam must be an instance of PivKeyStoreKeyParameters");
            }
        } else {
            pinPolicy = pinPolicy2;
            touchPolicy = touchPolicy2;
        }
        try {
            u(fromStringAlias, privateKey2, pinPolicy, touchPolicy, certificate);
        } catch (Exception e10) {
            throw new KeyStoreException(e10);
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) {
        Slot fromStringAlias = Slot.fromStringAlias(str);
        if (cArr == null) {
            if (certificateArr.length == 1) {
                Certificate certificate = certificateArr[0];
                if (certificate instanceof X509Certificate) {
                    try {
                        u(fromStringAlias, (PrivateKey) key, PinPolicy.DEFAULT, TouchPolicy.DEFAULT, (X509Certificate) certificate);
                        return;
                    } catch (Exception e10) {
                        throw new KeyStoreException(e10);
                    }
                }
                throw new KeyStoreException("Certificate must be X509Certificate");
            }
            throw new KeyStoreException("Certificate chain must be a single certificate, or empty");
        }
        throw new KeyStoreException("Password can not be set");
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        return Slot.values().length;
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) {
        if (loadStoreParameter != null) {
            throw new InvalidParameterException("KeyStore must be loaded with null");
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) {
        throw new KeyStoreException("Use setKeyEntry with a PrivateKey instance instead of byte[]");
    }
}
