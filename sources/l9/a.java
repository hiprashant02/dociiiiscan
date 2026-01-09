package l9;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ByteSourceJsonBootstrapper.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    protected final k9.b f48405a;

    /* renamed from: b  reason: collision with root package name */
    protected final InputStream f48406b;

    /* renamed from: c  reason: collision with root package name */
    protected final byte[] f48407c;

    /* renamed from: i  reason: collision with root package name */
    protected int f48413i;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f48412h = true;

    /* renamed from: d  reason: collision with root package name */
    private int f48408d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f48409e = 0;

    /* renamed from: g  reason: collision with root package name */
    protected int f48411g = 0;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f48410f = true;

    public a(k9.b bVar, InputStream inputStream) {
        this.f48405a = bVar;
        this.f48406b = inputStream;
        this.f48407c = bVar.e();
    }

    private boolean a(int i10) {
        if ((65280 & i10) == 0) {
            this.f48412h = true;
        } else if ((i10 & LoaderCallbackInterface.INIT_FAILED) != 0) {
            return false;
        } else {
            this.f48412h = false;
        }
        this.f48413i = 2;
        return true;
    }

    private boolean b(int i10) {
        if ((i10 >> 8) == 0) {
            this.f48412h = true;
        } else if ((16777215 & i10) == 0) {
            this.f48412h = false;
        } else if (((-16711681) & i10) == 0) {
            h("3412");
        } else if ((i10 & (-65281)) != 0) {
            return false;
        } else {
            h("2143");
        }
        this.f48413i = 4;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean g(int r7) {
        /*
            r6 = this;
            r0 = -16842752(0xfffffffffeff0000, float:-1.6947657E38)
            r1 = 65534(0xfffe, float:9.1833E-41)
            r2 = 65279(0xfeff, float:9.1475E-41)
            r3 = 0
            r4 = 1
            if (r7 == r0) goto L30
            r0 = -131072(0xfffffffffffe0000, float:NaN)
            r5 = 4
            if (r7 == r0) goto L26
            if (r7 == r2) goto L1c
            if (r7 == r1) goto L16
            goto L35
        L16:
            java.lang.String r0 = "2143"
            r6.h(r0)
            goto L30
        L1c:
            r6.f48412h = r4
            int r7 = r6.f48408d
            int r7 = r7 + r5
            r6.f48408d = r7
            r6.f48413i = r5
            return r4
        L26:
            int r7 = r6.f48408d
            int r7 = r7 + r5
            r6.f48408d = r7
            r6.f48413i = r5
            r6.f48412h = r3
            return r4
        L30:
            java.lang.String r0 = "3412"
            r6.h(r0)
        L35:
            int r0 = r7 >>> 16
            r5 = 2
            if (r0 != r2) goto L44
            int r7 = r6.f48408d
            int r7 = r7 + r5
            r6.f48408d = r7
            r6.f48413i = r5
            r6.f48412h = r4
            return r4
        L44:
            if (r0 != r1) goto L50
            int r7 = r6.f48408d
            int r7 = r7 + r5
            r6.f48408d = r7
            r6.f48413i = r5
            r6.f48412h = r3
            return r4
        L50:
            int r7 = r7 >>> 8
            r0 = 15711167(0xefbbbf, float:2.2016034E-38)
            if (r7 != r0) goto L62
            int r7 = r6.f48408d
            int r7 = r7 + 3
            r6.f48408d = r7
            r6.f48413i = r4
            r6.f48412h = r4
            return r4
        L62:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.a.g(int):boolean");
    }

    private void h(String str) {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    public JsonParser c(int i10, com.fasterxml.jackson.core.e eVar, m9.a aVar, m9.b bVar, int i11) {
        if (e() == JsonEncoding.UTF8 && JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i11)) {
            return new h(this.f48405a, i10, this.f48406b, eVar, aVar.z(i11), this.f48407c, this.f48408d, this.f48409e, this.f48410f);
        }
        return new f(this.f48405a, i10, d(), eVar, bVar.n(i11));
    }

    public Reader d() {
        JsonEncoding j10 = this.f48405a.j();
        int bits = j10.bits();
        if (bits != 8 && bits != 16) {
            if (bits == 32) {
                k9.b bVar = this.f48405a;
                return new k9.h(bVar, this.f48406b, this.f48407c, this.f48408d, this.f48409e, bVar.j().isBigEndian());
            }
            throw new RuntimeException("Internal error");
        }
        InputStream inputStream = this.f48406b;
        if (inputStream == null) {
            inputStream = new ByteArrayInputStream(this.f48407c, this.f48408d, this.f48409e);
        } else if (this.f48408d < this.f48409e) {
            inputStream = new k9.d(this.f48405a, inputStream, this.f48407c, this.f48408d, this.f48409e);
        }
        return new InputStreamReader(inputStream, j10.getJavaName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
        if (a(r1 >>> 16) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
        if (a((r1[r5 + 1] & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r1[r5] & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.fasterxml.jackson.core.JsonEncoding e() {
        /*
            r8 = this;
            r0 = 4
            boolean r1 = r8.f(r0)
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L42
            byte[] r1 = r8.f48407c
            int r5 = r8.f48408d
            r6 = r1[r5]
            int r6 = r6 << 24
            int r7 = r5 + 1
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 16
            r6 = r6 | r7
            int r7 = r5 + 2
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 8
            r6 = r6 | r7
            int r5 = r5 + 3
            r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r5 = r8.g(r1)
            if (r5 == 0) goto L32
            goto L5e
        L32:
            boolean r5 = r8.b(r1)
            if (r5 == 0) goto L39
            goto L5e
        L39:
            int r1 = r1 >>> 16
            boolean r1 = r8.a(r1)
            if (r1 == 0) goto L5f
            goto L5e
        L42:
            boolean r1 = r8.f(r2)
            if (r1 == 0) goto L5f
            byte[] r1 = r8.f48407c
            int r5 = r8.f48408d
            r6 = r1[r5]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            int r5 = r5 + r3
            r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r1 = r8.a(r1)
            if (r1 == 0) goto L5f
        L5e:
            r4 = r3
        L5f:
            if (r4 != 0) goto L64
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF8
            goto L8a
        L64:
            int r1 = r8.f48413i
            if (r1 == r3) goto L88
            if (r1 == r2) goto L7e
            if (r1 != r0) goto L76
            boolean r0 = r8.f48412h
            if (r0 == 0) goto L73
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF32_BE
            goto L8a
        L73:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF32_LE
            goto L8a
        L76:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Internal error"
            r0.<init>(r1)
            throw r0
        L7e:
            boolean r0 = r8.f48412h
            if (r0 == 0) goto L85
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF16_BE
            goto L8a
        L85:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF16_LE
            goto L8a
        L88:
            com.fasterxml.jackson.core.JsonEncoding r0 = com.fasterxml.jackson.core.JsonEncoding.UTF8
        L8a:
            k9.b r1 = r8.f48405a
            r1.r(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.a.e():com.fasterxml.jackson.core.JsonEncoding");
    }

    protected boolean f(int i10) {
        int read;
        int i11 = this.f48409e - this.f48408d;
        while (i11 < i10) {
            InputStream inputStream = this.f48406b;
            if (inputStream == null) {
                read = -1;
            } else {
                byte[] bArr = this.f48407c;
                int i12 = this.f48409e;
                read = inputStream.read(bArr, i12, bArr.length - i12);
            }
            if (read < 1) {
                return false;
            }
            this.f48409e += read;
            i11 += read;
        }
        return true;
    }
}
