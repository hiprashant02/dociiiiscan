package sn;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes5.dex */
public class h extends g {

    /* renamed from: l  reason: collision with root package name */
    private static a f52701l;

    /* renamed from: m  reason: collision with root package name */
    private static a[] f52702m;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f52703b;

    /* renamed from: c  reason: collision with root package name */
    private final k f52704c;

    /* renamed from: d  reason: collision with root package name */
    private final e f52705d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52706e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f52707f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<a, byte[]> f52708g;

    /* renamed from: h  reason: collision with root package name */
    private final int f52709h;

    /* renamed from: i  reason: collision with root package name */
    private final org.bouncycastle.crypto.f f52710i;

    /* renamed from: j  reason: collision with root package name */
    private int f52711j;

    /* renamed from: k  reason: collision with root package name */
    private i f52712k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f52713a;

        a(int i10) {
            this.f52713a = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a) || ((a) obj).f52713a != this.f52713a) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return this.f52713a;
        }
    }

    static {
        a aVar = new a(1);
        f52701l = aVar;
        a[] aVarArr = new a[Sdk$SDKError.Reason.EMPTY_TPAT_ERROR_VALUE];
        f52702m = aVarArr;
        aVarArr[1] = aVar;
        int i10 = 2;
        while (true) {
            a[] aVarArr2 = f52702m;
            if (i10 < aVarArr2.length) {
                aVarArr2[i10] = new a(i10);
                i10++;
            } else {
                return;
            }
        }
    }

    public h(k kVar, e eVar, int i10, byte[] bArr, int i11, byte[] bArr2) {
        super(true);
        this.f52704c = kVar;
        this.f52705d = eVar;
        this.f52711j = i10;
        this.f52703b = oo.a.e(bArr);
        this.f52706e = i11;
        this.f52707f = oo.a.e(bArr2);
        this.f52709h = 1 << (kVar.c() + 1);
        this.f52708g = new WeakHashMap();
        this.f52710i = b.a(kVar.b());
    }

    private byte[] a(int i10) {
        int c10 = 1 << j().c();
        if (i10 >= c10) {
            m.a(d(), this.f52710i);
            m.c(i10, this.f52710i);
            m.b((short) -32126, this.f52710i);
            m.a(l.a(h(), d(), i10 - c10, g()), this.f52710i);
            byte[] bArr = new byte[this.f52710i.d()];
            this.f52710i.b(bArr, 0);
            return bArr;
        }
        int i11 = i10 * 2;
        byte[] b10 = b(i11);
        byte[] b11 = b(i11 + 1);
        m.a(d(), this.f52710i);
        m.c(i10, this.f52710i);
        m.b((short) -31869, this.f52710i);
        m.a(b10, this.f52710i);
        m.a(b11, this.f52710i);
        byte[] bArr2 = new byte[this.f52710i.d()];
        this.f52710i.b(bArr2, 0);
        return bArr2;
    }

    private byte[] c(a aVar) {
        synchronized (this.f52708g) {
            byte[] bArr = this.f52708g.get(aVar);
            if (bArr != null) {
                return bArr;
            }
            byte[] a10 = a(aVar.f52713a);
            this.f52708g.put(aVar, a10);
            return a10;
        }
    }

    public static h e(Object obj) {
        DataInputStream dataInputStream;
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            if (dataInputStream2.readInt() == 0) {
                k e10 = k.e(dataInputStream2.readInt());
                e e11 = e.e(dataInputStream2.readInt());
                byte[] bArr = new byte[16];
                dataInputStream2.readFully(bArr);
                int readInt = dataInputStream2.readInt();
                int readInt2 = dataInputStream2.readInt();
                int readInt3 = dataInputStream2.readInt();
                if (readInt3 >= 0) {
                    if (readInt3 <= dataInputStream2.available()) {
                        byte[] bArr2 = new byte[readInt3];
                        dataInputStream2.readFully(bArr2);
                        return new h(e10, e11, readInt, bArr, readInt2, bArr2);
                    }
                    throw new IOException("secret length exceeded " + dataInputStream2.available());
                }
                throw new IllegalStateException("secret length less than zero");
            }
            throw new IllegalStateException("expected version 0 lms private key");
        } else if (obj instanceof byte[]) {
            DataInputStream dataInputStream3 = null;
            try {
                dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                h e12 = e(dataInputStream);
                dataInputStream.close();
                return e12;
            } catch (Throwable th3) {
                th = th3;
                dataInputStream3 = dataInputStream;
                if (dataInputStream3 != null) {
                    dataInputStream3.close();
                }
                throw th;
            }
        } else if (obj instanceof InputStream) {
            return e(qo.a.c((InputStream) obj));
        } else {
            throw new IllegalArgumentException("cannot parse " + obj);
        }
    }

    public static h f(byte[] bArr, byte[] bArr2) {
        h e10 = e(bArr);
        e10.f52712k = i.a(bArr2);
        return e10;
    }

    byte[] b(int i10) {
        a aVar;
        if (i10 < this.f52709h) {
            a[] aVarArr = f52702m;
            if (i10 < aVarArr.length) {
                aVar = aVarArr[i10];
            } else {
                aVar = new a(i10);
            }
            return c(aVar);
        }
        return a(i10);
    }

    public byte[] d() {
        return oo.a.e(this.f52703b);
    }

    public boolean equals(Object obj) {
        i iVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f52711j != hVar.f52711j || this.f52706e != hVar.f52706e || !oo.a.a(this.f52703b, hVar.f52703b)) {
            return false;
        }
        k kVar = this.f52704c;
        if (kVar == null ? hVar.f52704c != null : !kVar.equals(hVar.f52704c)) {
            return false;
        }
        e eVar = this.f52705d;
        if (eVar == null ? hVar.f52705d != null : !eVar.equals(hVar.f52705d)) {
            return false;
        }
        if (!oo.a.a(this.f52707f, hVar.f52707f)) {
            return false;
        }
        i iVar2 = this.f52712k;
        if (iVar2 == null || (iVar = hVar.f52712k) == null) {
            return true;
        }
        return iVar2.equals(iVar);
    }

    public byte[] g() {
        return oo.a.e(this.f52707f);
    }

    @Override // sn.g, oo.c
    public byte[] getEncoded() {
        return sn.a.f().i(0).i(this.f52704c.f()).i(this.f52705d.f()).d(this.f52703b).i(this.f52711j).i(this.f52706e).i(this.f52707f.length).d(this.f52707f).b();
    }

    public e h() {
        return this.f52705d;
    }

    public int hashCode() {
        int i10;
        int i11;
        int p10 = ((this.f52711j * 31) + oo.a.p(this.f52703b)) * 31;
        k kVar = this.f52704c;
        int i12 = 0;
        if (kVar != null) {
            i10 = kVar.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (p10 + i10) * 31;
        e eVar = this.f52705d;
        if (eVar != null) {
            i11 = eVar.hashCode();
        } else {
            i11 = 0;
        }
        int p11 = (((((i13 + i11) * 31) + this.f52706e) * 31) + oo.a.p(this.f52707f)) * 31;
        i iVar = this.f52712k;
        if (iVar != null) {
            i12 = iVar.hashCode();
        }
        return p11 + i12;
    }

    public i i() {
        i iVar;
        synchronized (this) {
            if (this.f52712k == null) {
                this.f52712k = new i(this.f52704c, this.f52705d, c(f52701l), this.f52703b);
            }
            iVar = this.f52712k;
        }
        return iVar;
    }

    public k j() {
        return this.f52704c;
    }
}
