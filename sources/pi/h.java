package pi;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import java.util.HashMap;
import java.util.Map;
import pi.b;
/* compiled from: UsbYubiKeyManager.java */
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a */
    private final Context f50318a;

    /* renamed from: b */
    private final UsbManager f50319b;

    /* renamed from: c */
    private b f50320c = null;

    /* compiled from: UsbYubiKeyManager.java */
    /* loaded from: classes5.dex */
    public class b implements b.e {

        /* renamed from: a */
        private final wi.a<? super f> f50321a;

        /* renamed from: b */
        private final pi.a f50322b;

        /* renamed from: c */
        private final Map<UsbDevice, f> f50323c;

        public /* synthetic */ void d(f fVar, UsbDevice usbDevice, boolean z10) {
            si.a.a("permission result " + z10);
            if (z10) {
                synchronized (h.this) {
                    if (h.this.f50320c == this) {
                        this.f50321a.invoke(fVar);
                    }
                }
            }
        }

        @Override // pi.b.e
        public void a(UsbDevice usbDevice) {
            try {
                f fVar = new f(h.this.f50319b, usbDevice);
                this.f50323c.put(usbDevice, fVar);
                if (this.f50322b.b() && !fVar.q()) {
                    si.a.a("request permission");
                    pi.b.l(h.this.f50318a, usbDevice, new i(this, fVar));
                } else {
                    this.f50321a.invoke(fVar);
                }
            } catch (IllegalArgumentException unused) {
                si.a.a("Attached usbDevice(vid=" + usbDevice.getVendorId() + ",pid=" + usbDevice.getProductId() + ") is not recognized as a valid YubiKey");
            }
        }

        @Override // pi.b.e
        public void b(UsbDevice usbDevice) {
            f remove = this.f50323c.remove(usbDevice);
            if (remove != null) {
                remove.close();
            }
        }

        private b(pi.a aVar, wi.a<? super f> aVar2) {
            h.this = r1;
            this.f50323c = new HashMap();
            this.f50322b = aVar;
            this.f50321a = aVar2;
        }
    }

    static {
        qi.b.d(qi.g.class, new qi.e());
        qi.b.d(qi.f.class, new qi.d());
    }

    public h(Context context) {
        this.f50318a = context;
        this.f50319b = (UsbManager) context.getSystemService("usb");
    }

    public synchronized void d() {
        b bVar = this.f50320c;
        if (bVar != null) {
            pi.b.m(this.f50318a, bVar);
            this.f50320c = null;
        }
    }

    public synchronized void e(pi.a aVar, wi.a<? super f> aVar2) {
        d();
        b bVar = new b(aVar, aVar2);
        this.f50320c = bVar;
        pi.b.i(this.f50318a, bVar);
    }
}
