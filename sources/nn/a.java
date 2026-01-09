package nn;

import dn.f;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class a extends mn.a {

    /* renamed from: b  reason: collision with root package name */
    private c f49287b;

    /* renamed from: c  reason: collision with root package name */
    private Map f49288c;

    /* renamed from: d  reason: collision with root package name */
    private PrivateKey f49289d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49290e;

    public a(km.a aVar, PrivateKey privateKey) {
        super(aVar);
        this.f49287b = new c(new dn.c());
        this.f49288c = new HashMap();
        this.f49289d = privateKey;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r4.length == 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public mn.d b(km.a r6, byte[] r7) {
        /*
            r5 = this;
            nn.c r0 = r5.f49287b     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            km.a r1 = r5.a()     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            org.bouncycastle.asn1.q r1 = r1.h()     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            java.util.Map r2 = r5.f49288c     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            javax.crypto.Cipher r0 = r0.b(r1, r2)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            nn.c r1 = r5.f49287b     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            km.a r2 = r5.a()     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            java.security.AlgorithmParameters r1 = r1.a(r2)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            r2 = 4
            r3 = 0
            if (r1 == 0) goto L24
            java.security.PrivateKey r4 = r5.f49289d     // Catch: java.lang.Throwable -> L47
            r0.init(r2, r4, r1)     // Catch: java.lang.Throwable -> L47
            goto L29
        L24:
            java.security.PrivateKey r4 = r5.f49289d     // Catch: java.lang.Throwable -> L47
            r0.init(r2, r4)     // Catch: java.lang.Throwable -> L47
        L29:
            nn.c r2 = r5.f49287b     // Catch: java.lang.Throwable -> L47
            org.bouncycastle.asn1.q r4 = r6.h()     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = r2.c(r4)     // Catch: java.lang.Throwable -> L47
            r4 = 3
            java.security.Key r2 = r0.unwrap(r7, r2, r4)     // Catch: java.lang.Throwable -> L47
            boolean r4 = r5.f49290e     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L46
            byte[] r4 = r2.getEncoded()
            if (r4 == 0) goto L47
            int r4 = r4.length
            if (r4 != 0) goto L46
            goto L47
        L46:
            r3 = r2
        L47:
            if (r3 != 0) goto L68
            r2 = 2
            if (r1 == 0) goto L52
            java.security.PrivateKey r3 = r5.f49289d     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            r0.init(r2, r3, r1)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            goto L57
        L52:
            java.security.PrivateKey r1 = r5.f49289d     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            r0.init(r2, r1)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
        L57:
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            byte[] r7 = r0.doFinal(r7)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            org.bouncycastle.asn1.q r0 = r6.h()     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            java.lang.String r0 = r0.w()     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            r3.<init>(r7, r0)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
        L68:
            nn.b r7 = new nn.b     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            r7.<init>(r6, r3)     // Catch: java.security.InvalidAlgorithmParameterException -> L6e javax.crypto.BadPaddingException -> L8a javax.crypto.IllegalBlockSizeException -> La6 java.security.InvalidKeyException -> Lc2
            return r7
        L6e:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "invalid algorithm parameters: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L8a:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "bad padding: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        La6:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "illegal blocksize: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        Lc2:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "key invalid: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: nn.a.b(km.a, byte[]):mn.d");
    }

    public a c(q qVar, String str) {
        this.f49288c.put(qVar, str);
        return this;
    }

    public a d(boolean z10) {
        this.f49290e = z10;
        return this;
    }

    public a e(String str) {
        this.f49287b = new c(new f(str));
        return this;
    }
}
