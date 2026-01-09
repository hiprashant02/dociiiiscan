package tm;

import com.inmobi.commons.core.configs.AdConfig;
import oo.g;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import um.c;
import um.d;
import um.e;
import wm.h;
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.a f53118a;

    /* renamed from: b  reason: collision with root package name */
    private c f53119b;

    /* renamed from: c  reason: collision with root package name */
    private um.b f53120c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f53121d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f53122e;

    /* renamed from: f  reason: collision with root package name */
    private int f53123f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f53124g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f53125h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f53126i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f53127j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f53128k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f53129l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f53130m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f53131n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f53132o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f53133p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f53134q;

    /* renamed from: r  reason: collision with root package name */
    private int f53135r;

    /* renamed from: s  reason: collision with root package name */
    private int f53136s;

    /* renamed from: t  reason: collision with root package name */
    private long f53137t;

    /* renamed from: u  reason: collision with root package name */
    private byte[] f53138u;

    /* renamed from: v  reason: collision with root package name */
    private int f53139v;

    /* renamed from: w  reason: collision with root package name */
    private long f53140w;

    /* renamed from: x  reason: collision with root package name */
    private long f53141x;

    public b(org.bouncycastle.crypto.a aVar) {
        this(aVar, null);
    }

    private void a() {
        if (!this.f53122e) {
            if (this.f53121d) {
                throw new IllegalStateException("GCM cipher cannot be reused for encryption");
            }
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
    }

    private void c(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11 += 16) {
            f(bArr, bArr2, i11, Math.min(i10 - i11, 16));
        }
    }

    private void d(byte[] bArr, byte[] bArr2) {
        d.p(bArr, bArr2);
        this.f53119b.b(bArr);
    }

    private void e(byte[] bArr, byte[] bArr2, int i10) {
        d.q(bArr, bArr2, i10);
        this.f53119b.b(bArr);
    }

    private void f(byte[] bArr, byte[] bArr2, int i10, int i11) {
        d.r(bArr, bArr2, i10, i11);
        this.f53119b.b(bArr);
    }

    private void g(byte[] bArr) {
        int i10 = this.f53135r;
        if (i10 != 0) {
            this.f53135r = i10 - 1;
            byte[] bArr2 = this.f53134q;
            int i11 = (bArr2[15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
            bArr2[15] = (byte) i11;
            int i12 = (i11 >>> 8) + (bArr2[14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            bArr2[14] = (byte) i12;
            int i13 = (i12 >>> 8) + (bArr2[13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            bArr2[13] = (byte) i13;
            bArr2[12] = (byte) ((i13 >>> 8) + (bArr2[12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            this.f53118a.d(bArr2, 0, bArr, 0);
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    private void j() {
        if (this.f53140w > 0) {
            System.arraycopy(this.f53132o, 0, this.f53133p, 0, 16);
            this.f53141x = this.f53140w;
        }
        int i10 = this.f53139v;
        if (i10 > 0) {
            f(this.f53133p, this.f53138u, 0, i10);
            this.f53141x += this.f53139v;
        }
        if (this.f53141x > 0) {
            System.arraycopy(this.f53133p, 0, this.f53131n, 0, 16);
        }
    }

    private void l(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length - i11 >= 16) {
            if (this.f53137t == 0) {
                j();
            }
            byte[] bArr3 = new byte[16];
            g(bArr3);
            if (this.f53121d) {
                d.q(bArr3, bArr, i10);
                d(this.f53131n, bArr3);
                System.arraycopy(bArr3, 0, bArr2, i11, 16);
            } else {
                e(this.f53131n, bArr, i10);
                d.o(bArr3, 0, bArr, i10, bArr2, i11);
            }
            this.f53137t += 16;
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    private void n(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = new byte[16];
        g(bArr3);
        if (this.f53121d) {
            d.n(bArr, i10, bArr3, 0, i11);
            f(this.f53131n, bArr, i10, i11);
        } else {
            f(this.f53131n, bArr, i10, i11);
            d.n(bArr, i10, bArr3, 0, i11);
        }
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        this.f53137t += i11;
    }

    private void o(boolean z10) {
        this.f53118a.reset();
        this.f53131n = new byte[16];
        this.f53132o = new byte[16];
        this.f53133p = new byte[16];
        this.f53138u = new byte[16];
        this.f53139v = 0;
        this.f53140w = 0L;
        this.f53141x = 0L;
        this.f53134q = oo.a.e(this.f53128k);
        this.f53135r = -2;
        this.f53136s = 0;
        this.f53137t = 0L;
        byte[] bArr = this.f53129l;
        if (bArr != null) {
            oo.a.n(bArr, (byte) 0);
        }
        if (z10) {
            this.f53130m = null;
        }
        if (this.f53121d) {
            this.f53122e = false;
            return;
        }
        byte[] bArr2 = this.f53126i;
        if (bArr2 != null) {
            k(bArr2, 0, bArr2.length);
        }
    }

    public int b(byte[] bArr, int i10) {
        a();
        if (this.f53137t == 0) {
            j();
        }
        int i11 = this.f53136s;
        if (this.f53121d) {
            if (bArr.length - i10 < this.f53123f + i11) {
                throw new OutputLengthException("Output buffer too short");
            }
        } else {
            int i12 = this.f53123f;
            if (i11 >= i12) {
                i11 -= i12;
                if (bArr.length - i10 < i11) {
                    throw new OutputLengthException("Output buffer too short");
                }
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        }
        if (i11 > 0) {
            n(this.f53129l, 0, i11, bArr, i10);
        }
        long j10 = this.f53140w;
        int i13 = this.f53139v;
        long j11 = j10 + i13;
        this.f53140w = j11;
        if (j11 > this.f53141x) {
            if (i13 > 0) {
                f(this.f53132o, this.f53138u, 0, i13);
            }
            if (this.f53141x > 0) {
                d.p(this.f53132o, this.f53133p);
            }
            long j12 = ((this.f53137t * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            if (this.f53120c == null) {
                um.a aVar = new um.a();
                this.f53120c = aVar;
                aVar.a(this.f53127j);
            }
            this.f53120c.b(j12, bArr2);
            d.i(this.f53132o, bArr2);
            d.p(this.f53131n, this.f53132o);
        }
        byte[] bArr3 = new byte[16];
        g.j(this.f53140w * 8, bArr3, 0);
        g.j(this.f53137t * 8, bArr3, 8);
        d(this.f53131n, bArr3);
        byte[] bArr4 = new byte[16];
        this.f53118a.d(this.f53128k, 0, bArr4, 0);
        d.p(bArr4, this.f53131n);
        int i14 = this.f53123f;
        byte[] bArr5 = new byte[i14];
        this.f53130m = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i14);
        if (this.f53121d) {
            System.arraycopy(this.f53130m, 0, bArr, i10 + this.f53136s, this.f53123f);
            i11 += this.f53123f;
        } else {
            int i15 = this.f53123f;
            byte[] bArr6 = new byte[i15];
            System.arraycopy(this.f53129l, i11, bArr6, 0, i15);
            if (!oo.a.l(this.f53130m, bArr6)) {
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
        }
        o(false);
        return i11;
    }

    public int h(int i10) {
        int i11 = i10 + this.f53136s;
        if (this.f53121d) {
            return i11 + this.f53123f;
        }
        int i12 = this.f53123f;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    public void i(boolean z10, org.bouncycastle.crypto.c cVar) {
        byte[] a10;
        wm.g gVar;
        int i10;
        byte[] bArr;
        this.f53121d = z10;
        this.f53130m = null;
        this.f53122e = true;
        if (cVar instanceof wm.a) {
            wm.a aVar = (wm.a) cVar;
            a10 = aVar.d();
            this.f53126i = aVar.a();
            int c10 = aVar.c();
            if (c10 >= 32 && c10 <= 128 && c10 % 8 == 0) {
                this.f53123f = c10 / 8;
                gVar = aVar.b();
            } else {
                throw new IllegalArgumentException("Invalid value for MAC size: " + c10);
            }
        } else if (cVar instanceof h) {
            h hVar = (h) cVar;
            a10 = hVar.a();
            this.f53126i = null;
            this.f53123f = 16;
            gVar = (wm.g) hVar.b();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to GCM");
        }
        if (z10) {
            i10 = 16;
        } else {
            i10 = this.f53123f + 16;
        }
        this.f53129l = new byte[i10];
        if (a10 != null && a10.length >= 1) {
            if (z10 && (bArr = this.f53125h) != null && oo.a.a(bArr, a10)) {
                if (gVar != null) {
                    byte[] bArr2 = this.f53124g;
                    if (bArr2 != null && oo.a.a(bArr2, gVar.a())) {
                        throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
                    }
                } else {
                    throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
                }
            }
            this.f53125h = a10;
            if (gVar != null) {
                this.f53124g = gVar.a();
            }
            if (gVar != null) {
                this.f53118a.b(true, gVar);
                byte[] bArr3 = new byte[16];
                this.f53127j = bArr3;
                this.f53118a.d(bArr3, 0, bArr3, 0);
                this.f53119b.a(this.f53127j);
                this.f53120c = null;
            } else if (this.f53127j == null) {
                throw new IllegalArgumentException("Key must be specified in initial init");
            }
            byte[] bArr4 = new byte[16];
            this.f53128k = bArr4;
            byte[] bArr5 = this.f53125h;
            if (bArr5.length == 12) {
                System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
                this.f53128k[15] = 1;
            } else {
                c(bArr4, bArr5, bArr5.length);
                byte[] bArr6 = new byte[16];
                g.j(this.f53125h.length * 8, bArr6, 8);
                d(this.f53128k, bArr6);
            }
            this.f53131n = new byte[16];
            this.f53132o = new byte[16];
            this.f53133p = new byte[16];
            this.f53138u = new byte[16];
            this.f53139v = 0;
            this.f53140w = 0L;
            this.f53141x = 0L;
            this.f53134q = oo.a.e(this.f53128k);
            this.f53135r = -2;
            this.f53136s = 0;
            this.f53137t = 0L;
            byte[] bArr7 = this.f53126i;
            if (bArr7 != null) {
                k(bArr7, 0, bArr7.length);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("IV must be at least 1 byte");
    }

    public void k(byte[] bArr, int i10, int i11) {
        a();
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f53138u;
            int i13 = this.f53139v;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.f53139v = i14;
            if (i14 == 16) {
                d(this.f53132o, bArr2);
                this.f53139v = 0;
                this.f53140w += 16;
            }
        }
    }

    public int m(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        a();
        if (bArr.length - i10 >= i11) {
            if (this.f53121d) {
                if (this.f53136s != 0) {
                    while (i11 > 0) {
                        i11--;
                        byte[] bArr3 = this.f53129l;
                        int i14 = this.f53136s;
                        int i15 = i10 + 1;
                        bArr3[i14] = bArr[i10];
                        int i16 = i14 + 1;
                        this.f53136s = i16;
                        if (i16 == 16) {
                            l(bArr3, 0, bArr2, i12);
                            this.f53136s = 0;
                            i13 = 16;
                            i10 = i15;
                            break;
                        }
                        i10 = i15;
                    }
                }
                i13 = 0;
                while (i11 >= 16) {
                    l(bArr, i10, bArr2, i12 + i13);
                    i10 += 16;
                    i11 -= 16;
                    i13 += 16;
                }
                if (i11 > 0) {
                    System.arraycopy(bArr, i10, this.f53129l, 0, i11);
                    this.f53136s = i11;
                }
            } else {
                i13 = 0;
                for (int i17 = 0; i17 < i11; i17++) {
                    byte[] bArr4 = this.f53129l;
                    int i18 = this.f53136s;
                    bArr4[i18] = bArr[i10 + i17];
                    int i19 = i18 + 1;
                    this.f53136s = i19;
                    if (i19 == bArr4.length) {
                        l(bArr4, 0, bArr2, i12 + i13);
                        byte[] bArr5 = this.f53129l;
                        System.arraycopy(bArr5, 16, bArr5, 0, this.f53123f);
                        this.f53136s = this.f53123f;
                        i13 += 16;
                    }
                }
            }
            return i13;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public b(org.bouncycastle.crypto.a aVar, c cVar) {
        if (aVar.c() != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
        cVar = cVar == null ? new e() : cVar;
        this.f53118a = aVar;
        this.f53119b = cVar;
    }
}
