package dn;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
/* loaded from: classes5.dex */
public class f implements d {

    /* renamed from: a  reason: collision with root package name */
    protected final String f41538a;

    public f(String str) {
        this.f41538a = str;
    }

    @Override // dn.d
    public Cipher a(String str) {
        return Cipher.getInstance(str, this.f41538a);
    }

    @Override // dn.d
    public KeyAgreement b(String str) {
        return KeyAgreement.getInstance(str, this.f41538a);
    }

    @Override // dn.d
    public KeyFactory c(String str) {
        return KeyFactory.getInstance(str, this.f41538a);
    }

    @Override // dn.d
    public AlgorithmParameters e(String str) {
        return AlgorithmParameters.getInstance(str, this.f41538a);
    }
}
