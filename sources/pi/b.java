package pi;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.ironsource.b9;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UsbDeviceManager.java */
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: f  reason: collision with root package name */
    private static b f50294f;

    /* renamed from: a  reason: collision with root package name */
    private final C0665b f50295a = new C0665b();

    /* renamed from: b  reason: collision with root package name */
    private final c f50296b = new c();

    /* renamed from: c  reason: collision with root package name */
    private final Set<e> f50297c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private final WeakHashMap<UsbDevice, Set<d>> f50298d = new WeakHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final Set<UsbDevice> f50299e = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UsbDeviceManager.java */
    /* renamed from: pi.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0665b extends BroadcastReceiver {
        private C0665b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra(b9.h.G);
            if (usbDevice != null && usbDevice.getVendorId() == 4176) {
                if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
                    b.this.f(usbDevice);
                } else if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                    b.this.g(context, usbDevice);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UsbDeviceManager.java */
    /* loaded from: classes5.dex */
    public class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.yubico.yubikey.USB_PERMISSION".equals(intent.getAction())) {
                UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra(b9.h.G);
                UsbManager usbManager = (UsbManager) context.getSystemService("usb");
                if (usbDevice != null) {
                    b.this.h(context, usbDevice, usbManager.hasPermission(usbDevice));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UsbDeviceManager.java */
    /* loaded from: classes5.dex */
    public interface d {
        void a(UsbDevice usbDevice, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UsbDeviceManager.java */
    /* loaded from: classes5.dex */
    public interface e {
        void a(UsbDevice usbDevice);

        void b(UsbDevice usbDevice);
    }

    b() {
    }

    private synchronized void d(Context context, e eVar) {
        if (this.f50297c.isEmpty()) {
            Collection<UsbDevice> values = ((UsbManager) context.getSystemService("usb")).getDeviceList().values();
            IntentFilter intentFilter = new IntentFilter("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            context.registerReceiver(this.f50295a, intentFilter);
            for (UsbDevice usbDevice : values) {
                if (usbDevice.getVendorId() == 4176) {
                    f(usbDevice);
                }
            }
        }
        this.f50297c.add(eVar);
        for (UsbDevice usbDevice2 : this.f50298d.keySet()) {
            eVar.a(usbDevice2);
        }
    }

    private static synchronized b e() {
        b bVar;
        synchronized (b.class) {
            if (f50294f == null) {
                f50294f = new b();
            }
            bVar = f50294f;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(UsbDevice usbDevice) {
        si.a.a("UsbDevice attached: " + usbDevice.getDeviceName());
        this.f50298d.put(usbDevice, new HashSet());
        for (e eVar : this.f50297c) {
            eVar.a(usbDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, UsbDevice usbDevice) {
        si.a.a("UsbDevice detached: " + usbDevice.getDeviceName());
        if (this.f50298d.remove(usbDevice) != null) {
            for (e eVar : this.f50297c) {
                eVar.b(usbDevice);
            }
        }
        synchronized (this.f50299e) {
            if (this.f50299e.remove(usbDevice) && this.f50299e.isEmpty()) {
                context.unregisterReceiver(this.f50296b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Context context, UsbDevice usbDevice, boolean z10) {
        si.a.a("Permission result for " + usbDevice.getDeviceName() + ", permitted: " + z10);
        Set<d> set = this.f50298d.get(usbDevice);
        if (set != null) {
            synchronized (set) {
                for (d dVar : set) {
                    dVar.a(usbDevice, z10);
                }
                set.clear();
            }
        }
        synchronized (this.f50299e) {
            if (this.f50299e.remove(usbDevice) && this.f50299e.isEmpty()) {
                context.unregisterReceiver(this.f50296b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(Context context, e eVar) {
        e().d(context, eVar);
    }

    private synchronized void j(Context context, e eVar) {
        this.f50297c.remove(eVar);
        for (UsbDevice usbDevice : this.f50298d.keySet()) {
            eVar.b(usbDevice);
        }
        if (this.f50297c.isEmpty()) {
            context.unregisterReceiver(this.f50295a);
            this.f50298d.clear();
        }
    }

    private synchronized void k(Context context, UsbDevice usbDevice, d dVar) {
        int i10;
        Set<d> set = this.f50298d.get(usbDevice);
        Objects.requireNonNull(set);
        Set<d> set2 = set;
        synchronized (set2) {
            set2.add(dVar);
        }
        synchronized (this.f50299e) {
            if (!this.f50299e.contains(usbDevice)) {
                if (this.f50299e.isEmpty()) {
                    context.registerReceiver(this.f50296b, new IntentFilter("com.yubico.yubikey.USB_PERMISSION"));
                }
                si.a.a("Requesting permission for UsbDevice: " + usbDevice.getDeviceName());
                if (Build.VERSION.SDK_INT >= 31) {
                    i10 = MediaHttpDownloader.MAXIMUM_CHUNK_SIZE;
                } else {
                    i10 = 0;
                }
                ((UsbManager) context.getSystemService("usb")).requestPermission(usbDevice, PendingIntent.getBroadcast(context, 0, new Intent("com.yubico.yubikey.USB_PERMISSION"), i10));
                this.f50299e.add(usbDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void l(Context context, UsbDevice usbDevice, d dVar) {
        e().k(context, usbDevice, dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void m(Context context, e eVar) {
        e().j(context, eVar);
    }
}
