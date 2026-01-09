package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.ExceptionConverter;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: PdfEncryption.java */
/* loaded from: classes4.dex */
public class i1 {

    /* renamed from: u  reason: collision with root package name */
    private static final byte[] f29645u = {40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, Byte.MIN_VALUE, 47, 12, -87, -2, 100, 83, 105, 122};

    /* renamed from: v  reason: collision with root package name */
    private static final byte[] f29646v = {115, 65, 108, 84};

    /* renamed from: w  reason: collision with root package name */
    private static final byte[] f29647w = {-1, -1, -1, -1};

    /* renamed from: x  reason: collision with root package name */
    static long f29648x = System.currentTimeMillis();

    /* renamed from: a  reason: collision with root package name */
    byte[] f29649a;

    /* renamed from: b  reason: collision with root package name */
    int f29650b;

    /* renamed from: c  reason: collision with root package name */
    byte[] f29651c;

    /* renamed from: d  reason: collision with root package name */
    byte[] f29652d;

    /* renamed from: e  reason: collision with root package name */
    MessageDigest f29653e;

    /* renamed from: f  reason: collision with root package name */
    byte[] f29654f;

    /* renamed from: g  reason: collision with root package name */
    byte[] f29655g;

    /* renamed from: h  reason: collision with root package name */
    byte[] f29656h;

    /* renamed from: i  reason: collision with root package name */
    byte[] f29657i;

    /* renamed from: j  reason: collision with root package name */
    byte[] f29658j;

    /* renamed from: k  reason: collision with root package name */
    protected v2 f29659k;

    /* renamed from: l  reason: collision with root package name */
    int f29660l;

    /* renamed from: m  reason: collision with root package name */
    byte[] f29661m;

    /* renamed from: n  reason: collision with root package name */
    private int f29662n;

    /* renamed from: o  reason: collision with root package name */
    private mf.b f29663o;

    /* renamed from: p  reason: collision with root package name */
    private int f29664p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f29665q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f29666r;

    /* renamed from: s  reason: collision with root package name */
    private int f29667s;

    /* renamed from: t  reason: collision with root package name */
    public int f29668t;

    public i1() {
        this.f29652d = new byte[5];
        this.f29654f = new byte[32];
        this.f29655g = new byte[32];
        this.f29659k = null;
        this.f29663o = new mf.b();
        try {
            this.f29653e = MessageDigest.getInstance("MD5");
            this.f29659k = new v2();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    private void A(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        D(bArr, bArr2, bArr3, i10);
        E();
    }

    private void D(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        this.f29661m = bArr;
        this.f29654f = bArr3;
        this.f29660l = i10;
        this.f29651c = new byte[this.f29664p / 8];
        this.f29653e.reset();
        this.f29653e.update(bArr2);
        this.f29653e.update(bArr3);
        this.f29653e.update(new byte[]{(byte) i10, (byte) (i10 >> 8), (byte) (i10 >> 16), (byte) (i10 >> 24)}, 0, 4);
        if (bArr != null) {
            this.f29653e.update(bArr);
        }
        if (!this.f29665q) {
            this.f29653e.update(f29647w);
        }
        byte[] bArr4 = new byte[this.f29651c.length];
        System.arraycopy(this.f29653e.digest(), 0, bArr4, 0, this.f29651c.length);
        int i11 = this.f29662n;
        if (i11 == 3 || i11 == 4) {
            for (int i12 = 0; i12 < 50; i12++) {
                System.arraycopy(this.f29653e.digest(bArr4), 0, bArr4, 0, this.f29651c.length);
            }
        }
        byte[] bArr5 = this.f29651c;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    private void E() {
        byte[] bArr;
        int i10 = this.f29662n;
        if (i10 != 3 && i10 != 4) {
            this.f29663o.e(this.f29651c);
            this.f29663o.d(f29645u, this.f29655g);
            return;
        }
        this.f29653e.update(f29645u);
        byte[] digest = this.f29653e.digest(this.f29661m);
        System.arraycopy(digest, 0, this.f29655g, 0, 16);
        for (int i11 = 16; i11 < 32; i11++) {
            this.f29655g[i11] = 0;
        }
        for (int i12 = 0; i12 < 20; i12++) {
            int i13 = 0;
            while (true) {
                bArr = this.f29651c;
                if (i13 < bArr.length) {
                    digest[i13] = (byte) (bArr[i13] ^ i12);
                    i13++;
                }
            }
            this.f29663o.f(digest, 0, bArr.length);
            this.f29663o.b(this.f29655g, 0, 16);
        }
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        byte[] digest = this.f29653e.digest(bArr2);
        int i10 = this.f29662n;
        if (i10 != 3 && i10 != 4) {
            this.f29663o.f(digest, 0, 5);
            this.f29663o.d(bArr, bArr3);
        } else {
            int i11 = this.f29664p / 8;
            byte[] bArr4 = new byte[i11];
            for (int i12 = 0; i12 < 50; i12++) {
                System.arraycopy(this.f29653e.digest(digest), 0, digest, 0, i11);
            }
            System.arraycopy(bArr, 0, bArr3, 0, 32);
            for (int i13 = 0; i13 < 20; i13++) {
                for (int i14 = 0; i14 < i11; i14++) {
                    bArr4[i14] = (byte) (digest[i14] ^ i13);
                }
                this.f29663o.e(bArr4);
                this.f29663o.a(bArr3);
            }
        }
        return bArr3;
    }

    public static byte[] f() {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            long currentTimeMillis = System.currentTimeMillis();
            long freeMemory = Runtime.getRuntime().freeMemory();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(currentTimeMillis);
            sb2.append("+");
            sb2.append(freeMemory);
            sb2.append("+");
            long j10 = f29648x;
            f29648x = 1 + j10;
            sb2.append(j10);
            return messageDigest.digest(sb2.toString().getBytes());
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static h2 g(byte[] bArr) {
        return h(bArr, f());
    }

    public static h2 h(byte[] bArr, byte[] bArr2) {
        try {
            e eVar = new e(90);
            eVar.c('[').c('<');
            for (int i10 = 0; i10 < 16 && i10 < bArr.length; i10++) {
                eVar.t(bArr[i10]);
            }
            eVar.c('>').c('<');
            for (int i11 = 0; i11 < 16 && i11 < bArr2.length; i11++) {
                eVar.t(bArr2[i11]);
            }
            eVar.c('>').c(']');
            y1 y1Var = new y1(eVar.V());
            eVar.close();
            return y1Var;
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    private byte[] s(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        if (bArr == null) {
            System.arraycopy(f29645u, 0, bArr2, 0, 32);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 32));
            if (bArr.length < 32) {
                System.arraycopy(f29645u, 0, bArr2, bArr.length, 32 - bArr.length);
            }
        }
        return bArr2;
    }

    private void x(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i10) {
        D(bArr, c(bArr4, bArr2), bArr4, i10);
        E();
    }

    public void B(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        A(bArr, s(bArr2), bArr3, i10);
    }

    public void C(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, int i10) {
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(2, new SecretKeySpec(p(bArr2, Arrays.copyOfRange(bArr3, 40, 48), null), AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        this.f29649a = cipher.update(bArr4, 0, bArr4.length);
        this.f29654f = bArr5;
        this.f29655g = bArr3;
        this.f29661m = bArr;
        this.f29660l = i10;
    }

    public int a(int i10) {
        int i11 = this.f29662n;
        if (i11 != 4 && i11 != 6) {
            return i10;
        }
        return (i10 & 2147483632) + 32;
    }

    void b(byte[] bArr) {
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        if (bArr == null) {
            bArr = new byte[0];
        } else if (bArr.length > 127) {
            bArr = Arrays.copyOf(bArr, 127);
        }
        byte[] b10 = mf.c.b(16);
        byte[] bArr2 = new byte[48];
        this.f29654f = bArr2;
        System.arraycopy(b10, 0, bArr2, 32, 16);
        System.arraycopy(p(bArr, Arrays.copyOf(b10, 8), this.f29655g), 0, this.f29654f, 0, 32);
        cipher.init(1, new SecretKeySpec(p(bArr, Arrays.copyOfRange(b10, 8, 16), this.f29655g), AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        this.f29656h = cipher.update(this.f29649a, 0, this.f29650b);
    }

    void d(int i10) {
        int i11;
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        byte[] bArr = new byte[16];
        bArr[0] = (byte) (i10 & LoaderCallbackInterface.INIT_FAILED);
        bArr[1] = (byte) ((65280 & i10) >> 8);
        bArr[2] = (byte) ((16711680 & i10) >> 16);
        bArr[3] = (byte) ((i10 & (-16777216)) >> 24);
        bArr[4] = -1;
        bArr[5] = -1;
        bArr[6] = -1;
        bArr[7] = -1;
        if (this.f29665q) {
            i11 = 84;
        } else {
            i11 = 70;
        }
        bArr[8] = (byte) i11;
        bArr[9] = 97;
        bArr[10] = 100;
        bArr[11] = 98;
        System.arraycopy(mf.c.b(4), 0, bArr, 12, 4);
        cipher.init(1, new SecretKeySpec(this.f29649a, AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        this.f29658j = cipher.update(bArr, 0, 16);
    }

    void e(byte[] bArr) {
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        if (bArr == null) {
            bArr = new byte[0];
        } else if (bArr.length > 127) {
            bArr = Arrays.copyOf(bArr, 127);
        }
        byte[] b10 = mf.c.b(16);
        byte[] bArr2 = new byte[48];
        this.f29655g = bArr2;
        System.arraycopy(b10, 0, bArr2, 32, 16);
        System.arraycopy(p(bArr, Arrays.copyOf(b10, 8), null), 0, this.f29655g, 0, 32);
        cipher.init(1, new SecretKeySpec(p(bArr, Arrays.copyOfRange(b10, 8, 16), null), AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        this.f29657i = cipher.update(this.f29649a, 0, this.f29650b);
    }

    public boolean i(byte[] bArr) {
        boolean z10;
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(2, new SecretKeySpec(this.f29649a, AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        byte[] update = cipher.update(bArr, 0, bArr.length);
        byte b10 = update[2];
        this.f29660l = (update[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((update[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        if (update[8] == 84) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f29665q = z10;
        if (update[9] != 97 || update[10] != 100 || update[11] != 98) {
            return false;
        }
        return true;
    }

    public byte[] j(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            y3 l10 = l();
            byte[] b10 = l10.b(bArr, 0, bArr.length);
            if (b10 != null) {
                byteArrayOutputStream.write(b10);
            }
            byte[] a10 = l10.a();
            if (a10 != null) {
                byteArrayOutputStream.write(a10);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public byte[] k(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f0 n10 = n(byteArrayOutputStream);
            n10.write(bArr);
            n10.b();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public y3 l() {
        return new y3(this.f29649a, 0, this.f29650b, this.f29662n);
    }

    public d1 m() {
        d1 d1Var = new d1();
        if (this.f29659k.e() > 0) {
            d1Var.D(a2.N4, a2.f29213r9);
            a2 a2Var = a2.f29273w9;
            d1Var.D(a2Var, new d2(this.f29662n));
            try {
                p0 d10 = this.f29659k.d();
                int i10 = this.f29662n;
                if (i10 == 2) {
                    d1Var.D(a2.f29192pc, new d2(1));
                    d1Var.D(a2.Ua, a2.f29181p);
                    d1Var.D(a2.C9, d10);
                } else if (i10 == 3 && this.f29665q) {
                    d1Var.D(a2.f29192pc, new d2(2));
                    d1Var.D(a2.T6, new d2(128));
                    d1Var.D(a2.Ua, a2.f29181p);
                    d1Var.D(a2.C9, d10);
                } else {
                    d1Var.D(a2Var, new d2(4));
                    d1Var.D(a2.f29192pc, new d2(4));
                    d1Var.D(a2.Ua, a2.f29193q);
                    d1 d1Var2 = new d1();
                    d1Var2.D(a2.C9, d10);
                    if (!this.f29665q) {
                        d1Var2.D(a2.f29208r4, q0.f29844f);
                    }
                    if (this.f29662n == 4) {
                        d1Var2.D(a2.J0, a2.f29253v);
                    } else {
                        d1Var2.D(a2.J0, a2.f29204qc);
                    }
                    d1 d1Var3 = new d1();
                    a2 a2Var2 = a2.f29279x3;
                    d1Var3.D(a2Var2, d1Var2);
                    d1Var.D(a2.I0, d1Var3);
                    if (this.f29666r) {
                        d1Var.D(a2.f29100i4, a2Var2);
                        a2 a2Var3 = a2.Oa;
                        a2 a2Var4 = a2.f29077g6;
                        d1Var.D(a2Var3, a2Var4);
                        d1Var.D(a2.Na, a2Var4);
                    } else {
                        d1Var.D(a2.Oa, a2Var2);
                        d1Var.D(a2.Na, a2Var2);
                    }
                }
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(IDevicePopManager.SHA_1);
                    messageDigest.update(this.f29659k.f());
                    for (int i11 = 0; i11 < this.f29659k.e(); i11++) {
                        messageDigest.update(this.f29659k.c(i11));
                    }
                    if (!this.f29665q) {
                        messageDigest.update(new byte[]{-1, -1, -1, -1});
                    }
                    w(messageDigest.digest(), this.f29664p);
                } catch (Exception e10) {
                    throw new ExceptionConverter(e10);
                }
            } catch (Exception e11) {
                throw new ExceptionConverter(e11);
            }
        } else {
            d1Var.D(a2.N4, a2.Ja);
            d1Var.D(a2.W7, new y1(w0.J(this.f29654f)));
            d1Var.D(a2.Xb, new y1(w0.J(this.f29655g)));
            d1Var.D(a2.f29296y8, new d2(this.f29660l));
            a2 a2Var5 = a2.f29273w9;
            d1Var.D(a2Var5, new d2(this.f29662n));
            int i12 = this.f29662n;
            if (i12 == 2) {
                d1Var.D(a2.f29192pc, new d2(1));
            } else if (i12 == 3 && this.f29665q) {
                d1Var.D(a2.f29192pc, new d2(2));
                d1Var.D(a2.T6, new d2(128));
            } else if (i12 != 3 && i12 != 4) {
                if (i12 == 6) {
                    if (!this.f29665q) {
                        d1Var.D(a2.f29208r4, q0.f29844f);
                    }
                    d1Var.D(a2.f29192pc, new d2(5));
                    d1Var.D(a2.f29066f8, new y1(w0.J(this.f29656h)));
                    d1Var.D(a2.Yb, new y1(w0.J(this.f29657i)));
                    d1Var.D(a2.S8, new y1(w0.J(this.f29658j)));
                    a2 a2Var6 = a2.T6;
                    d1Var.D(a2Var6, new d2(256));
                    d1 d1Var4 = new d1();
                    d1Var4.D(a2Var6, new d2(32));
                    if (this.f29666r) {
                        d1Var4.D(a2.Q, a2.f29112j4);
                        d1Var.D(a2.f29100i4, a2.La);
                        a2 a2Var7 = a2.Oa;
                        a2 a2Var8 = a2.f29077g6;
                        d1Var.D(a2Var7, a2Var8);
                        d1Var.D(a2.Na, a2Var8);
                    } else {
                        d1Var4.D(a2.Q, a2.T3);
                        a2 a2Var9 = a2.Oa;
                        a2 a2Var10 = a2.La;
                        d1Var.D(a2Var9, a2Var10);
                        d1Var.D(a2.Na, a2Var10);
                    }
                    d1Var4.D(a2.J0, a2.f29265w);
                    d1 d1Var5 = new d1();
                    d1Var5.D(a2.La, d1Var4);
                    d1Var.D(a2.I0, d1Var5);
                }
            } else {
                if (!this.f29665q) {
                    d1Var.D(a2.f29208r4, q0.f29844f);
                }
                d1Var.D(a2Var5, new d2(4));
                d1Var.D(a2.f29192pc, new d2(4));
                a2 a2Var11 = a2.T6;
                d1Var.D(a2Var11, new d2(128));
                d1 d1Var6 = new d1();
                d1Var6.D(a2Var11, new d2(16));
                if (this.f29666r) {
                    d1Var6.D(a2.Q, a2.f29112j4);
                    d1Var.D(a2.f29100i4, a2.La);
                    a2 a2Var12 = a2.Oa;
                    a2 a2Var13 = a2.f29077g6;
                    d1Var.D(a2Var12, a2Var13);
                    d1Var.D(a2.Na, a2Var13);
                } else {
                    d1Var6.D(a2.Q, a2.T3);
                    a2 a2Var14 = a2.Oa;
                    a2 a2Var15 = a2.La;
                    d1Var.D(a2Var14, a2Var15);
                    d1Var.D(a2.Na, a2Var15);
                }
                if (this.f29662n == 4) {
                    d1Var6.D(a2.J0, a2.f29253v);
                } else {
                    d1Var6.D(a2.J0, a2.f29204qc);
                }
                d1 d1Var7 = new d1();
                d1Var7.D(a2.La, d1Var6);
                d1Var.D(a2.I0, d1Var7);
            }
        }
        return d1Var;
    }

    public f0 n(OutputStream outputStream) {
        return new f0(outputStream, this.f29649a, 0, this.f29650b, this.f29662n);
    }

    public h2 o() {
        return g(this.f29661m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] p(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4;
        MessageDigest messageDigest = MessageDigest.getInstance(KeyUtil.HMAC_KEY_HASH_ALGORITHM);
        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-384");
        MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-512");
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        int i10 = 0;
        if (bArr3 == null) {
            bArr4 = new byte[0];
        } else {
            bArr4 = bArr3;
        }
        messageDigest.update(bArr);
        messageDigest.update(bArr2);
        messageDigest.update(bArr4);
        byte[] digest = messageDigest.digest();
        if (this.f29668t == 5) {
            return digest;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= 64 && i12 <= i11 - 32) {
                return Arrays.copyOf(digest, 32);
            }
            int length = bArr.length + digest.length + bArr4.length;
            int i13 = length * 64;
            byte[] bArr5 = new byte[i13];
            System.arraycopy(bArr, i10, bArr5, i10, bArr.length);
            System.arraycopy(digest, i10, bArr5, bArr.length, digest.length);
            System.arraycopy(bArr4, i10, bArr5, bArr.length + digest.length, bArr4.length);
            int i14 = 1;
            for (int i15 = 64; i14 < i15; i15 = 64) {
                System.arraycopy(bArr5, i10, bArr5, length * i14, length);
                i14++;
            }
            cipher.init(1, new SecretKeySpec(Arrays.copyOf(digest, 16), AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(Arrays.copyOfRange(digest, 16, 32)));
            i10 = 0;
            byte[] update = cipher.update(bArr5, 0, i13);
            int i16 = update[update.length - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int intValue = new BigInteger(1, Arrays.copyOf(update, 16)).remainder(BigInteger.valueOf(3L)).intValue();
            if (intValue != 0) {
                if (intValue != 1) {
                    if (intValue == 2) {
                        digest = messageDigest3.digest(update);
                    }
                } else {
                    digest = messageDigest2.digest(update);
                }
            } else {
                digest = messageDigest.digest(update);
            }
            i11++;
            i12 = i16;
        }
    }

    public boolean q() {
        return this.f29666r;
    }

    public boolean r() {
        return this.f29665q;
    }

    public void t(int i10, int i11) {
        boolean z10;
        boolean z11;
        this.f29667s = i10;
        if ((i10 & 8) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f29665q = z10;
        if ((i10 & 24) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f29666r = z11;
        int i12 = i10 & 7;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 4) {
                        this.f29664p = 256;
                        this.f29650b = 32;
                        this.f29662n = 6;
                        return;
                    }
                    throw new IllegalArgumentException(p003if.a.a("no.valid.encryption.mode"));
                }
                this.f29664p = 128;
                this.f29662n = 4;
                return;
            }
            this.f29666r = false;
            if (i11 > 0) {
                this.f29664p = i11;
            } else {
                this.f29664p = 128;
            }
            this.f29662n = 3;
            return;
        }
        this.f29665q = true;
        this.f29666r = false;
        this.f29664p = 40;
        this.f29662n = 2;
    }

    public void u(int i10, int i11) {
        if (this.f29662n >= 6) {
            return;
        }
        this.f29653e.reset();
        byte[] bArr = this.f29652d;
        bArr[0] = (byte) i10;
        bArr[1] = (byte) (i10 >> 8);
        bArr[2] = (byte) (i10 >> 16);
        bArr[3] = (byte) i11;
        bArr[4] = (byte) (i11 >> 8);
        this.f29653e.update(this.f29651c);
        this.f29653e.update(this.f29652d);
        if (this.f29662n == 4) {
            this.f29653e.update(f29646v);
        }
        this.f29649a = this.f29653e.digest();
        int length = this.f29651c.length + 5;
        this.f29650b = length;
        if (length > 16) {
            this.f29650b = 16;
        }
    }

    public void v(byte[] bArr, byte[] bArr2, int i10) {
        int i11;
        if (bArr2 == null || bArr2.length == 0) {
            bArr2 = this.f29653e.digest(f());
        }
        int i12 = this.f29662n;
        if (i12 != 3 && i12 != 4 && i12 != 6) {
            i11 = -64;
        } else {
            i11 = -3904;
        }
        int i13 = (i10 | i11) & (-4);
        this.f29660l = i13;
        this.f29661m = f();
        if (this.f29662n < 6) {
            byte[] s10 = s(bArr);
            byte[] c10 = c(s10, s(bArr2));
            this.f29654f = c10;
            A(this.f29661m, s10, c10, i13);
            return;
        }
        try {
            this.f29649a = mf.c.b(32);
            this.f29650b = 32;
            e(bArr);
            b(bArr2);
            d(i13);
        } catch (GeneralSecurityException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public void w(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10 / 8];
        this.f29651c = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
    }

    public void y(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i10) {
        x(bArr, s(bArr2), bArr3, bArr4, i10);
    }

    public void z(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, int i10) {
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(2, new SecretKeySpec(p(bArr2, Arrays.copyOfRange(bArr5, 40, 48), bArr3), AES256KeyLoader.AES_ALGORITHM), new IvParameterSpec(new byte[16]));
        this.f29649a = cipher.update(bArr6, 0, bArr6.length);
        this.f29654f = bArr5;
        this.f29655g = bArr3;
        this.f29661m = bArr;
        this.f29660l = i10;
    }

    public i1(i1 i1Var) {
        this();
        byte[] bArr = i1Var.f29651c;
        if (bArr != null) {
            this.f29651c = (byte[]) bArr.clone();
        }
        this.f29654f = (byte[]) i1Var.f29654f.clone();
        this.f29655g = (byte[]) i1Var.f29655g.clone();
        this.f29660l = i1Var.f29660l;
        byte[] bArr2 = i1Var.f29661m;
        if (bArr2 != null) {
            this.f29661m = (byte[]) bArr2.clone();
        }
        this.f29662n = i1Var.f29662n;
        this.f29664p = i1Var.f29664p;
        this.f29665q = i1Var.f29665q;
        this.f29666r = i1Var.f29666r;
        this.f29659k = i1Var.f29659k;
        byte[] bArr3 = i1Var.f29657i;
        if (bArr3 != null) {
            this.f29657i = (byte[]) bArr3.clone();
        }
        byte[] bArr4 = i1Var.f29656h;
        if (bArr4 != null) {
            this.f29656h = (byte[]) bArr4.clone();
        }
        byte[] bArr5 = i1Var.f29658j;
        if (bArr5 != null) {
            this.f29658j = (byte[]) bArr5.clone();
        }
        byte[] bArr6 = i1Var.f29649a;
        if (bArr6 != null) {
            this.f29649a = (byte[]) bArr6.clone();
        }
        this.f29650b = i1Var.f29650b;
    }
}
