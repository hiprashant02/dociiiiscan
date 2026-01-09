package dn;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
/* loaded from: classes5.dex */
public class c implements d {
    @Override // dn.d
    public Cipher a(String str) {
        return Cipher.getInstance(str);
    }

    @Override // dn.d
    public KeyAgreement b(String str) {
        return KeyAgreement.getInstance(str);
    }

    @Override // dn.d
    public KeyFactory c(String str) {
        return KeyFactory.getInstance(str);
    }

    @Override // dn.d
    public AlgorithmParameters e(String str) {
        return AlgorithmParameters.getInstance(str);
    }
}
