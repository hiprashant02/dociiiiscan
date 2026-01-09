package vi;

import com.yubico.yubikit.core.Transport;
import com.yubico.yubikit.core.application.ApplicationNotAvailableException;
import com.yubico.yubikit.core.smartcard.ApduException;
import com.yubico.yubikit.core.smartcard.ApduFormat;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: SmartCardProtocol.java */
/* loaded from: classes5.dex */
public class e implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final byte f53928a;

    /* renamed from: b  reason: collision with root package name */
    private final d f53929b;

    /* renamed from: c  reason: collision with root package name */
    private ApduFormat f53930c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f53931d;

    /* renamed from: e  reason: collision with root package name */
    private long f53932e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SmartCardProtocol.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f53933a;

        static {
            int[] iArr = new int[ApduFormat.values().length];
            f53933a = iArr;
            try {
                iArr[ApduFormat.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53933a[ApduFormat.EXTENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public e(d dVar) {
        this(dVar, (byte) -64);
    }

    private static byte[] c(byte b10, byte b11, byte b12, byte b13, byte[] bArr) {
        return ByteBuffer.allocate(bArr.length + 7).put(b10).put(b11).put(b12).put(b13).put((byte) 0).putShort((short) bArr.length).put(bArr).array();
    }

    private static byte[] d(byte b10, byte b11, byte b12, byte b13, byte[] bArr, int i10, int i11) {
        if (i11 <= 255) {
            return ByteBuffer.allocate(i11 + 5).put(b10).put(b11).put(b12).put(b13).put((byte) i11).put(bArr, i10, i11).array();
        }
        throw new IllegalArgumentException("Length must be no greater than 255");
    }

    public void b(si.b bVar) {
        if (this.f53929b.F() == Transport.USB && bVar.e(4, 2, 0) && bVar.f(4, 2, 7)) {
            q(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f53929b.close();
    }

    public byte[] f(byte[] bArr) {
        try {
            return k(new vi.a(0, -92, 4, 0, bArr));
        } catch (ApduException e10) {
            if (e10.a() != 27266 && e10.a() != 27904) {
                throw new IOException("Unexpected SW", e10);
            }
            throw new ApplicationNotAvailableException("The application couldn't be selected", e10);
        }
    }

    public byte[] k(vi.a aVar) {
        byte[] bArr;
        b bVar;
        if (this.f53931d && this.f53932e > 0 && System.currentTimeMillis() - this.f53932e < 2000) {
            this.f53929b.D0(new byte[5]);
            this.f53932e = 0L;
        }
        byte[] b10 = aVar.b();
        int i10 = a.f53933a[this.f53930c.ordinal()];
        char c10 = 2;
        char c11 = 1;
        if (i10 != 1) {
            if (i10 == 2) {
                bVar = new b(this.f53929b.D0(c(aVar.a(), aVar.c(), aVar.d(), aVar.e(), b10)));
                bArr = new byte[]{0, this.f53928a, 0, 0, 0, 0, 0};
            } else {
                throw new IllegalStateException("Invalid APDU format");
            }
        } else {
            int i11 = 0;
            while (b10.length - i11 > 255) {
                char c12 = c11;
                char c13 = c10;
                b bVar2 = new b(this.f53929b.D0(d((byte) (aVar.a() | 16), aVar.c(), aVar.d(), aVar.e(), b10, i11, LoaderCallbackInterface.INIT_FAILED)));
                if (bVar2.b() == -28672) {
                    i11 += LoaderCallbackInterface.INIT_FAILED;
                    c11 = c12;
                    c10 = c13;
                } else {
                    throw new ApduException(bVar2.b());
                }
            }
            b bVar3 = new b(this.f53929b.D0(d(aVar.a(), aVar.c(), aVar.d(), aVar.e(), b10, i11, b10.length - i11)));
            bArr = new byte[5];
            bArr[0] = 0;
            bArr[c11] = this.f53928a;
            bArr[c10] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            bVar = bVar3;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while ((bVar.b() >> 8) == 97) {
            byteArrayOutputStream.write(bVar.a());
            bVar = new b(this.f53929b.D0(bArr));
        }
        if (bVar.b() == -28672) {
            byteArrayOutputStream.write(bVar.a());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (this.f53931d && byteArray.length > 54) {
                this.f53932e = System.currentTimeMillis();
            } else {
                this.f53932e = 0L;
            }
            return byteArray;
        }
        throw new ApduException(bVar.b());
    }

    public void n(ApduFormat apduFormat) {
        this.f53930c = apduFormat;
    }

    public void q(boolean z10) {
        this.f53931d = z10;
    }

    public e(d dVar, byte b10) {
        this.f53930c = ApduFormat.SHORT;
        this.f53931d = false;
        this.f53932e = 0L;
        this.f53929b = dVar;
        this.f53928a = b10;
    }
}
