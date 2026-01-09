package com.yubico.yubikit.piv;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.yubico.yubikit.core.application.BadResponseException;
import com.yubico.yubikit.core.smartcard.ApduException;
import com.yubico.yubikit.core.smartcard.ApduFormat;
import com.yubico.yubikit.piv.KeyType;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
import ti.c;
import vi.d;
import vi.e;
import wi.f;
import wi.g;
/* compiled from: PivSession.java */
/* loaded from: classes5.dex */
public class a extends ti.a<a> {

    /* renamed from: e  reason: collision with root package name */
    public static final c<a> f41218e = new c.a("Curve P384", 4, 0, 0);

    /* renamed from: f  reason: collision with root package name */
    public static final c<a> f41219f = new c.a("PIN/Touch Policy", 4, 0, 0);

    /* renamed from: g  reason: collision with root package name */
    public static final c<a> f41220g = new c.a("Cached Touch Policy", 4, 3, 0);

    /* renamed from: h  reason: collision with root package name */
    public static final c<a> f41221h = new c.a("Attestation", 4, 3, 0);

    /* renamed from: i  reason: collision with root package name */
    public static final c<a> f41222i = new c.a("Serial Number", 5, 0, 0);

    /* renamed from: j  reason: collision with root package name */
    public static final c<a> f41223j = new c.a("Metadata", 5, 3, 0);

    /* renamed from: k  reason: collision with root package name */
    public static final c<a> f41224k = new c.a("AES Management Key", 5, 4, 0);

    /* renamed from: l  reason: collision with root package name */
    public static final c<a> f41225l = new C0498a("RSA key generation");

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f41226m = {48, 89, 48, 19, 6, 7, 42, -122, 72, -50, 61, 2, 1, 6, 8, 42, -122, 72, -50, 61, 3, 1, 7, 3, 66, 0};

    /* renamed from: n  reason: collision with root package name */
    private static final byte[] f41227n = {48, 118, 48, 16, 6, 7, 42, -122, 72, -50, 61, 2, 1, 6, 5, 43, -127, 4, 0, 34, 3, 98, 0};

    /* renamed from: a  reason: collision with root package name */
    private final e f41228a;

    /* renamed from: b  reason: collision with root package name */
    private final si.b f41229b;

    /* renamed from: c  reason: collision with root package name */
    private int f41230c = 3;

    /* renamed from: d  reason: collision with root package name */
    private int f41231d = 3;

    /* compiled from: PivSession.java */
    /* renamed from: com.yubico.yubikit.piv.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0498a extends c<a> {
        C0498a(String str) {
            super(str);
        }

        @Override // ti.c
        public boolean b(si.b bVar) {
            if (!bVar.f(4, 2, 6) && !bVar.e(4, 3, 5)) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PivSession.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41232a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f41233b;

        static {
            int[] iArr = new int[KeyType.values().length];
            f41233b = iArr;
            try {
                iArr[KeyType.ECCP256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41233b[KeyType.ECCP384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[KeyType.Algorithm.values().length];
            f41232a = iArr2;
            try {
                iArr2[KeyType.Algorithm.RSA.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41232a[KeyType.Algorithm.EC.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(d dVar) {
        e eVar = new e(dVar);
        this.f41228a = eVar;
        eVar.f(vi.c.f53924d);
        si.b d10 = si.b.d(eVar.k(new vi.a(0, -3, 0, 0, (byte[]) null)));
        this.f41229b = d10;
        eVar.b(d10);
        if (dVar.j1() && d10.e(4, 0, 0)) {
            eVar.n(ApduFormat.EXTENDED);
        }
    }

    private byte[] C0(Slot slot, KeyType keyType, byte[] bArr, boolean z10) {
        int i10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf((int) Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE), null);
        if (z10) {
            i10 = Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
        } else {
            i10 = Sdk$SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        linkedHashMap.put(Integer.valueOf(i10), bArr);
        try {
            return g.d(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, g.d(124, this.f41228a.k(new vi.a(0, -121, keyType.value, slot.value, new f(124, g.c(linkedHashMap)).a()))));
        } catch (ApduException e10) {
            if (27264 == e10.a()) {
                throw new ApduException(e10.a(), String.format(Locale.ROOT, "Make sure that %s key is generated on slot %02X", keyType.name(), Integer.valueOf(slot.value)));
            }
            throw e10;
        }
    }

    private X509Certificate T(byte[] bArr) {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
    }

    static List<BigInteger> V(byte[] bArr) {
        try {
            List<f> a10 = g.a(g.b(g.b(g.d(48, bArr)).get(4)).get(48));
            ArrayList arrayList = new ArrayList();
            for (f fVar : a10) {
                arrayList.add(new BigInteger(fVar.c()));
            }
            if (((BigInteger) arrayList.remove(0)).intValue() == 0) {
                return arrayList;
            }
            throw new UnsupportedEncodingException("Expected value 0");
        } catch (BadResponseException e10) {
            throw new UnsupportedEncodingException(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PublicKey a0(KeyType keyType, byte[] bArr) {
        Map<Integer, byte[]> b10 = g.b(bArr);
        try {
            if (keyType.params.f41216a == KeyType.Algorithm.RSA) {
                return o0(new BigInteger(1, b10.get(Integer.valueOf((int) Sdk$SDKError.Reason.EMPTY_TPAT_ERROR_VALUE))), new BigInteger(1, b10.get(Integer.valueOf((int) Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE))));
            }
            return i0(keyType, b10.get(Integer.valueOf((int) Sdk$SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static byte[] c0(char[] cArr) {
        ByteBuffer encode = StandardCharsets.UTF_8.encode(CharBuffer.wrap(cArr));
        try {
            int limit = encode.limit() - encode.position();
            if (limit <= 8) {
                byte[] copyOf = Arrays.copyOf(encode.array(), 8);
                Arrays.fill(copyOf, limit, 8, (byte) -1);
                return copyOf;
            }
            throw new IllegalArgumentException("PIN/PUK must be no longer than 8 bytes");
        } finally {
            Arrays.fill(encode.array(), (byte) 0);
        }
    }

    private static byte[] f(BigInteger bigInteger, int i10) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i10) {
            return byteArray;
        }
        if (byteArray.length > i10) {
            return Arrays.copyOfRange(byteArray, byteArray.length - i10, byteArray.length);
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(byteArray, 0, bArr, i10 - byteArray.length, byteArray.length);
        return bArr;
    }

    static PublicKey i0(KeyType keyType, byte[] bArr) {
        byte[] bArr2;
        int i10 = b.f41233b[keyType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                bArr2 = f41227n;
            } else {
                throw new IllegalArgumentException("Unsupported key type");
            }
        } else {
            bArr2 = f41226m;
        }
        return KeyFactory.getInstance(keyType.params.f41216a.name()).generatePublic(new X509EncodedKeySpec(ByteBuffer.allocate(bArr2.length + bArr.length).put(bArr2).put(bArr).array()));
    }

    static PublicKey o0(BigInteger bigInteger, BigInteger bigInteger2) {
        return KeyFactory.getInstance(KeyType.Algorithm.RSA.name()).generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
    }

    private xi.b w(byte b10) {
        boolean z10;
        c(f41223j);
        Map<Integer, byte[]> b11 = g.b(this.f41228a.k(new vi.a(0, -9, 0, b10, (byte[]) null)));
        byte[] bArr = b11.get(6);
        if (b11.get(5)[0] != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new xi.b(z10, bArr[0], bArr[1]);
    }

    private int x(int i10) {
        if (i10 == 27011) {
            return 0;
        }
        if (this.f41229b.f(1, 0, 4)) {
            if (i10 >= 25344 && i10 <= 25599) {
                return i10 & LoaderCallbackInterface.INIT_FAILED;
            }
            return -1;
        } else if (i10 >= 25536 && i10 <= 25551) {
            return i10 & 15;
        } else {
            return -1;
        }
    }

    public byte[] B0(Slot slot, KeyType keyType, byte[] bArr) {
        KeyType.c cVar = keyType.params;
        int i10 = cVar.f41217b / 8;
        if (bArr.length > i10) {
            if (cVar.f41216a == KeyType.Algorithm.EC) {
                bArr = Arrays.copyOf(bArr, i10);
            } else {
                throw new IllegalArgumentException("Payload too large for key");
            }
        } else if (bArr.length < i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, i10 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        return C0(slot, keyType, bArr, false);
    }

    public void G0(char[] cArr) {
        try {
            this.f41228a.k(new vi.a(0, 32, 0, -128, c0(cArr)));
            this.f41230c = this.f41231d;
        } catch (ApduException e10) {
            int x10 = x(e10.a());
            if (x10 >= 0) {
                this.f41230c = x10;
                throw new InvalidPinException(x10);
            }
            throw e10;
        }
    }

    @Override // ti.a
    public si.b b() {
        return this.f41229b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f41228a.close();
    }

    public byte[] k(Slot slot, ECPublicKey eCPublicKey) {
        KeyType fromKey = KeyType.fromKey(eCPublicKey);
        int i10 = fromKey.params.f41217b / 8;
        return C0(slot, fromKey, ByteBuffer.allocate((i10 * 2) + 1).put((byte) 4).put(f(eCPublicKey.getW().getAffineX(), i10)).put(f(eCPublicKey.getW().getAffineY(), i10)).array(), true);
    }

    public void n(KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy, boolean z10) {
        if (this.f41229b.f52487a == 0) {
            return;
        }
        if (keyType == KeyType.ECCP384) {
            c(f41218e);
        }
        if (pinPolicy != PinPolicy.DEFAULT || touchPolicy != TouchPolicy.DEFAULT) {
            c(f41219f);
            if (touchPolicy == TouchPolicy.CACHED) {
                c(f41220g);
            }
        }
        if (z10 && keyType.params.f41216a == KeyType.Algorithm.RSA) {
            c(f41225l);
        }
        if (this.f41229b.e(4, 4, 0) && this.f41229b.f(4, 5, 0)) {
            if (keyType != KeyType.RSA1024) {
                if (pinPolicy == PinPolicy.NEVER) {
                    throw new UnsupportedOperationException("PinPolicy.NEVER is not allowed on YubiKey FIPS");
                }
                return;
            }
            throw new UnsupportedOperationException("RSA 1024 is not supported on YubiKey FIPS");
        }
    }

    public void q(Slot slot) {
        u0(slot.objectId, null);
    }

    public void q0(Slot slot, X509Certificate x509Certificate) {
        try {
            byte[] encoded = x509Certificate.getEncoded();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(112, encoded);
            linkedHashMap.put(113, new byte[1]);
            linkedHashMap.put(254, null);
            u0(slot.objectId, g.c(linkedHashMap));
        } catch (CertificateEncodingException e10) {
            throw new IllegalArgumentException("Failed to get encoded version of certificate", e10);
        }
    }

    public PublicKey r(Slot slot, KeyType keyType, PinPolicy pinPolicy, TouchPolicy touchPolicy) {
        n(keyType, pinPolicy, touchPolicy, true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(128, new byte[]{keyType.value});
        if (pinPolicy != PinPolicy.DEFAULT) {
            linkedHashMap.put(170, new byte[]{(byte) pinPolicy.value});
        }
        if (touchPolicy != TouchPolicy.DEFAULT) {
            linkedHashMap.put(171, new byte[]{(byte) touchPolicy.value});
        }
        return a0(keyType, g.d(32585, this.f41228a.k(new vi.a(0, 71, 0, slot.value, new f(-84, g.c(linkedHashMap)).a()))));
    }

    public X509Certificate s(Slot slot) {
        Map<Integer, byte[]> b10 = g.b(t(slot.objectId));
        byte[] bArr = b10.get(113);
        if (bArr != null && bArr.length > 0 && bArr[0] != 0) {
            throw new BadResponseException("Compressed certificates are not supported");
        }
        try {
            return T(b10.get(112));
        } catch (CertificateException e10) {
            throw new BadResponseException("Failed to parse certificate: ", e10);
        }
    }

    public KeyType s0(Slot slot, PrivateKey privateKey, PinPolicy pinPolicy, TouchPolicy touchPolicy) {
        List<BigInteger> V;
        char c10;
        KeyType fromKey = KeyType.fromKey(privateKey);
        n(fromKey, pinPolicy, touchPolicy, false);
        KeyType.c cVar = fromKey.params;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = b.f41232a[cVar.f41216a.ordinal()];
        if (i10 == 1) {
            if (privateKey instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
                V = Arrays.asList(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient());
            } else if ("PKCS#8".equals(privateKey.getFormat())) {
                V = V(privateKey.getEncoded());
            } else {
                throw new UnsupportedEncodingException("Unsupported private key encoding");
            }
            if (V.get(1).intValue() == 65537) {
                int i11 = (cVar.f41217b / 8) / 2;
                linkedHashMap.put(1, f(V.get(3), i11));
                linkedHashMap.put(2, f(V.get(4), i11));
                linkedHashMap.put(3, f(V.get(5), i11));
                linkedHashMap.put(4, f(V.get(6), i11));
                linkedHashMap.put(5, f(V.get(7), i11));
            } else {
                throw new UnsupportedEncodingException("Unsupported RSA public exponent");
            }
        } else if (i10 == 2) {
            linkedHashMap.put(6, f(((ECPrivateKey) privateKey).getS(), cVar.f41217b / 8));
        }
        if (pinPolicy != PinPolicy.DEFAULT) {
            c10 = 0;
            linkedHashMap.put(170, new byte[]{(byte) pinPolicy.value});
        } else {
            c10 = 0;
        }
        if (touchPolicy != TouchPolicy.DEFAULT) {
            byte[] bArr = new byte[1];
            bArr[c10] = (byte) touchPolicy.value;
            linkedHashMap.put(171, bArr);
        }
        this.f41228a.k(new vi.a(0, -2, fromKey.value, slot.value, g.c(linkedHashMap)));
        return fromKey;
    }

    public byte[] t(int i10) {
        return g.d(83, this.f41228a.k(new vi.a(0, -53, 63, (int) LoaderCallbackInterface.INIT_FAILED, new f(92, xi.a.a(i10)).a())));
    }

    public int u() {
        if (d(f41223j)) {
            return v().a();
        }
        try {
            this.f41228a.k(new vi.a(0, 32, 0, -128, (byte[]) null));
            return this.f41230c;
        } catch (ApduException e10) {
            int x10 = x(e10.a());
            if (x10 >= 0) {
                this.f41230c = x10;
                return x10;
            }
            throw e10;
        }
    }

    public void u0(int i10, byte[] bArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(92, xi.a.a(i10));
        linkedHashMap.put(83, bArr);
        this.f41228a.k(new vi.a(0, -37, 63, (int) LoaderCallbackInterface.INIT_FAILED, g.c(linkedHashMap)));
    }

    public xi.b v() {
        return w(Byte.MIN_VALUE);
    }

    public com.yubico.yubikit.piv.b y(Slot slot) {
        boolean z10;
        c(f41223j);
        Map<Integer, byte[]> b10 = g.b(this.f41228a.k(new vi.a(0, -9, 0, slot.value, (byte[]) null)));
        byte[] bArr = b10.get(2);
        KeyType fromValue = KeyType.fromValue(b10.get(1)[0]);
        PinPolicy fromValue2 = PinPolicy.fromValue(bArr[0]);
        TouchPolicy fromValue3 = TouchPolicy.fromValue(bArr[1]);
        if (b10.get(3)[0] == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new com.yubico.yubikit.piv.b(fromValue, fromValue2, fromValue3, z10, b10.get(4));
    }
}
