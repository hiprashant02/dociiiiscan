package mj;

import com.inmobi.commons.core.configs.AdConfig;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.HeadersMode;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import mj.a;
import mj.d;
import okhttp3.internal.http2.Http2;
import okio.d0;
import okio.e0;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Http2.java */
/* loaded from: classes5.dex */
public final class e implements h {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f48912a = Logger.getLogger(b.class.getName());

    /* renamed from: b  reason: collision with root package name */
    private static final okio.h f48913b = okio.h.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final String[] f48920a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f48921b = new String[64];

        /* renamed from: c  reason: collision with root package name */
        private static final String[] f48922c = new String[256];

        static {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr = f48922c;
                if (i11 >= strArr.length) {
                    break;
                }
                strArr[i11] = String.format("%8s", Integer.toBinaryString(i11)).replace(' ', '0');
                i11++;
            }
            String[] strArr2 = f48921b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            strArr2[1 | 8] = strArr2[1] + "|PADDED";
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = iArr2[i12];
                int i14 = iArr[0];
                String[] strArr3 = f48921b;
                int i15 = i14 | i13;
                strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
                strArr3[i15 | 8] = strArr3[i14] + '|' + strArr3[i13] + "|PADDED";
            }
            while (true) {
                String[] strArr4 = f48921b;
                if (i10 < strArr4.length) {
                    if (strArr4[i10] == null) {
                        strArr4[i10] = f48922c[i10];
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }

        b() {
        }

        static String a(byte b10, byte b11) {
            String str;
            if (b11 == 0) {
                return "";
            }
            if (b10 != 2 && b10 != 3) {
                if (b10 != 4 && b10 != 6) {
                    if (b10 != 7 && b10 != 8) {
                        String[] strArr = f48921b;
                        if (b11 < strArr.length) {
                            str = strArr[b11];
                        } else {
                            str = f48922c[b11];
                        }
                        if (b10 == 5 && (b11 & 4) != 0) {
                            return str.replace("HEADERS", "PUSH_PROMISE");
                        }
                        if (b10 == 0 && (b11 & 32) != 0) {
                            return str.replace("PRIORITY", "COMPRESSED");
                        }
                        return str;
                    }
                } else if (b11 == 1) {
                    return "ACK";
                } else {
                    return f48922c[b11];
                }
            }
            return f48922c[b11];
        }

        static String b(boolean z10, int i10, int i11, byte b10, byte b11) {
            String format;
            String str;
            String[] strArr = f48920a;
            if (b10 < strArr.length) {
                format = strArr[b10];
            } else {
                format = String.format("0x%02x", Byte.valueOf(b10));
            }
            String a10 = a(b10, b11);
            Object[] objArr = new Object[5];
            if (z10) {
                str = "<<";
            } else {
                str = ">>";
            }
            objArr[0] = str;
            objArr[1] = Integer.valueOf(i10);
            objArr[2] = Integer.valueOf(i11);
            objArr[3] = format;
            objArr[4] = a10;
            return String.format("%s 0x%08x %5d %-13s %s", objArr);
        }
    }

    /* compiled from: Http2.java */
    /* loaded from: classes5.dex */
    static final class c implements mj.a {

        /* renamed from: a  reason: collision with root package name */
        private final okio.g f48923a;

        /* renamed from: b  reason: collision with root package name */
        private final a f48924b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f48925c;

        /* renamed from: d  reason: collision with root package name */
        final d.a f48926d;

        c(okio.g gVar, int i10, boolean z10) {
            this.f48923a = gVar;
            this.f48925c = z10;
            a aVar = new a(gVar);
            this.f48924b = aVar;
            this.f48926d = new d.a(i10, aVar);
        }

        private void b(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            boolean z10;
            short s10 = 0;
            boolean z11 = true;
            if ((b10 & 1) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((b10 & 32) == 0) {
                z11 = false;
            }
            if (!z11) {
                if ((b10 & 8) != 0) {
                    s10 = (short) (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
                interfaceC0633a.data(z10, i11, this.f48923a, e.l(i10, b10, s10));
                this.f48923a.skip(s10);
                return;
            }
            throw e.k("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }

        private void c(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            if (i10 >= 8) {
                if (i11 == 0) {
                    int readInt = this.f48923a.readInt();
                    int readInt2 = this.f48923a.readInt();
                    int i12 = i10 - 8;
                    ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt2);
                    if (fromHttp2 != null) {
                        okio.h hVar = okio.h.f49611e;
                        if (i12 > 0) {
                            hVar = this.f48923a.l0(i12);
                        }
                        interfaceC0633a.f(readInt, fromHttp2, hVar);
                        return;
                    }
                    throw e.k("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
                }
                throw e.k("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
            throw e.k("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i10));
        }

        private List<mj.c> d(int i10, short s10, byte b10, int i11) {
            a aVar = this.f48924b;
            aVar.f48918e = i10;
            aVar.f48915b = i10;
            aVar.f48919f = s10;
            aVar.f48916c = b10;
            aVar.f48917d = i11;
            this.f48926d.l();
            return this.f48926d.e();
        }

        private void f(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            boolean z10;
            short s10 = 0;
            if (i11 != 0) {
                if ((b10 & 1) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((b10 & 8) != 0) {
                    s10 = (short) (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
                if ((b10 & 32) != 0) {
                    n(interfaceC0633a, i11);
                    i10 -= 5;
                }
                interfaceC0633a.h(false, z10, i11, -1, d(e.l(i10, b10, s10), s10, b10, i11), HeadersMode.HTTP_20_HEADERS);
                return;
            }
            throw e.k("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }

        private void k(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            boolean z10 = false;
            if (i10 == 8) {
                if (i11 == 0) {
                    int readInt = this.f48923a.readInt();
                    int readInt2 = this.f48923a.readInt();
                    if ((b10 & 1) != 0) {
                        z10 = true;
                    }
                    interfaceC0633a.ping(z10, readInt, readInt2);
                    return;
                }
                throw e.k("TYPE_PING streamId != 0", new Object[0]);
            }
            throw e.k("TYPE_PING length != 8: %s", Integer.valueOf(i10));
        }

        private void n(a.InterfaceC0633a interfaceC0633a, int i10) {
            boolean z10;
            int readInt = this.f48923a.readInt();
            if ((Integer.MIN_VALUE & readInt) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            interfaceC0633a.priority(i10, readInt & Integer.MAX_VALUE, (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1, z10);
        }

        private void q(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            if (i10 == 5) {
                if (i11 != 0) {
                    n(interfaceC0633a, i11);
                    return;
                }
                throw e.k("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
            throw e.k("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i10));
        }

        private void r(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            short s10 = 0;
            if (i11 != 0) {
                if ((b10 & 8) != 0) {
                    s10 = (short) (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
                interfaceC0633a.pushPromise(i11, this.f48923a.readInt() & Integer.MAX_VALUE, d(e.l(i10 - 4, b10, s10), s10, b10, i11));
                return;
            }
            throw e.k("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }

        private void s(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            if (i10 == 4) {
                if (i11 != 0) {
                    int readInt = this.f48923a.readInt();
                    ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt);
                    if (fromHttp2 != null) {
                        interfaceC0633a.e(i11, fromHttp2);
                        return;
                    }
                    throw e.k("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
                }
                throw e.k("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
            throw e.k("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i10));
        }

        private void t(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            if (i11 == 0) {
                if ((b10 & 1) != 0) {
                    if (i10 == 0) {
                        interfaceC0633a.ackSettings();
                        return;
                    }
                    throw e.k("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                } else if (i10 % 6 == 0) {
                    g gVar = new g();
                    for (int i12 = 0; i12 < i10; i12 += 6) {
                        short readShort = this.f48923a.readShort();
                        int readInt = this.f48923a.readInt();
                        switch (readShort) {
                            case 1:
                            case 6:
                                break;
                            case 2:
                                if (readInt != 0 && readInt != 1) {
                                    throw e.k("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                }
                                break;
                            case 3:
                                readShort = 4;
                                break;
                            case 4:
                                if (readInt >= 0) {
                                    readShort = 7;
                                    break;
                                } else {
                                    throw e.k("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                            case 5:
                                if (readInt < 16384 || readInt > 16777215) {
                                    throw e.k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                                }
                                break;
                            default:
                        }
                        gVar.e(readShort, 0, readInt);
                    }
                    interfaceC0633a.g(false, gVar);
                    if (gVar.b() >= 0) {
                        this.f48926d.g(gVar.b());
                        return;
                    }
                    return;
                } else {
                    throw e.k("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i10));
                }
            }
            throw e.k("TYPE_SETTINGS streamId != 0", new Object[0]);
        }

        private void u(a.InterfaceC0633a interfaceC0633a, int i10, byte b10, int i11) {
            if (i10 == 4) {
                long readInt = this.f48923a.readInt() & 2147483647L;
                if (readInt != 0) {
                    interfaceC0633a.windowUpdate(i11, readInt);
                    return;
                }
                throw e.k("windowSizeIncrement was 0", new Object[0]);
            }
            throw e.k("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i10));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f48923a.close();
        }

        @Override // mj.a
        public boolean h(a.InterfaceC0633a interfaceC0633a) {
            try {
                this.f48923a.e0(9L);
                int m10 = e.m(this.f48923a);
                if (m10 >= 0 && m10 <= 16384) {
                    byte readByte = (byte) (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    byte readByte2 = (byte) (this.f48923a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    int readInt = this.f48923a.readInt() & Integer.MAX_VALUE;
                    if (e.f48912a.isLoggable(Level.FINE)) {
                        e.f48912a.fine(b.b(true, readInt, m10, readByte, readByte2));
                    }
                    switch (readByte) {
                        case 0:
                            b(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 1:
                            f(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 2:
                            q(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 3:
                            s(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 4:
                            t(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 5:
                            r(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 6:
                            k(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 7:
                            c(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        case 8:
                            u(interfaceC0633a, m10, readByte2, readInt);
                            break;
                        default:
                            this.f48923a.skip(m10);
                            break;
                    }
                    return true;
                }
                throw e.k("FRAME_SIZE_ERROR: %s", Integer.valueOf(m10));
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* compiled from: Http2.java */
    /* loaded from: classes5.dex */
    static final class d implements mj.b {

        /* renamed from: a  reason: collision with root package name */
        private final okio.f f48927a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f48928b;

        /* renamed from: c  reason: collision with root package name */
        private final okio.e f48929c;

        /* renamed from: d  reason: collision with root package name */
        private final d.b f48930d;

        /* renamed from: e  reason: collision with root package name */
        private int f48931e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f48932f;

        d(okio.f fVar, boolean z10) {
            this.f48927a = fVar;
            this.f48928b = z10;
            okio.e eVar = new okio.e();
            this.f48929c = eVar;
            this.f48930d = new d.b(eVar);
            this.f48931e = Http2.INITIAL_MAX_FRAME_SIZE;
        }

        private void f(int i10, long j10) {
            byte b10;
            while (j10 > 0) {
                int min = (int) Math.min(this.f48931e, j10);
                long j11 = min;
                j10 -= j11;
                if (j10 == 0) {
                    b10 = 4;
                } else {
                    b10 = 0;
                }
                c(i10, min, (byte) 9, b10);
                this.f48927a.write(this.f48929c, j11);
            }
        }

        @Override // mj.b
        public synchronized void W0(g gVar) {
            int i10;
            if (!this.f48932f) {
                c(0, gVar.f() * 6, (byte) 4, (byte) 0);
                for (int i11 = 0; i11 < 10; i11++) {
                    if (gVar.d(i11)) {
                        if (i11 == 4) {
                            i10 = 3;
                        } else if (i11 == 7) {
                            i10 = 4;
                        } else {
                            i10 = i11;
                        }
                        this.f48927a.writeShort(i10);
                        this.f48927a.writeInt(gVar.a(i11));
                    }
                }
                this.f48927a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void Z(g gVar) {
            if (!this.f48932f) {
                this.f48931e = gVar.c(this.f48931e);
                c(0, 0, (byte) 4, (byte) 1);
                this.f48927a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        void b(int i10, byte b10, okio.e eVar, int i11) {
            c(i10, i11, (byte) 0, b10);
            if (i11 > 0) {
                this.f48927a.write(eVar, i11);
            }
        }

        void c(int i10, int i11, byte b10, byte b11) {
            if (e.f48912a.isLoggable(Level.FINE)) {
                e.f48912a.fine(b.b(false, i10, i11, b10, b11));
            }
            int i12 = this.f48931e;
            if (i11 <= i12) {
                if ((Integer.MIN_VALUE & i10) == 0) {
                    e.n(this.f48927a, i11);
                    this.f48927a.writeByte(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    this.f48927a.writeByte(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    this.f48927a.writeInt(i10 & Integer.MAX_VALUE);
                    return;
                }
                throw e.j("reserved bit set: %s", Integer.valueOf(i10));
            }
            throw e.j("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i12), Integer.valueOf(i11));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            this.f48932f = true;
            this.f48927a.close();
        }

        @Override // mj.b
        public synchronized void connectionPreface() {
            if (!this.f48932f) {
                if (!this.f48928b) {
                    return;
                }
                if (e.f48912a.isLoggable(Level.FINE)) {
                    e.f48912a.fine(String.format(">> CONNECTION %s", e.f48913b.j()));
                }
                this.f48927a.write(e.f48913b.x());
                this.f48927a.flush();
                return;
            }
            throw new IOException("closed");
        }

        void d(boolean z10, int i10, List<mj.c> list) {
            byte b10;
            if (!this.f48932f) {
                this.f48930d.e(list);
                long C0 = this.f48929c.C0();
                int min = (int) Math.min(this.f48931e, C0);
                long j10 = min;
                int i11 = (C0 > j10 ? 1 : (C0 == j10 ? 0 : -1));
                if (i11 == 0) {
                    b10 = 4;
                } else {
                    b10 = 0;
                }
                if (z10) {
                    b10 = (byte) (b10 | 1);
                }
                c(i10, min, (byte) 1, b10);
                this.f48927a.write(this.f48929c, j10);
                if (i11 > 0) {
                    f(i10, C0 - j10);
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // mj.b
        public synchronized void data(boolean z10, int i10, okio.e eVar, int i11) {
            byte b10;
            if (!this.f48932f) {
                if (z10) {
                    b10 = (byte) 1;
                } else {
                    b10 = 0;
                }
                b(i10, b10, eVar, i11);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void e(int i10, ErrorCode errorCode) {
            if (!this.f48932f) {
                if (errorCode.httpCode != -1) {
                    c(i10, 4, (byte) 3, (byte) 0);
                    this.f48927a.writeInt(errorCode.httpCode);
                    this.f48927a.flush();
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void flush() {
            if (!this.f48932f) {
                this.f48927a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void l1(boolean z10, boolean z11, int i10, int i11, List<mj.c> list) {
            try {
                if (!z11) {
                    if (!this.f48932f) {
                        d(z10, i10, list);
                    } else {
                        throw new IOException("closed");
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // mj.b
        public int maxDataLength() {
            return this.f48931e;
        }

        @Override // mj.b
        public synchronized void ping(boolean z10, int i10, int i11) {
            byte b10;
            if (!this.f48932f) {
                if (z10) {
                    b10 = 1;
                } else {
                    b10 = 0;
                }
                c(0, 8, (byte) 6, b10);
                this.f48927a.writeInt(i10);
                this.f48927a.writeInt(i11);
                this.f48927a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void q1(int i10, ErrorCode errorCode, byte[] bArr) {
            if (!this.f48932f) {
                if (errorCode.httpCode != -1) {
                    c(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.f48927a.writeInt(i10);
                    this.f48927a.writeInt(errorCode.httpCode);
                    if (bArr.length > 0) {
                        this.f48927a.write(bArr);
                    }
                    this.f48927a.flush();
                } else {
                    throw e.j("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // mj.b
        public synchronized void windowUpdate(int i10, long j10) {
            if (!this.f48932f) {
                if (j10 != 0 && j10 <= 2147483647L) {
                    c(i10, 4, (byte) 8, (byte) 0);
                    this.f48927a.writeInt((int) j10);
                    this.f48927a.flush();
                } else {
                    throw e.j("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j10));
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalArgumentException j(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException k(String str, Object... objArr) {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(int i10, byte b10, short s10) {
        if ((b10 & 8) != 0) {
            i10--;
        }
        if (s10 <= i10) {
            return (short) (i10 - s10);
        }
        throw k("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s10), Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(okio.g gVar) {
        return (gVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((gVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((gVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(okio.f fVar, int i10) {
        fVar.writeByte((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
        fVar.writeByte((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
        fVar.writeByte(i10 & LoaderCallbackInterface.INIT_FAILED);
    }

    @Override // mj.h
    public mj.a a(okio.g gVar, boolean z10) {
        return new c(gVar, 4096, z10);
    }

    @Override // mj.h
    public mj.b b(okio.f fVar, boolean z10) {
        return new d(fVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2.java */
    /* loaded from: classes5.dex */
    public static final class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        private final okio.g f48914a;

        /* renamed from: b  reason: collision with root package name */
        int f48915b;

        /* renamed from: c  reason: collision with root package name */
        byte f48916c;

        /* renamed from: d  reason: collision with root package name */
        int f48917d;

        /* renamed from: e  reason: collision with root package name */
        int f48918e;

        /* renamed from: f  reason: collision with root package name */
        short f48919f;

        public a(okio.g gVar) {
            this.f48914a = gVar;
        }

        private void b() {
            int i10 = this.f48917d;
            int m10 = e.m(this.f48914a);
            this.f48918e = m10;
            this.f48915b = m10;
            byte readByte = (byte) (this.f48914a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.f48916c = (byte) (this.f48914a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (e.f48912a.isLoggable(Level.FINE)) {
                e.f48912a.fine(b.b(true, this.f48917d, this.f48915b, readByte, this.f48916c));
            }
            int readInt = this.f48914a.readInt() & Integer.MAX_VALUE;
            this.f48917d = readInt;
            if (readByte == 9) {
                if (readInt == i10) {
                    return;
                }
                throw e.k("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
            throw e.k("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
        }

        @Override // okio.d0
        public long read(okio.e eVar, long j10) {
            while (true) {
                int i10 = this.f48918e;
                if (i10 == 0) {
                    this.f48914a.skip(this.f48919f);
                    this.f48919f = (short) 0;
                    if ((this.f48916c & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long read = this.f48914a.read(eVar, Math.min(j10, i10));
                    if (read == -1) {
                        return -1L;
                    }
                    this.f48918e -= (int) read;
                    return read;
                }
            }
        }

        @Override // okio.d0
        public e0 timeout() {
            return this.f48914a.timeout();
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
