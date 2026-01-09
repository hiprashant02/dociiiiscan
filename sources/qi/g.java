package qi;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import com.yubico.yubikit.core.Transport;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: UsbSmartCardConnection.java */
/* loaded from: classes5.dex */
public class g extends h implements vi.d {

    /* renamed from: c  reason: collision with root package name */
    private final UsbDeviceConnection f51110c;

    /* renamed from: d  reason: collision with root package name */
    private final UsbEndpoint f51111d;

    /* renamed from: e  reason: collision with root package name */
    private final UsbEndpoint f51112e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f51113f;

    /* renamed from: g  reason: collision with root package name */
    private byte f51114g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(UsbDeviceConnection usbDeviceConnection, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        super(usbDeviceConnection, usbInterface);
        this.f51114g = (byte) 0;
        this.f51110c = usbDeviceConnection;
        this.f51112e = usbEndpoint;
        this.f51111d = usbEndpoint2;
        this.f51113f = b((byte) 98, new byte[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006c, code lost:
        r11 = new java.io.ByteArrayOutputStream();
        r0 = r10.f51112e.getMaxPacketSize();
        r1 = new byte[r0];
        r2 = false;
        r5 = false;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007c, code lost:
        r6 = r10.f51110c.bulkTransfer(r10.f51112e, r1, r0, 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0086, code lost:
        if (r6 <= 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
        si.a.a(r6 + " bytes received: " + wi.e.b(r1, 0, r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a3, code lost:
        if (r2 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a5, code lost:
        r11.write(r1, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a9, code lost:
        r4 = new qi.g.b(r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b6, code lost:
        if ((r4.f51120e & Byte.MIN_VALUE) != (-128)) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b8, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ba, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c3, code lost:
        if (r4.i((byte) (r10.f51114g - 1)) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c5, code lost:
        r11.write(r1, 0, r6);
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ce, code lost:
        if (r4.f51121f == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
        if (r5 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d3, code lost:
        si.a.a(java.lang.String.format(java.util.Locale.ROOT, "Invalid response from card reader bStatus=0x%02X and bError=0x%02X", java.lang.Byte.valueOf(r4.f51120e), java.lang.Byte.valueOf(r4.f51121f)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00fc, code lost:
        throw new java.io.IOException("Invalid response from card reader");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fd, code lost:
        if (r6 < 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ff, code lost:
        if (r6 <= 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0101, code lost:
        if (r6 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0103, code lost:
        if (r5 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0105, code lost:
        r11 = r11.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0109, code lost:
        if (r4 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0110, code lost:
        if (r11.length < r4.h()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x012d, code lost:
        return java.util.Arrays.copyOfRange(r11, r4.h(), r4.h() + java.lang.Math.min(r11.length - r4.h(), r4.f51117b));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0135, code lost:
        throw new java.io.IOException("Response is invalid");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x013d, code lost:
        throw new java.io.IOException("Failed to read response");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] b(byte r11, byte[] r12) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qi.g.b(byte, byte[]):byte[]");
    }

    @Override // vi.d
    public byte[] D0(byte[] bArr) {
        return b((byte) 111, bArr);
    }

    @Override // vi.d
    public Transport F() {
        return Transport.USB;
    }

    @Override // qi.h, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // vi.d
    public boolean j1() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UsbSmartCardConnection.java */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: h  reason: collision with root package name */
        private static final byte[] f51115h = {0, 0, 0};

        /* renamed from: a  reason: collision with root package name */
        private byte f51116a;

        /* renamed from: b  reason: collision with root package name */
        private int f51117b;

        /* renamed from: c  reason: collision with root package name */
        private byte f51118c;

        /* renamed from: d  reason: collision with root package name */
        private byte f51119d;

        /* renamed from: e  reason: collision with root package name */
        private byte f51120e;

        /* renamed from: f  reason: collision with root package name */
        private byte f51121f;

        /* renamed from: g  reason: collision with root package name */
        private byte f51122g;

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] g() {
            return ByteBuffer.allocate(10).order(ByteOrder.LITTLE_ENDIAN).put(this.f51116a).putInt(this.f51117b).put(this.f51118c).put(this.f51119d).put(f51115h).array();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h() {
            return 10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i(byte b10) {
            if (this.f51116a != Byte.MIN_VALUE || this.f51118c != 0 || this.f51119d != b10 || this.f51120e != 0) {
                return false;
            }
            return true;
        }

        private b(byte[] bArr) {
            if (bArr.length > 10) {
                ByteBuffer order = ByteBuffer.wrap(bArr, 0, 10).order(ByteOrder.LITTLE_ENDIAN);
                this.f51116a = order.get();
                this.f51117b = order.getInt();
                this.f51118c = order.get();
                this.f51119d = order.get();
                this.f51120e = order.get();
                this.f51121f = order.get();
                this.f51122g = order.get();
            }
        }

        private b(byte b10, int i10, byte b11) {
            this.f51116a = b10;
            this.f51117b = i10;
            this.f51118c = (byte) 0;
            this.f51119d = b11;
        }
    }
}
