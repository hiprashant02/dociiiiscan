package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.exifinterface.media.b;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParserBase;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.ws.WebSocketProtocol;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ExifInterface.java */
/* loaded from: classes.dex */
public class a {
    private static SimpleDateFormat U;
    private static SimpleDateFormat V;
    private static final e[] Z;

    /* renamed from: a0  reason: collision with root package name */
    private static final e[] f5242a0;

    /* renamed from: b0  reason: collision with root package name */
    private static final e[] f5243b0;

    /* renamed from: c0  reason: collision with root package name */
    private static final e[] f5244c0;

    /* renamed from: d0  reason: collision with root package name */
    private static final e[] f5245d0;

    /* renamed from: e0  reason: collision with root package name */
    private static final e f5246e0;

    /* renamed from: f0  reason: collision with root package name */
    private static final e[] f5247f0;

    /* renamed from: g0  reason: collision with root package name */
    private static final e[] f5248g0;

    /* renamed from: h0  reason: collision with root package name */
    private static final e[] f5249h0;

    /* renamed from: i0  reason: collision with root package name */
    private static final e[] f5250i0;

    /* renamed from: j0  reason: collision with root package name */
    static final e[][] f5251j0;

    /* renamed from: k0  reason: collision with root package name */
    private static final e[] f5252k0;

    /* renamed from: l0  reason: collision with root package name */
    private static final HashMap<Integer, e>[] f5253l0;

    /* renamed from: m0  reason: collision with root package name */
    private static final HashMap<String, e>[] f5254m0;

    /* renamed from: n0  reason: collision with root package name */
    private static final HashSet<String> f5255n0;

    /* renamed from: o0  reason: collision with root package name */
    private static final HashMap<Integer, Integer> f5256o0;

    /* renamed from: p0  reason: collision with root package name */
    static final Charset f5257p0;

    /* renamed from: q0  reason: collision with root package name */
    static final byte[] f5258q0;

    /* renamed from: r0  reason: collision with root package name */
    private static final byte[] f5259r0;

    /* renamed from: s0  reason: collision with root package name */
    private static final Pattern f5260s0;

    /* renamed from: t0  reason: collision with root package name */
    private static final Pattern f5261t0;

    /* renamed from: u0  reason: collision with root package name */
    private static final Pattern f5262u0;

    /* renamed from: v0  reason: collision with root package name */
    private static final Pattern f5264v0;

    /* renamed from: a  reason: collision with root package name */
    private String f5269a;

    /* renamed from: b  reason: collision with root package name */
    private FileDescriptor f5270b;

    /* renamed from: c  reason: collision with root package name */
    private AssetManager.AssetInputStream f5271c;

    /* renamed from: d  reason: collision with root package name */
    private int f5272d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5273e;

    /* renamed from: f  reason: collision with root package name */
    private final HashMap<String, d>[] f5274f;

    /* renamed from: g  reason: collision with root package name */
    private Set<Integer> f5275g;

    /* renamed from: h  reason: collision with root package name */
    private ByteOrder f5276h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5277i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f5278j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5279k;

    /* renamed from: l  reason: collision with root package name */
    private int f5280l;

    /* renamed from: m  reason: collision with root package name */
    private int f5281m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f5282n;

    /* renamed from: o  reason: collision with root package name */
    private int f5283o;

    /* renamed from: p  reason: collision with root package name */
    private int f5284p;

    /* renamed from: q  reason: collision with root package name */
    private int f5285q;

    /* renamed from: r  reason: collision with root package name */
    private int f5286r;

    /* renamed from: s  reason: collision with root package name */
    private int f5287s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f5288t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f5289u;

    /* renamed from: v  reason: collision with root package name */
    private static final boolean f5263v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w  reason: collision with root package name */
    private static final List<Integer> f5265w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x  reason: collision with root package name */
    private static final List<Integer> f5266x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f5267y = {8, 8, 8};

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f5268z = {4};
    public static final int[] A = {8};
    static final byte[] B = {-1, -40, -1};
    private static final byte[] C = {102, 116, 121, 112};
    private static final byte[] D = {109, 105, 102, 49};
    private static final byte[] E = {104, 101, 105, 99};
    private static final byte[] F = {79, 76, 89, 77, 80, 0};
    private static final byte[] G = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] H = {-119, 80, 78, 71, 13, 10, JSONParserBase.EOI, 10};
    private static final byte[] I = {101, 88, 73, 102};
    private static final byte[] J = {73, 72, 68, 82};
    private static final byte[] K = {73, 69, 78, 68};
    private static final byte[] L = {82, 73, 70, 70};
    private static final byte[] M = {87, 69, 66, 80};
    private static final byte[] N = {69, 88, 73, 70};
    private static final byte[] O = {-99, 1, 42};
    private static final byte[] P = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] R = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] T = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class b extends InputStream implements DataInput {

        /* renamed from: e  reason: collision with root package name */
        private static final ByteOrder f5293e = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: f  reason: collision with root package name */
        private static final ByteOrder f5294f = ByteOrder.BIG_ENDIAN;

        /* renamed from: a  reason: collision with root package name */
        final DataInputStream f5295a;

        /* renamed from: b  reason: collision with root package name */
        private ByteOrder f5296b;

        /* renamed from: c  reason: collision with root package name */
        int f5297c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f5298d;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f5295a.available();
        }

        public int b() {
            return this.f5297c;
        }

        public long c() {
            return readInt() & 4294967295L;
        }

        public void d(ByteOrder byteOrder) {
            this.f5296b = byteOrder;
        }

        public void f(int i10) {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int skip = (int) this.f5295a.skip(i12);
                if (skip <= 0) {
                    if (this.f5298d == null) {
                        this.f5298d = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                    }
                    skip = this.f5295a.read(this.f5298d, 0, Math.min((int) UserMetadata.MAX_INTERNAL_KEY_SIZE, i12));
                    if (skip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += skip;
            }
            this.f5297c += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f5297c++;
            return this.f5295a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f5297c++;
            return this.f5295a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            this.f5297c++;
            int read = this.f5295a.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f5297c += 2;
            return this.f5295a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) {
            this.f5297c += i11;
            this.f5295a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() {
            this.f5297c += 4;
            int read = this.f5295a.read();
            int read2 = this.f5295a.read();
            int read3 = this.f5295a.read();
            int read4 = this.f5295a.read();
            if ((read | read2 | read3 | read4) >= 0) {
                ByteOrder byteOrder = this.f5296b;
                if (byteOrder == f5293e) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5294f) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f5296b);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            this.f5297c += 8;
            int read = this.f5295a.read();
            int read2 = this.f5295a.read();
            int read3 = this.f5295a.read();
            int read4 = this.f5295a.read();
            int read5 = this.f5295a.read();
            int read6 = this.f5295a.read();
            int read7 = this.f5295a.read();
            int read8 = this.f5295a.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                ByteOrder byteOrder = this.f5296b;
                if (byteOrder == f5293e) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5294f) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                throw new IOException("Invalid byte order: " + this.f5296b);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            this.f5297c += 2;
            int read = this.f5295a.read();
            int read2 = this.f5295a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f5296b;
                if (byteOrder == f5293e) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f5294f) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f5296b);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f5297c += 2;
            return this.f5295a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f5297c++;
            return this.f5295a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            this.f5297c += 2;
            int read = this.f5295a.read();
            int read2 = this.f5295a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f5296b;
                if (byteOrder == f5293e) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f5294f) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f5296b);
            }
            throw new EOFException();
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            this.f5296b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f5295a = dataInputStream;
            dataInputStream.mark(0);
            this.f5297c = 0;
            this.f5296b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int read = this.f5295a.read(bArr, i10, i11);
            this.f5297c += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            this.f5297c += bArr.length;
            this.f5295a.readFully(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class c extends FilterOutputStream {

        /* renamed from: a  reason: collision with root package name */
        final OutputStream f5299a;

        /* renamed from: b  reason: collision with root package name */
        private ByteOrder f5300b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f5299a = outputStream;
            this.f5300b = byteOrder;
        }

        public void b(ByteOrder byteOrder) {
            this.f5300b = byteOrder;
        }

        public void c(int i10) {
            this.f5299a.write(i10);
        }

        public void d(int i10) {
            ByteOrder byteOrder = this.f5300b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f5299a.write((i10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f5299a.write((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((i10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            }
        }

        public void f(short s10) {
            ByteOrder byteOrder = this.f5300b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f5299a.write((s10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((s10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f5299a.write((s10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                this.f5299a.write((s10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            }
        }

        public void k(long j10) {
            d((int) j10);
        }

        public void n(int i10) {
            f((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) {
            this.f5299a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            this.f5299a.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f5301a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5302b;

        /* renamed from: c  reason: collision with root package name */
        public final long f5303c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f5304d;

        d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f5257p0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d10 : dArr) {
                wrap.putDouble(d10);
            }
            return new d(12, dArr.length, wrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i10 : iArr) {
                wrap.putInt(i10);
            }
            return new d(9, iArr.length, wrap.array());
        }

        public static d d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[10] * fVarArr.length]);
            wrap.order(byteOrder);
            for (f fVar : fVarArr) {
                wrap.putInt((int) fVar.f5309a);
                wrap.putInt((int) fVar.f5310b);
            }
            return new d(10, fVarArr.length, wrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f5257p0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j10, ByteOrder byteOrder) {
            return g(new long[]{j10}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j10 : jArr) {
                wrap.putInt((int) j10);
            }
            return new d(4, jArr.length, wrap.array());
        }

        public static d h(f fVar, ByteOrder byteOrder) {
            return i(new f[]{fVar}, byteOrder);
        }

        public static d i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[5] * fVarArr.length]);
            wrap.order(byteOrder);
            for (f fVar : fVarArr) {
                wrap.putInt((int) fVar.f5309a);
                wrap.putInt((int) fVar.f5310b);
            }
            return new d(5, fVarArr.length, wrap.array());
        }

        public static d j(int i10, ByteOrder byteOrder) {
            return k(new int[]{i10}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i10 : iArr) {
                wrap.putShort((short) i10);
            }
            return new d(3, iArr.length, wrap.array());
        }

        public double l(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 != null) {
                if (o10 instanceof String) {
                    return Double.parseDouble((String) o10);
                }
                if (o10 instanceof long[]) {
                    long[] jArr = (long[]) o10;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (o10 instanceof int[]) {
                    int[] iArr = (int[]) o10;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (o10 instanceof double[]) {
                    double[] dArr = (double[]) o10;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (o10 instanceof f[]) {
                    f[] fVarArr = (f[]) o10;
                    if (fVarArr.length == 1) {
                        return fVarArr[0].a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int m(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 != null) {
                if (o10 instanceof String) {
                    return Integer.parseInt((String) o10);
                }
                if (o10 instanceof long[]) {
                    long[] jArr = (long[]) o10;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (o10 instanceof int[]) {
                    int[] iArr = (int[]) o10;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public String n(ByteOrder byteOrder) {
            Object o10 = o(byteOrder);
            if (o10 == null) {
                return null;
            }
            if (o10 instanceof String) {
                return (String) o10;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (o10 instanceof long[]) {
                long[] jArr = (long[]) o10;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
                return sb2.toString();
            } else if (o10 instanceof int[]) {
                int[] iArr = (int[]) o10;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
                return sb2.toString();
            } else if (o10 instanceof double[]) {
                double[] dArr = (double[]) o10;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
                return sb2.toString();
            } else if (!(o10 instanceof f[])) {
                return null;
            } else {
                f[] fVarArr = (f[]) o10;
                while (i10 < fVarArr.length) {
                    sb2.append(fVarArr[i10].f5309a);
                    sb2.append('/');
                    sb2.append(fVarArr[i10].f5310b);
                    i10++;
                    if (i10 != fVarArr.length) {
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
                return sb2.toString();
            }
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0198: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:151:0x0198 */
        /* JADX WARN: Removed duplicated region for block: B:182:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object o(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 448
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.d.o(java.nio.ByteOrder):java.lang.Object");
        }

        public int p() {
            return a.X[this.f5301a] * this.f5302b;
        }

        public String toString() {
            return "(" + a.W[this.f5301a] + ", data length:" + this.f5304d.length + ")";
        }

        d(int i10, int i11, long j10, byte[] bArr) {
            this.f5301a = i10;
            this.f5302b = i11;
            this.f5303c = j10;
            this.f5304d = bArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final long f5309a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5310b;

        f(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double a() {
            return this.f5309a / this.f5310b;
        }

        public String toString() {
            return this.f5309a + "/" + this.f5310b;
        }

        f(long j10, long j11) {
            if (j11 == 0) {
                this.f5309a = 0L;
                this.f5310b = 1L;
                return;
            }
            this.f5309a = j10;
            this.f5310b = j11;
        }
    }

    static {
        e[] eVarArr;
        e[] eVarArr2 = {new e("NewSubfileType", 254, 4), new e("SubfileType", LoaderCallbackInterface.INIT_FAILED, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new e("DateTime", 306, 2), new e("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new e("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new e("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", IronSourceConstants.INIT_COMPLETE, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        Z = eVarArr2;
        e[] eVarArr3 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f5242a0 = eVarArr3;
        e[] eVarArr4 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f5243b0 = eVarArr4;
        e[] eVarArr5 = {new e("InteroperabilityIndex", 1, 2)};
        f5244c0 = eVarArr5;
        e[] eVarArr6 = {new e("NewSubfileType", 254, 4), new e("SubfileType", LoaderCallbackInterface.INIT_FAILED, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new e("DateTime", 306, 2), new e("Artist", Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new e("WhitePoint", Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new e("PrimaryChromaticities", Sdk$SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", IronSourceConstants.INIT_COMPLETE, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f5245d0 = eVarArr6;
        f5246e0 = new e("StripOffsets", 273, 3);
        e[] eVarArr7 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f5247f0 = eVarArr7;
        e[] eVarArr8 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f5248g0 = eVarArr8;
        e[] eVarArr9 = {new e("AspectFrame", 4371, 3)};
        f5249h0 = eVarArr9;
        e[] eVarArr10 = {new e("ColorSpace", 55, 3)};
        f5250i0 = eVarArr10;
        e[][] eVarArr11 = {eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr6, eVarArr2, eVarArr7, eVarArr8, eVarArr9, eVarArr10};
        f5251j0 = eVarArr11;
        f5252k0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f5253l0 = new HashMap[eVarArr11.length];
        f5254m0 = new HashMap[eVarArr11.length];
        f5255n0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f5256o0 = new HashMap<>();
        Charset forName = Charset.forName("US-ASCII");
        f5257p0 = forName;
        f5258q0 = "Exif\u0000\u0000".getBytes(forName);
        f5259r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr12 = f5251j0;
            if (i10 < eVarArr12.length) {
                f5253l0[i10] = new HashMap<>();
                f5254m0[i10] = new HashMap<>();
                for (e eVar : eVarArr12[i10]) {
                    f5253l0[i10].put(Integer.valueOf(eVar.f5305a), eVar);
                    f5254m0[i10].put(eVar.f5306b, eVar);
                }
                i10++;
            } else {
                HashMap<Integer, Integer> hashMap = f5256o0;
                e[] eVarArr13 = f5252k0;
                hashMap.put(Integer.valueOf(eVarArr13[0].f5305a), 5);
                hashMap.put(Integer.valueOf(eVarArr13[1].f5305a), 1);
                hashMap.put(Integer.valueOf(eVarArr13[2].f5305a), 2);
                hashMap.put(Integer.valueOf(eVarArr13[3].f5305a), 3);
                hashMap.put(Integer.valueOf(eVarArr13[4].f5305a), 7);
                hashMap.put(Integer.valueOf(eVarArr13[5].f5305a), 8);
                f5260s0 = Pattern.compile(".*[1-9].*");
                f5261t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f5262u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f5264v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    public a(String str) {
        e[][] eVarArr = f5251j0;
        this.f5274f = new HashMap[eVarArr.length];
        this.f5275g = new HashSet(eVarArr.length);
        this.f5276h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            A(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    private void A(String str) {
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f5271c = null;
            this.f5269a = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    if (I(fileInputStream2.getFD())) {
                        this.f5270b = fileInputStream2.getFD();
                    } else {
                        this.f5270b = null;
                    }
                    N(fileInputStream2);
                    androidx.exifinterface.media.b.c(fileInputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    androidx.exifinterface.media.b.c(fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new NullPointerException("filename cannot be null");
        }
    }

    private static boolean B(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f5258q0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f5258q0;
            if (i10 < bArr3.length) {
                if (bArr2[i10] != bArr3[i10]) {
                    return false;
                }
                i10++;
            } else {
                return true;
            }
        }
    }

    private boolean C(byte[] bArr) {
        b bVar;
        long readInt;
        byte[] bArr2;
        long j10;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            readInt = bVar.readInt();
            bArr2 = new byte[4];
            bVar.read(bArr2);
        } catch (Exception e11) {
            e = e11;
            bVar2 = bVar;
            if (f5263v) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, C)) {
            bVar.close();
            return false;
        }
        if (readInt == 1) {
            readInt = bVar.readLong();
            j10 = 16;
            if (readInt < 16) {
                bVar.close();
                return false;
            }
        } else {
            j10 = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j11 = readInt - j10;
        if (j11 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z10 = false;
        boolean z11 = false;
        for (long j12 = 0; j12 < j11 / 4; j12++) {
            if (bVar.read(bArr3) != 4) {
                bVar.close();
                return false;
            }
            if (j12 != 1) {
                if (Arrays.equals(bArr3, D)) {
                    z10 = true;
                } else if (Arrays.equals(bArr3, E)) {
                    z11 = true;
                }
                if (z10 && z11) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    private static boolean D(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = B;
            if (i10 < bArr2.length) {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            } else {
                return true;
            }
        }
    }

    private boolean E(byte[] bArr) {
        boolean z10 = false;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder Q2 = Q(bVar2);
                this.f5276h = Q2;
                bVar2.d(Q2);
                short readShort = bVar2.readShort();
                z10 = (readShort == 20306 || readShort == 21330) ? true : true;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean F(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = H;
            if (i10 < bArr2.length) {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            } else {
                return true;
            }
        }
    }

    private boolean G(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean H(byte[] bArr) {
        boolean z10 = false;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder Q2 = Q(bVar2);
                this.f5276h = Q2;
                bVar2.d(Q2);
                if (bVar2.readShort() == 85) {
                    z10 = true;
                }
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean I(FileDescriptor fileDescriptor) {
        try {
            b.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (f5263v) {
                Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                return false;
            }
            return false;
        }
    }

    private boolean J(HashMap hashMap) {
        d dVar;
        int m10;
        d dVar2 = (d) hashMap.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.o(this.f5276h);
            int[] iArr2 = f5267y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f5272d == 3 && (dVar = (d) hashMap.get("PhotometricInterpretation")) != null && (((m10 = dVar.m(this.f5276h)) == 1 && Arrays.equals(iArr, A)) || (m10 == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (f5263v) {
            Log.d("ExifInterface", "Unsupported data type value");
            return false;
        }
        return false;
    }

    private static boolean K(int i10) {
        if (i10 != 4 && i10 != 13 && i10 != 14) {
            return false;
        }
        return true;
    }

    private boolean L(HashMap hashMap) {
        d dVar = (d) hashMap.get("ImageLength");
        d dVar2 = (d) hashMap.get("ImageWidth");
        if (dVar != null && dVar2 != null) {
            int m10 = dVar.m(this.f5276h);
            int m11 = dVar2.m(this.f5276h);
            if (m10 <= 512 && m11 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean M(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = L;
            if (i10 < bArr2.length) {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            } else {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = M;
                    if (i11 < bArr3.length) {
                        if (bArr[L.length + i11 + 4] != bArr3[i11]) {
                            return false;
                        }
                        i11++;
                    } else {
                        return true;
                    }
                }
            }
        }
    }

    private void N(InputStream inputStream) {
        boolean z10;
        if (inputStream != null) {
            for (int i10 = 0; i10 < f5251j0.length; i10++) {
                try {
                    try {
                        this.f5274f[i10] = new HashMap<>();
                    } finally {
                        a();
                        if (f5263v) {
                            P();
                        }
                    }
                } catch (IOException | UnsupportedOperationException e10) {
                    boolean z11 = f5263v;
                    if (z11) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e10);
                    }
                    a();
                    if (!z11) {
                        return;
                    }
                }
            }
            if (!this.f5273e) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                this.f5272d = n(bufferedInputStream);
                inputStream = bufferedInputStream;
            }
            if (f0(this.f5272d)) {
                g gVar = new g(inputStream);
                if (this.f5273e) {
                    t(gVar);
                } else {
                    int i11 = this.f5272d;
                    if (i11 == 12) {
                        k(gVar);
                    } else if (i11 == 7) {
                        o(gVar);
                    } else if (i11 == 10) {
                        s(gVar);
                    } else {
                        r(gVar);
                    }
                }
                gVar.k(this.f5284p);
                e0(gVar);
            } else {
                b bVar = new b(inputStream);
                int i12 = this.f5272d;
                if (i12 == 4) {
                    l(bVar, 0, 0);
                } else if (i12 == 13) {
                    p(bVar);
                } else if (i12 == 9) {
                    q(bVar);
                } else if (i12 == 14) {
                    w(bVar);
                }
            }
            if (!z10) {
                return;
            }
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    private void O(b bVar) {
        ByteOrder Q2 = Q(bVar);
        this.f5276h = Q2;
        bVar.d(Q2);
        int readUnsignedShort = bVar.readUnsignedShort();
        int i10 = this.f5272d;
        if (i10 != 7 && i10 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = bVar.readInt();
        if (readInt >= 8) {
            int i11 = readInt - 8;
            if (i11 > 0) {
                bVar.f(i11);
                return;
            }
            return;
        }
        throw new IOException("Invalid first Ifd offset: " + readInt);
    }

    private void P() {
        for (int i10 = 0; i10 < this.f5274f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f5274f[i10].size());
            for (Map.Entry<String, d> entry : this.f5274f[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.f5276h) + "'");
            }
        }
    }

    private ByteOrder Q(b bVar) {
        short readShort = bVar.readShort();
        if (readShort != 18761) {
            if (readShort == 19789) {
                if (f5263v) {
                    Log.d("ExifInterface", "readExifSegment: Byte Align MM");
                }
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
        if (f5263v) {
            Log.d("ExifInterface", "readExifSegment: Byte Align II");
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void R(byte[] bArr, int i10) {
        g gVar = new g(bArr);
        O(gVar);
        S(gVar, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void S(androidx.exifinterface.media.a.g r30, int r31) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.S(androidx.exifinterface.media.a$g, int):void");
    }

    private void T(String str) {
        for (int i10 = 0; i10 < f5251j0.length; i10++) {
            this.f5274f[i10].remove(str);
        }
    }

    private void U(int i10, String str, String str2) {
        if (!this.f5274f[i10].isEmpty() && this.f5274f[i10].get(str) != null) {
            HashMap<String, d> hashMap = this.f5274f[i10];
            hashMap.put(str2, hashMap.get(str));
            this.f5274f[i10].remove(str);
        }
    }

    private void V(g gVar, int i10) {
        d dVar = this.f5274f[i10].get("ImageLength");
        d dVar2 = this.f5274f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f5274f[i10].get("JPEGInterchangeFormat");
            d dVar4 = this.f5274f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 != null && dVar4 != null) {
                int m10 = dVar3.m(this.f5276h);
                int m11 = dVar3.m(this.f5276h);
                gVar.k(m10);
                byte[] bArr = new byte[m11];
                gVar.read(bArr);
                l(new b(bArr), m10, i10);
            }
        }
    }

    private void X(InputStream inputStream, OutputStream outputStream) {
        d dVar;
        if (f5263v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() == -1) {
            cVar.c(-1);
            if (bVar.readByte() == -40) {
                cVar.c(-40);
                if (g("Xmp") != null && this.f5289u) {
                    dVar = this.f5274f[0].remove("Xmp");
                } else {
                    dVar = null;
                }
                cVar.c(-1);
                cVar.c(-31);
                j0(cVar);
                if (dVar != null) {
                    this.f5274f[0].put("Xmp", dVar);
                }
                byte[] bArr = new byte[4096];
                while (bVar.readByte() == -1) {
                    byte readByte = bVar.readByte();
                    if (readByte != -39 && readByte != -38) {
                        if (readByte != -31) {
                            cVar.c(-1);
                            cVar.c(readByte);
                            int readUnsignedShort = bVar.readUnsignedShort();
                            cVar.n(readUnsignedShort);
                            int i10 = readUnsignedShort - 2;
                            if (i10 >= 0) {
                                while (i10 > 0) {
                                    int read = bVar.read(bArr, 0, Math.min(i10, 4096));
                                    if (read >= 0) {
                                        cVar.write(bArr, 0, read);
                                        i10 -= read;
                                    }
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        } else {
                            int readUnsignedShort2 = bVar.readUnsignedShort() - 2;
                            if (readUnsignedShort2 >= 0) {
                                byte[] bArr2 = new byte[6];
                                if (readUnsignedShort2 >= 6) {
                                    if (bVar.read(bArr2) == 6) {
                                        if (Arrays.equals(bArr2, f5258q0)) {
                                            bVar.f(readUnsignedShort2 - 6);
                                        }
                                    } else {
                                        throw new IOException("Invalid exif");
                                    }
                                }
                                cVar.c(-1);
                                cVar.c(readByte);
                                cVar.n(readUnsignedShort2 + 2);
                                if (readUnsignedShort2 >= 6) {
                                    readUnsignedShort2 -= 6;
                                    cVar.write(bArr2);
                                }
                                while (readUnsignedShort2 > 0) {
                                    int read2 = bVar.read(bArr, 0, Math.min(readUnsignedShort2, 4096));
                                    if (read2 >= 0) {
                                        cVar.write(bArr, 0, read2);
                                        readUnsignedShort2 -= read2;
                                    }
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        cVar.c(-1);
                        cVar.c(readByte);
                        androidx.exifinterface.media.b.e(bVar, cVar);
                        return;
                    }
                }
                throw new IOException("Invalid marker");
            }
            throw new IOException("Invalid marker");
        }
        throw new IOException("Invalid marker");
    }

    private void Y(InputStream inputStream, OutputStream outputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (f5263v) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = H;
        androidx.exifinterface.media.b.f(bVar, cVar, bArr.length);
        int i10 = this.f5284p;
        if (i10 == 0) {
            int readInt = bVar.readInt();
            cVar.d(readInt);
            androidx.exifinterface.media.b.f(bVar, cVar, readInt + 4 + 4);
        } else {
            androidx.exifinterface.media.b.f(bVar, cVar, ((i10 - bArr.length) - 4) - 4);
            bVar.f(bVar.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, byteOrder);
            j0(cVar2);
            byte[] byteArray = ((ByteArrayOutputStream) cVar2.f5299a).toByteArray();
            cVar.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            cVar.d((int) crc32.getValue());
            androidx.exifinterface.media.b.c(byteArrayOutputStream);
            androidx.exifinterface.media.b.e(bVar, cVar);
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            androidx.exifinterface.media.b.c(byteArrayOutputStream2);
            throw th;
        }
    }

    private void Z(InputStream inputStream, OutputStream outputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (f5263v) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = L;
        androidx.exifinterface.media.b.f(bVar, cVar, bArr.length);
        byte[] bArr2 = M;
        bVar.f(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, byteOrder);
            int i15 = this.f5284p;
            if (i15 != 0) {
                androidx.exifinterface.media.b.f(bVar, cVar2, ((i15 - ((bArr.length + 4) + bArr2.length)) - 4) - 4);
                bVar.f(4);
                int readInt = bVar.readInt();
                if (readInt % 2 != 0) {
                    readInt++;
                }
                bVar.f(readInt);
                j0(cVar2);
            } else {
                byte[] bArr3 = new byte[4];
                if (bVar.read(bArr3) == 4) {
                    byte[] bArr4 = P;
                    boolean z10 = false;
                    boolean z11 = true;
                    if (Arrays.equals(bArr3, bArr4)) {
                        int readInt2 = bVar.readInt();
                        if (readInt2 % 2 == 1) {
                            i14 = readInt2 + 1;
                        } else {
                            i14 = readInt2;
                        }
                        byte[] bArr5 = new byte[i14];
                        bVar.read(bArr5);
                        byte b10 = (byte) (8 | bArr5[0]);
                        bArr5[0] = b10;
                        if (((b10 >> 1) & 1) == 1) {
                            z10 = true;
                        }
                        cVar2.write(bArr4);
                        cVar2.d(readInt2);
                        cVar2.write(bArr5);
                        if (z10) {
                            d(bVar, cVar2, S, null);
                            while (true) {
                                byte[] bArr6 = new byte[4];
                                inputStream.read(bArr6);
                                if (!Arrays.equals(bArr6, T)) {
                                    break;
                                }
                                e(bVar, cVar2, bArr6);
                            }
                            j0(cVar2);
                        } else {
                            d(bVar, cVar2, R, Q);
                            j0(cVar2);
                        }
                    } else {
                        byte[] bArr7 = R;
                        if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, Q)) {
                            int readInt3 = bVar.readInt();
                            if (readInt3 % 2 == 1) {
                                i10 = readInt3 + 1;
                            } else {
                                i10 = readInt3;
                            }
                            byte[] bArr8 = new byte[3];
                            if (Arrays.equals(bArr3, bArr7)) {
                                bVar.read(bArr8);
                                byte[] bArr9 = new byte[3];
                                if (bVar.read(bArr9) == 3 && Arrays.equals(O, bArr9)) {
                                    i11 = bVar.readInt();
                                    i10 -= 10;
                                    i13 = (i11 << 2) >> 18;
                                    i12 = (i11 << 18) >> 18;
                                    z11 = false;
                                } else {
                                    throw new IOException("Encountered error while checking VP8 signature");
                                }
                            } else if (Arrays.equals(bArr3, Q)) {
                                if (bVar.readByte() == 47) {
                                    i11 = bVar.readInt();
                                    i12 = (i11 & 16383) + 1;
                                    i13 = ((i11 & 268419072) >>> 14) + 1;
                                    if ((i11 & 268435456) == 0) {
                                        z11 = false;
                                    }
                                    i10 -= 5;
                                } else {
                                    throw new IOException("Encountered error while checking VP8L signature");
                                }
                            } else {
                                i11 = 0;
                                z11 = false;
                                i12 = 0;
                                i13 = 0;
                            }
                            cVar2.write(bArr4);
                            cVar2.d(10);
                            byte[] bArr10 = new byte[10];
                            if (z11) {
                                bArr10[0] = (byte) (bArr10[0] | 16);
                            }
                            bArr10[0] = (byte) (bArr10[0] | 8);
                            int i16 = i12 - 1;
                            int i17 = i13 - 1;
                            bArr10[4] = (byte) i16;
                            bArr10[5] = (byte) (i16 >> 8);
                            bArr10[6] = (byte) (i16 >> 16);
                            bArr10[7] = (byte) i17;
                            bArr10[8] = (byte) (i17 >> 8);
                            bArr10[9] = (byte) (i17 >> 16);
                            cVar2.write(bArr10);
                            cVar2.write(bArr3);
                            cVar2.d(readInt3);
                            if (Arrays.equals(bArr3, bArr7)) {
                                cVar2.write(bArr8);
                                cVar2.write(O);
                                cVar2.d(i11);
                            } else if (Arrays.equals(bArr3, Q)) {
                                cVar2.write(47);
                                cVar2.d(i11);
                            }
                            androidx.exifinterface.media.b.f(bVar, cVar2, i10);
                            j0(cVar2);
                        }
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                }
            }
            androidx.exifinterface.media.b.e(bVar, cVar2);
            int size = byteArrayOutputStream.size();
            byte[] bArr11 = M;
            cVar.d(size + bArr11.length);
            cVar.write(bArr11);
            byteArrayOutputStream.writeTo(cVar);
            androidx.exifinterface.media.b.c(byteArrayOutputStream);
        } catch (Exception e11) {
            e = e11;
            byteArrayOutputStream2 = byteArrayOutputStream;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            androidx.exifinterface.media.b.c(byteArrayOutputStream2);
            throw th;
        }
    }

    private void a() {
        String g10 = g("DateTimeOriginal");
        if (g10 != null && g("DateTime") == null) {
            this.f5274f[0].put("DateTime", d.e(g10));
        }
        if (g("ImageWidth") == null) {
            this.f5274f[0].put("ImageWidth", d.f(0L, this.f5276h));
        }
        if (g("ImageLength") == null) {
            this.f5274f[0].put("ImageLength", d.f(0L, this.f5276h));
        }
        if (g("Orientation") == null) {
            this.f5274f[0].put("Orientation", d.f(0L, this.f5276h));
        }
        if (g("LightSource") == null) {
            this.f5274f[1].put("LightSource", d.f(0L, this.f5276h));
        }
    }

    private String b(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        long round = Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d);
        return j10 + "/1," + j11 + "/1," + round + "/10000000";
    }

    private static double c(String str, String str2) {
        try {
            String[] split = str.split(SchemaConstants.SEPARATOR_COMMA, -1);
            String[] split2 = split[0].split("/", -1);
            String[] split3 = split[1].split("/", -1);
            String[] split4 = split[2].split("/", -1);
            double parseDouble = (Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim())) + ((Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim())) / 60.0d) + ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return parseDouble;
            }
            return -parseDouble;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void d(b bVar, c cVar, byte[] bArr, byte[] bArr2) {
        Charset charset;
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                sb2.append(new String(bArr, f5257p0));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb2.append(str);
                throw new IOException(sb2.toString());
            }
            e(bVar, cVar, bArr3);
            if (!Arrays.equals(bArr3, bArr)) {
                if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private void e(b bVar, c cVar, byte[] bArr) {
        int readInt = bVar.readInt();
        cVar.write(bArr);
        cVar.d(readInt);
        if (readInt % 2 == 1) {
            readInt++;
        }
        androidx.exifinterface.media.b.f(bVar, cVar, readInt);
    }

    private void e0(b bVar) {
        HashMap<String, d> hashMap = this.f5274f[4];
        d dVar = hashMap.get("Compression");
        if (dVar != null) {
            int m10 = dVar.m(this.f5276h);
            this.f5283o = m10;
            if (m10 != 1) {
                if (m10 != 6) {
                    if (m10 != 7) {
                        return;
                    }
                } else {
                    y(bVar, hashMap);
                    return;
                }
            }
            if (J(hashMap)) {
                z(bVar, hashMap);
                return;
            }
            return;
        }
        this.f5283o = 6;
        y(bVar, hashMap);
    }

    private static boolean f0(int i10) {
        if (i10 != 4 && i10 != 9 && i10 != 13 && i10 != 14) {
            return true;
        }
        return false;
    }

    private void g0(int i10, int i11) {
        if (!this.f5274f[i10].isEmpty() && !this.f5274f[i11].isEmpty()) {
            d dVar = this.f5274f[i10].get("ImageLength");
            d dVar2 = this.f5274f[i10].get("ImageWidth");
            d dVar3 = this.f5274f[i11].get("ImageLength");
            d dVar4 = this.f5274f[i11].get("ImageWidth");
            if (dVar != null && dVar2 != null) {
                if (dVar3 != null && dVar4 != null) {
                    int m10 = dVar.m(this.f5276h);
                    int m11 = dVar2.m(this.f5276h);
                    int m12 = dVar3.m(this.f5276h);
                    int m13 = dVar4.m(this.f5276h);
                    if (m10 < m12 && m11 < m13) {
                        HashMap<String, d>[] hashMapArr = this.f5274f;
                        HashMap<String, d> hashMap = hashMapArr[i10];
                        hashMapArr[i10] = hashMapArr[i11];
                        hashMapArr[i11] = hashMap;
                    }
                } else if (f5263v) {
                    Log.d("ExifInterface", "Second image does not contain valid size information");
                }
            } else if (f5263v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
            }
        } else if (f5263v) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    private void h0(g gVar, int i10) {
        d j10;
        d j11;
        d dVar = this.f5274f[i10].get("DefaultCropSize");
        d dVar2 = this.f5274f[i10].get("SensorTopBorder");
        d dVar3 = this.f5274f[i10].get("SensorLeftBorder");
        d dVar4 = this.f5274f[i10].get("SensorBottomBorder");
        d dVar5 = this.f5274f[i10].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f5301a == 5) {
                f[] fVarArr = (f[]) dVar.o(this.f5276h);
                if (fVarArr != null && fVarArr.length == 2) {
                    j10 = d.h(fVarArr[0], this.f5276h);
                    j11 = d.h(fVarArr[1], this.f5276h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                }
            } else {
                int[] iArr = (int[]) dVar.o(this.f5276h);
                if (iArr != null && iArr.length == 2) {
                    j10 = d.j(iArr[0], this.f5276h);
                    j11 = d.j(iArr[1], this.f5276h);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
            }
            this.f5274f[i10].put("ImageWidth", j10);
            this.f5274f[i10].put("ImageLength", j11);
        } else if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int m10 = dVar2.m(this.f5276h);
            int m11 = dVar4.m(this.f5276h);
            int m12 = dVar5.m(this.f5276h);
            int m13 = dVar3.m(this.f5276h);
            if (m11 > m10 && m12 > m13) {
                d j12 = d.j(m11 - m10, this.f5276h);
                d j13 = d.j(m12 - m13, this.f5276h);
                this.f5274f[i10].put("ImageLength", j12);
                this.f5274f[i10].put("ImageWidth", j13);
            }
        } else {
            V(gVar, i10);
        }
    }

    private void i0() {
        g0(0, 5);
        g0(0, 4);
        g0(5, 4);
        d dVar = this.f5274f[1].get("PixelXDimension");
        d dVar2 = this.f5274f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f5274f[0].put("ImageWidth", dVar);
            this.f5274f[0].put("ImageLength", dVar2);
        }
        if (this.f5274f[4].isEmpty() && L(this.f5274f[5])) {
            HashMap<String, d>[] hashMapArr = this.f5274f;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!L(this.f5274f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        U(0, "ThumbnailOrientation", "Orientation");
        U(0, "ThumbnailImageLength", "ImageLength");
        U(0, "ThumbnailImageWidth", "ImageWidth");
        U(5, "ThumbnailOrientation", "Orientation");
        U(5, "ThumbnailImageLength", "ImageLength");
        U(5, "ThumbnailImageWidth", "ImageWidth");
        U(4, "Orientation", "ThumbnailOrientation");
        U(4, "ImageLength", "ThumbnailImageLength");
        U(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private d j(String str) {
        if (str != null) {
            if ("ISOSpeedRatings".equals(str)) {
                if (f5263v) {
                    Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str = "PhotographicSensitivity";
            }
            for (int i10 = 0; i10 < f5251j0.length; i10++) {
                d dVar = this.f5274f[i10].get(str);
                if (dVar != null) {
                    return dVar;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    private int j0(c cVar) {
        short s10;
        e[][] eVarArr = f5251j0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f5252k0) {
            T(eVar.f5306b);
        }
        if (this.f5277i) {
            if (this.f5278j) {
                T("StripOffsets");
                T("StripByteCounts");
            } else {
                T("JPEGInterchangeFormat");
                T("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < f5251j0.length; i10++) {
            for (Object obj : this.f5274f[i10].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f5274f[i10].remove(entry.getKey());
                }
            }
        }
        if (!this.f5274f[1].isEmpty()) {
            this.f5274f[0].put(f5252k0[1].f5306b, d.f(0L, this.f5276h));
        }
        if (!this.f5274f[2].isEmpty()) {
            this.f5274f[0].put(f5252k0[2].f5306b, d.f(0L, this.f5276h));
        }
        if (!this.f5274f[3].isEmpty()) {
            this.f5274f[1].put(f5252k0[3].f5306b, d.f(0L, this.f5276h));
        }
        if (this.f5277i) {
            if (this.f5278j) {
                this.f5274f[4].put("StripOffsets", d.j(0, this.f5276h));
                this.f5274f[4].put("StripByteCounts", d.j(this.f5281m, this.f5276h));
            } else {
                this.f5274f[4].put("JPEGInterchangeFormat", d.f(0L, this.f5276h));
                this.f5274f[4].put("JPEGInterchangeFormatLength", d.f(this.f5281m, this.f5276h));
            }
        }
        for (int i11 = 0; i11 < f5251j0.length; i11++) {
            int i12 = 0;
            for (Map.Entry<String, d> entry2 : this.f5274f[i11].entrySet()) {
                int p10 = entry2.getValue().p();
                if (p10 > 4) {
                    i12 += p10;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < f5251j0.length; i14++) {
            if (!this.f5274f[i14].isEmpty()) {
                iArr[i14] = i13;
                i13 += (this.f5274f[i14].size() * 12) + 2 + 4 + iArr2[i14];
            }
        }
        if (this.f5277i) {
            if (this.f5278j) {
                this.f5274f[4].put("StripOffsets", d.j(i13, this.f5276h));
            } else {
                this.f5274f[4].put("JPEGInterchangeFormat", d.f(i13, this.f5276h));
            }
            this.f5280l = i13;
            i13 += this.f5281m;
        }
        if (this.f5272d == 4) {
            i13 += 8;
        }
        if (f5263v) {
            for (int i15 = 0; i15 < f5251j0.length; i15++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i15), Integer.valueOf(iArr[i15]), Integer.valueOf(this.f5274f[i15].size()), Integer.valueOf(iArr2[i15]), Integer.valueOf(i13)));
            }
        }
        if (!this.f5274f[1].isEmpty()) {
            this.f5274f[0].put(f5252k0[1].f5306b, d.f(iArr[1], this.f5276h));
        }
        if (!this.f5274f[2].isEmpty()) {
            this.f5274f[0].put(f5252k0[2].f5306b, d.f(iArr[2], this.f5276h));
        }
        if (!this.f5274f[3].isEmpty()) {
            this.f5274f[1].put(f5252k0[3].f5306b, d.f(iArr[3], this.f5276h));
        }
        int i16 = this.f5272d;
        if (i16 != 4) {
            if (i16 != 13) {
                if (i16 == 14) {
                    cVar.write(N);
                    cVar.d(i13);
                }
            } else {
                cVar.d(i13);
                cVar.write(I);
            }
        } else {
            cVar.n(i13);
            cVar.write(f5258q0);
        }
        if (this.f5276h == ByteOrder.BIG_ENDIAN) {
            s10 = 19789;
        } else {
            s10 = 18761;
        }
        cVar.f(s10);
        cVar.b(this.f5276h);
        cVar.n(42);
        cVar.k(8L);
        for (int i17 = 0; i17 < f5251j0.length; i17++) {
            if (!this.f5274f[i17].isEmpty()) {
                cVar.n(this.f5274f[i17].size());
                int size = iArr[i17] + 2 + (this.f5274f[i17].size() * 12) + 4;
                for (Map.Entry<String, d> entry3 : this.f5274f[i17].entrySet()) {
                    int i18 = f5254m0[i17].get(entry3.getKey()).f5305a;
                    d value = entry3.getValue();
                    int p11 = value.p();
                    cVar.n(i18);
                    cVar.n(value.f5301a);
                    cVar.d(value.f5302b);
                    if (p11 > 4) {
                        cVar.k(size);
                        size += p11;
                    } else {
                        cVar.write(value.f5304d);
                        if (p11 < 4) {
                            while (p11 < 4) {
                                cVar.c(0);
                                p11++;
                            }
                        }
                    }
                }
                if (i17 == 0 && !this.f5274f[4].isEmpty()) {
                    cVar.k(iArr[4]);
                } else {
                    cVar.k(0L);
                }
                for (Map.Entry<String, d> entry4 : this.f5274f[i17].entrySet()) {
                    byte[] bArr = entry4.getValue().f5304d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f5277i) {
            cVar.write(v());
        }
        if (this.f5272d == 14 && i13 % 2 == 1) {
            cVar.c(0);
        }
        cVar.b(ByteOrder.BIG_ENDIAN);
        return i13;
    }

    private void k(g gVar) {
        String str;
        String str2;
        String str3;
        int i10;
        if (Build.VERSION.SDK_INT >= 28) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    b.C0071b.a(mediaMetadataRetriever, new C0070a(gVar));
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                    if ("yes".equals(extractMetadata3)) {
                        str = mediaMetadataRetriever.extractMetadata(29);
                        str2 = mediaMetadataRetriever.extractMetadata(30);
                        str3 = mediaMetadataRetriever.extractMetadata(31);
                    } else if ("yes".equals(extractMetadata4)) {
                        str = mediaMetadataRetriever.extractMetadata(18);
                        str2 = mediaMetadataRetriever.extractMetadata(19);
                        str3 = mediaMetadataRetriever.extractMetadata(24);
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    if (str != null) {
                        this.f5274f[0].put("ImageWidth", d.j(Integer.parseInt(str), this.f5276h));
                    }
                    if (str2 != null) {
                        this.f5274f[0].put("ImageLength", d.j(Integer.parseInt(str2), this.f5276h));
                    }
                    if (str3 != null) {
                        int parseInt = Integer.parseInt(str3);
                        if (parseInt != 90) {
                            if (parseInt != 180) {
                                if (parseInt != 270) {
                                    i10 = 1;
                                } else {
                                    i10 = 8;
                                }
                            } else {
                                i10 = 3;
                            }
                        } else {
                            i10 = 6;
                        }
                        this.f5274f[0].put("Orientation", d.j(i10, this.f5276h));
                    }
                    if (extractMetadata != null && extractMetadata2 != null) {
                        int parseInt2 = Integer.parseInt(extractMetadata);
                        int parseInt3 = Integer.parseInt(extractMetadata2);
                        if (parseInt3 > 6) {
                            gVar.k(parseInt2);
                            byte[] bArr = new byte[6];
                            if (gVar.read(bArr) == 6) {
                                int i11 = parseInt2 + 6;
                                int i12 = parseInt3 - 6;
                                if (Arrays.equals(bArr, f5258q0)) {
                                    byte[] bArr2 = new byte[i12];
                                    if (gVar.read(bArr2) == i12) {
                                        this.f5284p = i11;
                                        R(bArr2, 0);
                                    } else {
                                        throw new IOException("Can't read exif");
                                    }
                                } else {
                                    throw new IOException("Invalid identifier");
                                }
                            } else {
                                throw new IOException("Can't read identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    if (f5263v) {
                        Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
                    }
                    return;
                } catch (RuntimeException unused) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x019a, code lost:
        r22.d(r21.f5276h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019f, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184 A[LOOP:0: B:10:0x0038->B:63:0x0184, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l(androidx.exifinterface.media.a.b r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.l(androidx.exifinterface.media.a$b, int, int):void");
    }

    private int n(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (D(bArr)) {
            return 4;
        }
        if (G(bArr)) {
            return 9;
        }
        if (C(bArr)) {
            return 12;
        }
        if (E(bArr)) {
            return 7;
        }
        if (H(bArr)) {
            return 10;
        }
        if (F(bArr)) {
            return 13;
        }
        if (M(bArr)) {
            return 14;
        }
        return 0;
    }

    private void o(g gVar) {
        int i10;
        int i11;
        r(gVar);
        d dVar = this.f5274f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f5304d);
            gVar2.d(this.f5276h);
            byte[] bArr = F;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.k(0L);
            byte[] bArr3 = G;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.k(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.k(12L);
            }
            S(gVar2, 6);
            d dVar2 = this.f5274f[7].get("PreviewImageStart");
            d dVar3 = this.f5274f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f5274f[5].put("JPEGInterchangeFormat", dVar2);
                this.f5274f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f5274f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.f5276h);
                if (iArr != null && iArr.length == 4) {
                    int i12 = iArr[2];
                    int i13 = iArr[0];
                    if (i12 > i13 && (i10 = iArr[3]) > (i11 = iArr[1])) {
                        int i14 = (i12 - i13) + 1;
                        int i15 = (i10 - i11) + 1;
                        if (i14 < i15) {
                            int i16 = i14 + i15;
                            i15 = i16 - i15;
                            i14 = i16 - i15;
                        }
                        d j10 = d.j(i14, this.f5276h);
                        d j11 = d.j(i15, this.f5276h);
                        this.f5274f[0].put("ImageWidth", j10);
                        this.f5274f[0].put("ImageLength", j11);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    private void p(b bVar) {
        if (f5263v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.d(ByteOrder.BIG_ENDIAN);
        byte[] bArr = H;
        bVar.f(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = bVar.readInt();
                int i10 = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int i11 = i10 + 4;
                    if (i11 == 16 && !Arrays.equals(bArr2, J)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (!Arrays.equals(bArr2, K)) {
                        if (Arrays.equals(bArr2, I)) {
                            byte[] bArr3 = new byte[readInt];
                            if (bVar.read(bArr3) == readInt) {
                                int readInt2 = bVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr2);
                                crc32.update(bArr3);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f5284p = i11;
                                    R(bArr3, 0);
                                    i0();
                                    e0(new b(bArr3));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                        }
                        int i12 = readInt + 4;
                        bVar.f(i12);
                        length = i11 + i12;
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void q(b bVar) {
        boolean z10 = f5263v;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.f(i10 - bVar.b());
        bVar.read(bArr4);
        l(new b(bArr4), i10, 5);
        bVar.f(i12 - bVar.b());
        bVar.d(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i13 = 0; i13 < readInt; i13++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f5246e0.f5305a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                d j10 = d.j(readShort, this.f5276h);
                d j11 = d.j(readShort2, this.f5276h);
                this.f5274f[0].put("ImageLength", j10);
                this.f5274f[0].put("ImageWidth", j11);
                if (f5263v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.f(readUnsignedShort2);
        }
    }

    private void r(g gVar) {
        d dVar;
        O(gVar);
        S(gVar, 0);
        h0(gVar, 0);
        h0(gVar, 5);
        h0(gVar, 4);
        i0();
        if (this.f5272d == 8 && (dVar = this.f5274f[1].get("MakerNote")) != null) {
            g gVar2 = new g(dVar.f5304d);
            gVar2.d(this.f5276h);
            gVar2.f(6);
            S(gVar2, 9);
            d dVar2 = this.f5274f[9].get("ColorSpace");
            if (dVar2 != null) {
                this.f5274f[1].put("ColorSpace", dVar2);
            }
        }
    }

    private void s(g gVar) {
        if (f5263v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        r(gVar);
        d dVar = this.f5274f[0].get("JpgFromRaw");
        if (dVar != null) {
            l(new b(dVar.f5304d), (int) dVar.f5303c, 5);
        }
        d dVar2 = this.f5274f[0].get("ISO");
        d dVar3 = this.f5274f[1].get("PhotographicSensitivity");
        if (dVar2 != null && dVar3 == null) {
            this.f5274f[1].put("PhotographicSensitivity", dVar2);
        }
    }

    private void t(g gVar) {
        byte[] bArr = f5258q0;
        gVar.f(bArr.length);
        byte[] bArr2 = new byte[gVar.available()];
        gVar.readFully(bArr2);
        this.f5284p = bArr.length;
        R(bArr2, 0);
    }

    private void w(b bVar) {
        if (f5263v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.d(ByteOrder.LITTLE_ENDIAN);
        bVar.f(L.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = M;
        bVar.f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int readInt2 = bVar.readInt();
                    int i10 = length + 4 + 4;
                    if (Arrays.equals(N, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (bVar.read(bArr3) == readInt2) {
                            this.f5284p = i10;
                            R(bArr3, 0);
                            e0(new b(bArr3));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i10 + readInt2;
                    if (length == readInt) {
                        return;
                    }
                    if (length <= readInt) {
                        bVar.f(readInt2);
                    } else {
                        throw new IOException("Encountered WebP file with invalid chunk size");
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> x(String str) {
        int intValue;
        int i10;
        if (str.contains(SchemaConstants.SEPARATOR_COMMA)) {
            String[] split = str.split(SchemaConstants.SEPARATOR_COMMA, -1);
            Pair<Integer, Integer> x10 = x(split[0]);
            if (((Integer) x10.first).intValue() == 2) {
                return x10;
            }
            for (int i11 = 1; i11 < split.length; i11++) {
                Pair<Integer, Integer> x11 = x(split[i11]);
                if (!((Integer) x11.first).equals(x10.first) && !((Integer) x11.second).equals(x10.first)) {
                    intValue = -1;
                } else {
                    intValue = ((Integer) x10.first).intValue();
                }
                if (((Integer) x10.second).intValue() != -1 && (((Integer) x11.first).equals(x10.second) || ((Integer) x11.second).equals(x10.second))) {
                    i10 = ((Integer) x10.second).intValue();
                } else {
                    i10 = -1;
                }
                if (intValue == -1 && i10 == -1) {
                    return new Pair<>(2, -1);
                }
                if (intValue == -1) {
                    x10 = new Pair<>(Integer.valueOf(i10), -1);
                } else if (i10 == -1) {
                    x10 = new Pair<>(Integer.valueOf(intValue), -1);
                }
            }
            return x10;
        } else if (str.contains("/")) {
            String[] split2 = str.split("/", -1);
            if (split2.length == 2) {
                try {
                    long parseDouble = (long) Double.parseDouble(split2[0]);
                    long parseDouble2 = (long) Double.parseDouble(split2[1]);
                    if (parseDouble >= 0 && parseDouble2 >= 0) {
                        if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair<>(2, -1);
        } else {
            try {
                try {
                    Long valueOf = Long.valueOf(Long.parseLong(str));
                    if (valueOf.longValue() >= 0 && valueOf.longValue() <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                        return new Pair<>(3, 4);
                    }
                    if (valueOf.longValue() < 0) {
                        return new Pair<>(9, -1);
                    }
                    return new Pair<>(4, -1);
                } catch (NumberFormatException unused2) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused3) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
    }

    private void y(b bVar, HashMap hashMap) {
        d dVar = (d) hashMap.get("JPEGInterchangeFormat");
        d dVar2 = (d) hashMap.get("JPEGInterchangeFormatLength");
        if (dVar != null && dVar2 != null) {
            int m10 = dVar.m(this.f5276h);
            int m11 = dVar2.m(this.f5276h);
            if (this.f5272d == 7) {
                m10 += this.f5285q;
            }
            if (m10 > 0 && m11 > 0) {
                this.f5277i = true;
                if (this.f5269a == null && this.f5271c == null && this.f5270b == null) {
                    byte[] bArr = new byte[m11];
                    bVar.skip(m10);
                    bVar.read(bArr);
                    this.f5282n = bArr;
                }
                this.f5280l = m10;
                this.f5281m = m11;
            }
            if (f5263v) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m10 + ", length: " + m11);
            }
        }
    }

    private void z(b bVar, HashMap hashMap) {
        d dVar = (d) hashMap.get("StripOffsets");
        d dVar2 = (d) hashMap.get("StripByteCounts");
        if (dVar != null && dVar2 != null) {
            long[] d10 = androidx.exifinterface.media.b.d(dVar.o(this.f5276h));
            long[] d11 = androidx.exifinterface.media.b.d(dVar2.o(this.f5276h));
            if (d10 != null && d10.length != 0) {
                if (d11 != null && d11.length != 0) {
                    if (d10.length != d11.length) {
                        Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                        return;
                    }
                    long j10 = 0;
                    for (long j11 : d11) {
                        j10 += j11;
                    }
                    int i10 = (int) j10;
                    byte[] bArr = new byte[i10];
                    this.f5279k = true;
                    this.f5278j = true;
                    this.f5277i = true;
                    int i11 = 0;
                    int i12 = 0;
                    for (int i13 = 0; i13 < d10.length; i13++) {
                        int i14 = (int) d10[i13];
                        int i15 = (int) d11[i13];
                        if (i13 < d10.length - 1 && i14 + i15 != d10[i13 + 1]) {
                            this.f5279k = false;
                        }
                        int i16 = i14 - i11;
                        if (i16 < 0) {
                            Log.d("ExifInterface", "Invalid strip offset value");
                            return;
                        }
                        long j12 = i16;
                        if (bVar.skip(j12) != j12) {
                            Log.d("ExifInterface", "Failed to skip " + i16 + " bytes.");
                            return;
                        }
                        int i17 = i11 + i16;
                        byte[] bArr2 = new byte[i15];
                        if (bVar.read(bArr2) != i15) {
                            Log.d("ExifInterface", "Failed to read " + i15 + " bytes.");
                            return;
                        }
                        i11 = i17 + i15;
                        System.arraycopy(bArr2, 0, bArr, i12, i15);
                        i12 += i15;
                    }
                    this.f5282n = bArr;
                    if (this.f5279k) {
                        this.f5280l = (int) d10[0];
                        this.f5281m = i10;
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00e4 A[Catch: all -> 0x010c, Exception -> 0x010e, TryCatch #20 {Exception -> 0x010e, all -> 0x010c, blocks: (B:62:0x00e0, B:64:0x00e4, B:66:0x00fa, B:65:0x00f3), top: B:122:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f3 A[Catch: all -> 0x010c, Exception -> 0x010e, TryCatch #20 {Exception -> 0x010e, all -> 0x010c, blocks: (B:62:0x00e0, B:64:0x00e4, B:66:0x00fa, B:65:0x00f3), top: B:122:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void W() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.W():void");
    }

    public void a0(double d10) {
        String str;
        if (d10 >= 0.0d) {
            str = "0";
        } else {
            str = "1";
        }
        b0("GPSAltitude", new f(Math.abs(d10)).toString());
        b0("GPSAltitudeRef", str);
    }

    public void b0(String str, String str2) {
        e eVar;
        int i10;
        int i11;
        String str3;
        Matcher matcher;
        String str4 = str;
        String str5 = str2;
        if (str4 != null) {
            if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && str5 != null) {
                boolean find = f5262u0.matcher(str5).find();
                boolean find2 = f5264v0.matcher(str5).find();
                if (str2.length() == 19 && (find || find2)) {
                    if (find2) {
                        str5 = str5.replaceAll(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, ":");
                    }
                } else {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                    return;
                }
            }
            if ("ISOSpeedRatings".equals(str4)) {
                if (f5263v) {
                    Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str4 = "PhotographicSensitivity";
            }
            int i12 = 2;
            int i13 = 1;
            if (str5 != null && f5255n0.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    if (!f5261t0.matcher(str5).find()) {
                        Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                        return;
                    }
                    str5 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    try {
                        str5 = new f(Double.parseDouble(str5)).toString();
                    } catch (NumberFormatException unused) {
                        Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                        return;
                    }
                }
            }
            int i14 = 0;
            int i15 = 0;
            while (i15 < f5251j0.length) {
                if ((i15 != 4 || this.f5277i) && (eVar = f5254m0[i15].get(str4)) != null) {
                    if (str5 == null) {
                        this.f5274f[i15].remove(str4);
                    } else {
                        Pair<Integer, Integer> x10 = x(str5);
                        int i16 = -1;
                        if (eVar.f5307c != ((Integer) x10.first).intValue() && eVar.f5307c != ((Integer) x10.second).intValue()) {
                            int i17 = eVar.f5308d;
                            if (i17 != -1 && (i17 == ((Integer) x10.first).intValue() || eVar.f5308d == ((Integer) x10.second).intValue())) {
                                i10 = eVar.f5308d;
                            } else {
                                int i18 = eVar.f5307c;
                                if (i18 != i13 && i18 != 7 && i18 != i12) {
                                    if (f5263v) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("Given tag (");
                                        sb2.append(str4);
                                        sb2.append(") value didn't match with one of expected formats: ");
                                        String[] strArr = W;
                                        sb2.append(strArr[eVar.f5307c]);
                                        String str6 = "";
                                        if (eVar.f5308d == -1) {
                                            str3 = "";
                                        } else {
                                            str3 = ", " + strArr[eVar.f5308d];
                                        }
                                        sb2.append(str3);
                                        sb2.append(" (guess: ");
                                        sb2.append(strArr[((Integer) x10.first).intValue()]);
                                        if (((Integer) x10.second).intValue() != -1) {
                                            str6 = ", " + strArr[((Integer) x10.second).intValue()];
                                        }
                                        sb2.append(str6);
                                        sb2.append(")");
                                        Log.d("ExifInterface", sb2.toString());
                                    }
                                } else {
                                    i10 = i18;
                                }
                            }
                        } else {
                            i10 = eVar.f5307c;
                        }
                        switch (i10) {
                            case 1:
                                i11 = i13;
                                this.f5274f[i15].put(str4, d.a(str5));
                                break;
                            case 2:
                            case 7:
                                i11 = i13;
                                this.f5274f[i15].put(str4, d.e(str5));
                                break;
                            case 3:
                                i11 = i13;
                                String[] split = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                int[] iArr = new int[split.length];
                                for (int i19 = 0; i19 < split.length; i19++) {
                                    iArr[i19] = Integer.parseInt(split[i19]);
                                }
                                this.f5274f[i15].put(str4, d.k(iArr, this.f5276h));
                                break;
                            case 4:
                                i11 = i13;
                                String[] split2 = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                long[] jArr = new long[split2.length];
                                for (int i20 = 0; i20 < split2.length; i20++) {
                                    jArr[i20] = Long.parseLong(split2[i20]);
                                }
                                this.f5274f[i15].put(str4, d.g(jArr, this.f5276h));
                                break;
                            case 5:
                                String[] split3 = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                f[] fVarArr = new f[split3.length];
                                int i21 = 0;
                                while (i21 < split3.length) {
                                    String[] split4 = split3[i21].split("/", i16);
                                    fVarArr[i21] = new f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                    i21++;
                                    i16 = -1;
                                }
                                i11 = 1;
                                this.f5274f[i15].put(str4, d.i(fVarArr, this.f5276h));
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                i11 = i13;
                                if (f5263v) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i10);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                String[] split5 = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                int[] iArr2 = new int[split5.length];
                                for (int i22 = 0; i22 < split5.length; i22++) {
                                    iArr2[i22] = Integer.parseInt(split5[i22]);
                                }
                                this.f5274f[i15].put(str4, d.c(iArr2, this.f5276h));
                                i11 = 1;
                                break;
                            case 10:
                                String[] split6 = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                f[] fVarArr2 = new f[split6.length];
                                int i23 = i14;
                                while (i23 < split6.length) {
                                    String[] split7 = split6[i23].split("/", -1);
                                    fVarArr2[i23] = new f((long) Double.parseDouble(split7[i14]), (long) Double.parseDouble(split7[i13]));
                                    i23++;
                                    split6 = split6;
                                    i14 = 0;
                                    i13 = 1;
                                }
                                this.f5274f[i15].put(str4, d.d(fVarArr2, this.f5276h));
                                i11 = 1;
                                break;
                            case 12:
                                String[] split8 = str5.split(SchemaConstants.SEPARATOR_COMMA, -1);
                                double[] dArr = new double[split8.length];
                                for (int i24 = i14; i24 < split8.length; i24++) {
                                    dArr[i24] = Double.parseDouble(split8[i24]);
                                }
                                this.f5274f[i15].put(str4, d.b(dArr, this.f5276h));
                                break;
                        }
                        i15++;
                        i13 = i11;
                        i12 = 2;
                        i14 = 0;
                    }
                }
                i11 = i13;
                i15++;
                i13 = i11;
                i12 = 2;
                i14 = 0;
            }
            return;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public void c0(Location location) {
        if (location == null) {
            return;
        }
        b0("GPSProcessingMethod", location.getProvider());
        d0(location.getLatitude(), location.getLongitude());
        a0(location.getAltitude());
        b0("GPSSpeedRef", "K");
        b0("GPSSpeed", new f((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1L))) / 1000.0f).toString());
        String[] split = U.format(new Date(location.getTime())).split("\\s+", -1);
        b0("GPSDateStamp", split[0]);
        b0("GPSTimeStamp", split[1]);
    }

    public void d0(double d10, double d11) {
        String str;
        String str2;
        if (d10 >= -90.0d && d10 <= 90.0d && !Double.isNaN(d10)) {
            if (d11 >= -180.0d && d11 <= 180.0d && !Double.isNaN(d11)) {
                if (d10 >= 0.0d) {
                    str = "N";
                } else {
                    str = "S";
                }
                b0("GPSLatitudeRef", str);
                b0("GPSLatitude", b(Math.abs(d10)));
                if (d11 >= 0.0d) {
                    str2 = "E";
                } else {
                    str2 = "W";
                }
                b0("GPSLongitudeRef", str2);
                b0("GPSLongitude", b(Math.abs(d11)));
                return;
            }
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
    }

    public double f(double d10) {
        double h10 = h("GPSAltitude", -1.0d);
        int i10 = -1;
        int i11 = i("GPSAltitudeRef", -1);
        if (h10 >= 0.0d && i11 >= 0) {
            if (i11 != 1) {
                i10 = 1;
            }
            return h10 * i10;
        }
        return d10;
    }

    public String g(String str) {
        if (str != null) {
            d j10 = j(str);
            if (j10 != null) {
                if (!f5255n0.contains(str)) {
                    return j10.n(this.f5276h);
                }
                if (str.equals("GPSTimeStamp")) {
                    int i10 = j10.f5301a;
                    if (i10 != 5 && i10 != 10) {
                        Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + j10.f5301a);
                        return null;
                    }
                    f[] fVarArr = (f[]) j10.o(this.f5276h);
                    if (fVarArr != null && fVarArr.length == 3) {
                        f fVar = fVarArr[0];
                        f fVar2 = fVarArr[1];
                        f fVar3 = fVarArr[2];
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) fVar.f5309a) / ((float) fVar.f5310b))), Integer.valueOf((int) (((float) fVar2.f5309a) / ((float) fVar2.f5310b))), Integer.valueOf((int) (((float) fVar3.f5309a) / ((float) fVar3.f5310b))));
                    }
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                try {
                    return Double.toString(j10.l(this.f5276h));
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public double h(String str, double d10) {
        if (str != null) {
            d j10 = j(str);
            if (j10 == null) {
                return d10;
            }
            try {
                return j10.l(this.f5276h);
            } catch (NumberFormatException unused) {
                return d10;
            }
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public int i(String str, int i10) {
        if (str != null) {
            d j10 = j(str);
            if (j10 == null) {
                return i10;
            }
            try {
                return j10.m(this.f5276h);
            } catch (NumberFormatException unused) {
                return i10;
            }
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public double[] m() {
        String g10 = g("GPSLatitude");
        String g11 = g("GPSLatitudeRef");
        String g12 = g("GPSLongitude");
        String g13 = g("GPSLongitudeRef");
        if (g10 != null && g11 != null && g12 != null && g13 != null) {
            try {
                return new double[]{c(g10, g11), c(g12, g13)};
            } catch (IllegalArgumentException unused) {
                Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", g10, g11, g12, g13));
                return null;
            }
        }
        return null;
    }

    public byte[] u() {
        int i10 = this.f5283o;
        if (i10 != 6 && i10 != 7) {
            return null;
        }
        return v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: Exception -> 0x0088, all -> 0x00a7, TRY_ENTER, TryCatch #3 {all -> 0x00a7, blocks: (B:27:0x004f, B:30:0x0065, B:32:0x0071, B:37:0x007c, B:38:0x0081, B:39:0x0082, B:40:0x0087, B:51:0x0099), top: B:62:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082 A[Catch: Exception -> 0x0088, all -> 0x00a7, TryCatch #3 {all -> 0x00a7, blocks: (B:27:0x004f, B:30:0x0065, B:32:0x0071, B:37:0x007c, B:38:0x0081, B:39:0x0082, B:40:0x0087, B:51:0x0099), top: B:62:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] v() {
        /*
            r9 = this;
            java.lang.String r0 = "ExifInterface"
            boolean r1 = r9.f5277i
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            byte[] r1 = r9.f5282n
            if (r1 == 0) goto Ld
            return r1
        Ld:
            android.content.res.AssetManager$AssetInputStream r1 = r9.f5271c     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            if (r1 == 0) goto L2e
            boolean r3 = r1.markSupported()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            if (r3 == 0) goto L1c
            r1.reset()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
        L1a:
            r3 = r2
            goto L4f
        L1c:
            java.lang.String r3 = "Cannot read thumbnail from inputstream without mark/reset support"
            android.util.Log.d(r0, r3)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            androidx.exifinterface.media.b.c(r1)
            return r2
        L25:
            r0 = move-exception
            r3 = r2
            goto La8
        L29:
            r3 = move-exception
            r4 = r3
            r3 = r2
            goto L99
        L2e:
            java.lang.String r1 = r9.f5269a     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            if (r1 == 0) goto L3a
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            java.lang.String r3 = r9.f5269a     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            goto L1a
        L3a:
            java.io.FileDescriptor r1 = r9.f5270b     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            java.io.FileDescriptor r1 = androidx.exifinterface.media.b.a.b(r1)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            int r3 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            r4 = 0
            androidx.exifinterface.media.b.a.c(r1, r4, r3)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            r8 = r3
            r3 = r1
            r1 = r8
        L4f:
            int r4 = r9.f5280l     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r5 = r9.f5284p     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r4 = r4 + r5
            long r4 = (long) r4     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            long r4 = r1.skip(r4)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r6 = r9.f5280l     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r7 = r9.f5284p     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r6 = r6 + r7
            long r6 = (long) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            java.lang.String r5 = "Corrupted image"
            if (r4 != 0) goto L82
            int r4 = r9.f5281m     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            byte[] r4 = new byte[r4]     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r6 = r1.read(r4)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            int r7 = r9.f5281m     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            if (r6 != r7) goto L7c
            r9.f5282n = r4     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            androidx.exifinterface.media.b.c(r1)
            if (r3 == 0) goto L7b
            androidx.exifinterface.media.b.b(r3)
        L7b:
            return r4
        L7c:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            r4.<init>(r5)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            throw r4     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
        L82:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            r4.<init>(r5)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
            throw r4     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> La7
        L88:
            r4 = move-exception
            goto L99
        L8a:
            r0 = move-exception
            r3 = r1
            goto La9
        L8d:
            r3 = move-exception
            r4 = r3
            r3 = r1
            r1 = r2
            goto L99
        L92:
            r0 = move-exception
            r3 = r2
            goto La9
        L95:
            r3 = move-exception
            r1 = r2
            r4 = r3
            r3 = r1
        L99:
            java.lang.String r5 = "Encountered exception while getting thumbnail"
            android.util.Log.d(r0, r5, r4)     // Catch: java.lang.Throwable -> La7
            androidx.exifinterface.media.b.c(r1)
            if (r3 == 0) goto La6
            androidx.exifinterface.media.b.b(r3)
        La6:
            return r2
        La7:
            r0 = move-exception
        La8:
            r2 = r1
        La9:
            androidx.exifinterface.media.b.c(r2)
            if (r3 == 0) goto Lb1
            androidx.exifinterface.media.b.b(r3)
        Lb1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.v():byte[]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class g extends b {
        g(byte[] bArr) {
            super(bArr);
            this.f5295a.mark(Integer.MAX_VALUE);
        }

        public void k(long j10) {
            int i10 = this.f5297c;
            if (i10 > j10) {
                this.f5297c = 0;
                this.f5295a.reset();
            } else {
                j10 -= i10;
            }
            f((int) j10);
        }

        g(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f5295a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f5305a;

        /* renamed from: b  reason: collision with root package name */
        public final String f5306b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5307c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5308d;

        e(String str, int i10, int i11) {
            this.f5306b = str;
            this.f5305a = i10;
            this.f5307c = i11;
            this.f5308d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f5307c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f5308d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            if ((i12 == 12 || i11 == 12) && i10 == 11) {
                return true;
            }
            return false;
        }

        e(String str, int i10, int i11, int i12) {
            this.f5306b = str;
            this.f5305a = i10;
            this.f5307c = i11;
            this.f5308d = i12;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    public a(InputStream inputStream, int i10) {
        e[][] eVarArr = f5251j0;
        this.f5274f = new HashMap[eVarArr.length];
        this.f5275g = new HashSet(eVarArr.length);
        this.f5276h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f5269a = null;
            if (i10 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f5258q0.length);
                if (!B(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f5273e = true;
                this.f5271c = null;
                this.f5270b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f5271c = (AssetManager.AssetInputStream) inputStream;
                this.f5270b = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (I(fileInputStream.getFD())) {
                        this.f5271c = null;
                        this.f5270b = fileInputStream.getFD();
                    }
                }
                this.f5271c = null;
                this.f5270b = null;
            }
            N(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExifInterface.java */
    /* renamed from: androidx.exifinterface.media.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0070a extends MediaDataSource {

        /* renamed from: a  reason: collision with root package name */
        long f5290a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f5291b;

        C0070a(g gVar) {
            this.f5291b = gVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f5290a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + this.f5291b.available()) {
                        return -1;
                    }
                    this.f5291b.k(j10);
                    this.f5290a = j10;
                }
                if (i11 > this.f5291b.available()) {
                    i11 = this.f5291b.available();
                }
                int read = this.f5291b.read(bArr, i10, i11);
                if (read >= 0) {
                    this.f5290a += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f5290a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
