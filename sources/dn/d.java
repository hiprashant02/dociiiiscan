package dn;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
/* loaded from: classes5.dex */
public interface d {
    Cipher a(String str);

    KeyAgreement b(String str);

    KeyFactory c(String str);

    AlgorithmParameters e(String str);
}
