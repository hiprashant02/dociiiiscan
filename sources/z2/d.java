package z2;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
/* compiled from: GifHeaderParser.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f55671b;

    /* renamed from: c  reason: collision with root package name */
    private c f55672c;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f55670a = new byte[256];

    /* renamed from: d  reason: collision with root package name */
    private int f55673d = 0;

    private boolean b() {
        if (this.f55672c.f55658b != 0) {
            return true;
        }
        return false;
    }

    private int d() {
        try {
            return this.f55671b.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } catch (Exception unused) {
            this.f55672c.f55658b = 1;
            return 0;
        }
    }

    private void e() {
        boolean z10;
        this.f55672c.f55660d.f55646a = n();
        this.f55672c.f55660d.f55647b = n();
        this.f55672c.f55660d.f55648c = n();
        this.f55672c.f55660d.f55649d = n();
        int d10 = d();
        boolean z11 = false;
        if ((d10 & 128) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int pow = (int) Math.pow(2.0d, (d10 & 7) + 1);
        b bVar = this.f55672c.f55660d;
        if ((d10 & 64) != 0) {
            z11 = true;
        }
        bVar.f55650e = z11;
        if (z10) {
            bVar.f55656k = g(pow);
        } else {
            bVar.f55656k = null;
        }
        this.f55672c.f55660d.f55655j = this.f55671b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f55672c;
        cVar.f55659c++;
        cVar.f55661e.add(cVar.f55660d);
    }

    private void f() {
        int d10 = d();
        this.f55673d = d10;
        if (d10 > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                try {
                    i11 = this.f55673d;
                    if (i10 < i11) {
                        i11 -= i10;
                        this.f55671b.get(this.f55670a, i10, i11);
                        i10 += i11;
                    } else {
                        return;
                    }
                } catch (Exception e10) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f55673d, e10);
                    }
                    this.f55672c.f55658b = 1;
                    return;
                }
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f55671b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i11 + 1;
                iArr[i11] = ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | (-16777216) | ((bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                i12 = i15;
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f55672c.f55658b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f55672c.f55659c <= i10) {
            int d10 = d();
            if (d10 != 33) {
                if (d10 != 44) {
                    if (d10 != 59) {
                        this.f55672c.f55658b = 1;
                    } else {
                        z10 = true;
                    }
                } else {
                    c cVar = this.f55672c;
                    if (cVar.f55660d == null) {
                        cVar.f55660d = new b();
                    }
                    e();
                }
            } else {
                int d11 = d();
                if (d11 != 1) {
                    if (d11 != 249) {
                        if (d11 != 254) {
                            if (d11 != 255) {
                                q();
                            } else {
                                f();
                                StringBuilder sb2 = new StringBuilder();
                                for (int i11 = 0; i11 < 11; i11++) {
                                    sb2.append((char) this.f55670a[i11]);
                                }
                                if (sb2.toString().equals("NETSCAPE2.0")) {
                                    m();
                                } else {
                                    q();
                                }
                            }
                        } else {
                            q();
                        }
                    } else {
                        this.f55672c.f55660d = new b();
                        j();
                    }
                } else {
                    q();
                }
            }
        }
    }

    private void j() {
        d();
        int d10 = d();
        b bVar = this.f55672c.f55660d;
        int i10 = (d10 & 28) >> 2;
        bVar.f55652g = i10;
        boolean z10 = true;
        if (i10 == 0) {
            bVar.f55652g = 1;
        }
        if ((d10 & 1) == 0) {
            z10 = false;
        }
        bVar.f55651f = z10;
        int n10 = n();
        if (n10 < 2) {
            n10 = 10;
        }
        b bVar2 = this.f55672c.f55660d;
        bVar2.f55654i = n10 * 10;
        bVar2.f55653h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f55672c.f55658b = 1;
            return;
        }
        l();
        if (this.f55672c.f55664h && !b()) {
            c cVar = this.f55672c;
            cVar.f55657a = g(cVar.f55665i);
            c cVar2 = this.f55672c;
            cVar2.f55668l = cVar2.f55657a[cVar2.f55666j];
        }
    }

    private void l() {
        boolean z10;
        this.f55672c.f55662f = n();
        this.f55672c.f55663g = n();
        int d10 = d();
        c cVar = this.f55672c;
        if ((d10 & 128) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        cVar.f55664h = z10;
        cVar.f55665i = (int) Math.pow(2.0d, (d10 & 7) + 1);
        this.f55672c.f55666j = d();
        this.f55672c.f55667k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f55670a;
            if (bArr[0] == 1) {
                this.f55672c.f55669m = ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            if (this.f55673d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f55671b.getShort();
    }

    private void o() {
        this.f55671b = null;
        Arrays.fill(this.f55670a, (byte) 0);
        this.f55672c = new c();
        this.f55673d = 0;
    }

    private void q() {
        int d10;
        do {
            d10 = d();
            this.f55671b.position(Math.min(this.f55671b.position() + d10, this.f55671b.limit()));
        } while (d10 > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f55671b = null;
        this.f55672c = null;
    }

    public c c() {
        if (this.f55671b != null) {
            if (b()) {
                return this.f55672c;
            }
            k();
            if (!b()) {
                h();
                c cVar = this.f55672c;
                if (cVar.f55659c < 0) {
                    cVar.f55658b = 1;
                }
            }
            return this.f55672c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f55671b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f55671b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
