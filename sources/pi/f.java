package pi;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import com.yubico.yubikit.core.UsbPid;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
/* compiled from: UsbYubiKeyDevice.java */
/* loaded from: classes5.dex */
public class f implements si.d, Closeable {

    /* renamed from: h */
    private static final wi.a<wi.d<ui.a, IOException>> f50306h = new e();

    /* renamed from: b */
    private final qi.b f50308b;

    /* renamed from: c */
    private final UsbManager f50309c;

    /* renamed from: d */
    private final UsbDevice f50310d;

    /* renamed from: e */
    private final UsbPid f50311e;

    /* renamed from: a */
    private final ExecutorService f50307a = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    private b f50312f = null;

    /* renamed from: g */
    private Runnable f50313g = null;

    /* compiled from: UsbYubiKeyDevice.java */
    /* loaded from: classes5.dex */
    public class b implements Closeable {

        /* renamed from: a */
        private final LinkedBlockingQueue<wi.a<wi.d<ui.a, IOException>>> f50314a;

        public /* synthetic */ void d(wi.a aVar) {
            wi.a<wi.d<ui.a, IOException>> take;
            try {
                ui.a aVar2 = (ui.a) f.this.f50308b.b(ui.a.class);
                while (true) {
                    try {
                        take = this.f50314a.take();
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    if (take == f.f50306h) {
                        si.a.a("Closing CachedOtpConnection");
                        break;
                    }
                    try {
                        take.invoke(wi.d.d(aVar2));
                    } catch (Exception e11) {
                        si.a.b("OtpConnection callback threw an exception", e11);
                    }
                }
                if (aVar2 != null) {
                    aVar2.close();
                }
            } catch (IOException e12) {
                aVar.invoke(wi.d.a(e12));
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f50314a.offer(f.f50306h);
        }

        private b(wi.a<wi.d<ui.a, IOException>> aVar) {
            f.this = r3;
            LinkedBlockingQueue<wi.a<wi.d<ui.a, IOException>>> linkedBlockingQueue = new LinkedBlockingQueue<>();
            this.f50314a = linkedBlockingQueue;
            si.a.a("Creating new CachedOtpConnection");
            linkedBlockingQueue.offer(aVar);
            r3.f50307a.submit(new g(this, aVar));
        }
    }

    public f(UsbManager usbManager, UsbDevice usbDevice) {
        if (usbDevice.getVendorId() == 4176) {
            this.f50311e = UsbPid.fromValue(usbDevice.getProductId());
            this.f50308b = new qi.b(usbManager, usbDevice);
            this.f50310d = usbDevice;
            this.f50309c = usbManager;
            return;
        }
        throw new IllegalArgumentException("Invalid vendor id");
    }

    public /* synthetic */ void s(Class cls, wi.a aVar) {
        try {
            si.c b10 = this.f50308b.b(cls);
            aVar.invoke(wi.d.d(b10));
            if (b10 != null) {
                b10.close();
            }
        } catch (IOException e10) {
            aVar.invoke(wi.d.a(e10));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        si.a.a("Closing YubiKey device");
        b bVar = this.f50312f;
        if (bVar != null) {
            bVar.close();
            this.f50312f = null;
        }
        Runnable runnable = this.f50313g;
        if (runnable != null) {
            this.f50307a.submit(runnable);
        }
        this.f50307a.shutdown();
    }

    public boolean q() {
        return this.f50309c.hasPermission(this.f50310d);
    }

    public <T extends si.c> void u(Class<T> cls, wi.a<wi.d<T, IOException>> aVar) {
        if (q()) {
            if (w(cls)) {
                if (ui.a.class.isAssignableFrom(cls)) {
                    c cVar = new c(aVar);
                    b bVar = this.f50312f;
                    if (bVar == null) {
                        this.f50312f = new b(cVar);
                        return;
                    } else {
                        bVar.f50314a.offer(cVar);
                        return;
                    }
                }
                b bVar2 = this.f50312f;
                if (bVar2 != null) {
                    bVar2.close();
                    this.f50312f = null;
                }
                this.f50307a.submit(new d(this, cls, aVar));
                return;
            }
            throw new IllegalStateException("Unsupported connection type");
        }
        throw new IllegalStateException("Device access not permitted");
    }

    public void v(Runnable runnable) {
        if (this.f50307a.isTerminated()) {
            runnable.run();
        } else {
            this.f50313g = runnable;
        }
    }

    public boolean w(Class<? extends si.c> cls) {
        return this.f50308b.e(cls);
    }

    public static /* synthetic */ void t(wi.d dVar) {
    }
}
