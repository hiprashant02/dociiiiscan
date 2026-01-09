package io.grpc.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import okhttp3.internal.http2.Settings;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class GzipInflatingBuffer implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    private int f45367e;

    /* renamed from: f  reason: collision with root package name */
    private int f45368f;

    /* renamed from: g  reason: collision with root package name */
    private Inflater f45369g;

    /* renamed from: j  reason: collision with root package name */
    private int f45372j;

    /* renamed from: k  reason: collision with root package name */
    private int f45373k;

    /* renamed from: l  reason: collision with root package name */
    private long f45374l;

    /* renamed from: a  reason: collision with root package name */
    private final t f45363a = new t();

    /* renamed from: b  reason: collision with root package name */
    private final CRC32 f45364b = new CRC32();

    /* renamed from: c  reason: collision with root package name */
    private final b f45365c = new b(this, null);

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f45366d = new byte[512];

    /* renamed from: h  reason: collision with root package name */
    private State f45370h = State.HEADER;

    /* renamed from: i  reason: collision with root package name */
    private boolean f45371i = false;

    /* renamed from: m  reason: collision with root package name */
    private int f45375m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f45376n = 0;

    /* renamed from: o  reason: collision with root package name */
    private boolean f45377o = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum State {
        HEADER,
        HEADER_EXTRA_LEN,
        HEADER_EXTRA,
        HEADER_NAME,
        HEADER_COMMENT,
        HEADER_CRC,
        INITIALIZE_INFLATER,
        INFLATING,
        INFLATER_NEEDS_INPUT,
        TRAILER
    }

    /* loaded from: classes5.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45378a;

        static {
            int[] iArr = new int[State.values().length];
            f45378a = iArr;
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45378a[State.HEADER_EXTRA_LEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45378a[State.HEADER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45378a[State.HEADER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45378a[State.HEADER_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45378a[State.HEADER_CRC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45378a[State.INITIALIZE_INFLATER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45378a[State.INFLATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45378a[State.INFLATER_NEEDS_INPUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45378a[State.TRAILER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            while (k() > 0) {
                if (h() == 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h() {
            int readUnsignedByte;
            if (GzipInflatingBuffer.this.f45368f - GzipInflatingBuffer.this.f45367e > 0) {
                readUnsignedByte = GzipInflatingBuffer.this.f45366d[GzipInflatingBuffer.this.f45367e] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                GzipInflatingBuffer.d(GzipInflatingBuffer.this, 1);
            } else {
                readUnsignedByte = GzipInflatingBuffer.this.f45363a.readUnsignedByte();
            }
            GzipInflatingBuffer.this.f45364b.update(readUnsignedByte);
            GzipInflatingBuffer.q(GzipInflatingBuffer.this, 1);
            return readUnsignedByte;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return j() | (j() << 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int j() {
            return h() | (h() << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int k() {
            return (GzipInflatingBuffer.this.f45368f - GzipInflatingBuffer.this.f45367e) + GzipInflatingBuffer.this.f45363a.A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(int i10) {
            int i11;
            int i12 = GzipInflatingBuffer.this.f45368f - GzipInflatingBuffer.this.f45367e;
            if (i12 > 0) {
                int min = Math.min(i12, i10);
                GzipInflatingBuffer.this.f45364b.update(GzipInflatingBuffer.this.f45366d, GzipInflatingBuffer.this.f45367e, min);
                GzipInflatingBuffer.d(GzipInflatingBuffer.this, min);
                i11 = i10 - min;
            } else {
                i11 = i10;
            }
            if (i11 > 0) {
                byte[] bArr = new byte[512];
                int i13 = 0;
                while (i13 < i11) {
                    int min2 = Math.min(i11 - i13, 512);
                    GzipInflatingBuffer.this.f45363a.L0(bArr, 0, min2);
                    GzipInflatingBuffer.this.f45364b.update(bArr, 0, min2);
                    i13 += min2;
                }
            }
            GzipInflatingBuffer.q(GzipInflatingBuffer.this, i10);
        }

        /* synthetic */ b(GzipInflatingBuffer gzipInflatingBuffer, a aVar) {
            this();
        }
    }

    private boolean V() {
        if (this.f45365c.k() < 10) {
            return false;
        }
        if (this.f45365c.j() == 35615) {
            if (this.f45365c.h() == 8) {
                this.f45372j = this.f45365c.h();
                this.f45365c.l(6);
                this.f45370h = State.HEADER_EXTRA_LEN;
                return true;
            }
            throw new ZipException("Unsupported compression method");
        }
        throw new ZipException("Not in GZIP format");
    }

    private boolean a0() {
        if ((this.f45372j & 16) != 16) {
            this.f45370h = State.HEADER_CRC;
            return true;
        } else if (!this.f45365c.g()) {
            return false;
        } else {
            this.f45370h = State.HEADER_CRC;
            return true;
        }
    }

    private boolean c0() {
        if ((this.f45372j & 2) != 2) {
            this.f45370h = State.INITIALIZE_INFLATER;
            return true;
        } else if (this.f45365c.k() < 2) {
            return false;
        } else {
            if ((((int) this.f45364b.getValue()) & Settings.DEFAULT_INITIAL_WINDOW_SIZE) == this.f45365c.j()) {
                this.f45370h = State.INITIALIZE_INFLATER;
                return true;
            }
            throw new ZipException("Corrupt GZIP header");
        }
    }

    static /* synthetic */ int d(GzipInflatingBuffer gzipInflatingBuffer, int i10) {
        int i11 = gzipInflatingBuffer.f45367e + i10;
        gzipInflatingBuffer.f45367e = i11;
        return i11;
    }

    private boolean i0() {
        int k10 = this.f45365c.k();
        int i10 = this.f45373k;
        if (k10 >= i10) {
            this.f45365c.l(i10);
            this.f45370h = State.HEADER_NAME;
            return true;
        }
        return false;
    }

    private boolean o0() {
        if ((this.f45372j & 4) != 4) {
            this.f45370h = State.HEADER_NAME;
            return true;
        } else if (this.f45365c.k() < 2) {
            return false;
        } else {
            this.f45373k = this.f45365c.j();
            this.f45370h = State.HEADER_EXTRA;
            return true;
        }
    }

    static /* synthetic */ int q(GzipInflatingBuffer gzipInflatingBuffer, int i10) {
        int i11 = gzipInflatingBuffer.f45375m + i10;
        gzipInflatingBuffer.f45375m = i11;
        return i11;
    }

    private boolean q0() {
        if ((this.f45372j & 8) != 8) {
            this.f45370h = State.HEADER_COMMENT;
            return true;
        } else if (!this.f45365c.g()) {
            return false;
        } else {
            this.f45370h = State.HEADER_COMMENT;
            return true;
        }
    }

    private boolean s() {
        boolean z10;
        boolean z11;
        if (this.f45369g != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "inflater is null");
        if (this.f45367e == this.f45368f) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.common.base.o.u(z11, "inflaterInput has unconsumed bytes");
        int min = Math.min(this.f45363a.A(), 512);
        if (min == 0) {
            return false;
        }
        this.f45367e = 0;
        this.f45368f = min;
        this.f45363a.L0(this.f45366d, 0, min);
        this.f45369g.setInput(this.f45366d, this.f45367e, min);
        this.f45370h = State.INFLATING;
        return true;
    }

    private boolean s0() {
        if (this.f45369g != null && this.f45365c.k() <= 18) {
            this.f45369g.end();
            this.f45369g = null;
        }
        if (this.f45365c.k() < 8) {
            return false;
        }
        if (this.f45364b.getValue() == this.f45365c.i() && this.f45374l == this.f45365c.i()) {
            this.f45364b.reset();
            this.f45370h = State.HEADER;
            return true;
        }
        throw new ZipException("Corrupt GZIP trailer");
    }

    private int w(byte[] bArr, int i10, int i11) {
        boolean z10;
        if (this.f45369g != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "inflater is null");
        try {
            int totalIn = this.f45369g.getTotalIn();
            int inflate = this.f45369g.inflate(bArr, i10, i11);
            int totalIn2 = this.f45369g.getTotalIn() - totalIn;
            this.f45375m += totalIn2;
            this.f45376n += totalIn2;
            this.f45367e += totalIn2;
            this.f45364b.update(bArr, i10, inflate);
            if (this.f45369g.finished()) {
                this.f45374l = this.f45369g.getBytesWritten() & 4294967295L;
                this.f45370h = State.TRAILER;
            } else if (this.f45369g.needsInput()) {
                this.f45370h = State.INFLATER_NEEDS_INPUT;
            }
            return inflate;
        } catch (DataFormatException e10) {
            throw new DataFormatException("Inflater data format exception: " + e10.getMessage());
        }
    }

    private boolean y() {
        Inflater inflater = this.f45369g;
        if (inflater == null) {
            this.f45369g = new Inflater(true);
        } else {
            inflater.reset();
        }
        this.f45364b.reset();
        int i10 = this.f45368f;
        int i11 = this.f45367e;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f45369g.setInput(this.f45366d, i11, i12);
            this.f45370h = State.INFLATING;
        } else {
            this.f45370h = State.INFLATER_NEEDS_INPUT;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean T() {
        com.google.common.base.o.u(!this.f45371i, "GzipInflatingBuffer is closed");
        return this.f45377o;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f45371i) {
            this.f45371i = true;
            this.f45363a.close();
            Inflater inflater = this.f45369g;
            if (inflater != null) {
                inflater.end();
                this.f45369g = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(o1 o1Var) {
        com.google.common.base.o.u(!this.f45371i, "GzipInflatingBuffer is closed");
        this.f45363a.c(o1Var);
        this.f45377o = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int t() {
        int i10 = this.f45375m;
        this.f45375m = 0;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int u() {
        int i10 = this.f45376n;
        this.f45376n = 0;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean v() {
        com.google.common.base.o.u(!this.f45371i, "GzipInflatingBuffer is closed");
        if (this.f45365c.k() != 0 || this.f45370h != State.HEADER) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        if (r2 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
        if (r6.f45370h != io.grpc.internal.GzipInflatingBuffer.State.HEADER) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        if (r6.f45365c.k() >= 10) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        r6.f45377o = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int x(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f45371i
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "GzipInflatingBuffer is closed"
            com.google.common.base.o.u(r0, r2)
            r0 = 0
            r3 = r0
        Lb:
            r2 = r1
        Lc:
            if (r2 == 0) goto L77
            int r4 = r9 - r3
            if (r4 <= 0) goto L77
            int[] r2 = io.grpc.internal.GzipInflatingBuffer.a.f45378a
            io.grpc.internal.GzipInflatingBuffer$State r5 = r6.f45370h
            int r5 = r5.ordinal()
            r2 = r2[r5]
            switch(r2) {
                case 1: goto L72;
                case 2: goto L6d;
                case 3: goto L68;
                case 4: goto L63;
                case 5: goto L5e;
                case 6: goto L59;
                case 7: goto L54;
                case 8: goto L42;
                case 9: goto L3d;
                case 10: goto L38;
                default: goto L1f;
            }
        L1f:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Invalid state: "
            r8.append(r9)
            io.grpc.internal.GzipInflatingBuffer$State r9 = r6.f45370h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L38:
            boolean r2 = r6.s0()
            goto Lc
        L3d:
            boolean r2 = r6.s()
            goto Lc
        L42:
            int r2 = r8 + r3
            int r2 = r6.w(r7, r2, r4)
            int r3 = r3 + r2
            io.grpc.internal.GzipInflatingBuffer$State r2 = r6.f45370h
            io.grpc.internal.GzipInflatingBuffer$State r4 = io.grpc.internal.GzipInflatingBuffer.State.TRAILER
            if (r2 != r4) goto Lb
            boolean r2 = r6.s0()
            goto Lc
        L54:
            boolean r2 = r6.y()
            goto Lc
        L59:
            boolean r2 = r6.c0()
            goto Lc
        L5e:
            boolean r2 = r6.a0()
            goto Lc
        L63:
            boolean r2 = r6.q0()
            goto Lc
        L68:
            boolean r2 = r6.i0()
            goto Lc
        L6d:
            boolean r2 = r6.o0()
            goto Lc
        L72:
            boolean r2 = r6.V()
            goto Lc
        L77:
            if (r2 == 0) goto L8b
            io.grpc.internal.GzipInflatingBuffer$State r7 = r6.f45370h
            io.grpc.internal.GzipInflatingBuffer$State r8 = io.grpc.internal.GzipInflatingBuffer.State.HEADER
            if (r7 != r8) goto L8a
            io.grpc.internal.GzipInflatingBuffer$b r7 = r6.f45365c
            int r7 = io.grpc.internal.GzipInflatingBuffer.b.d(r7)
            r8 = 10
            if (r7 >= r8) goto L8a
            goto L8b
        L8a:
            r1 = r0
        L8b:
            r6.f45377o = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.GzipInflatingBuffer.x(byte[], int, int):int");
    }
}
