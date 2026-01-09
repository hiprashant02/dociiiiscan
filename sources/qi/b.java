package qi;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import com.yubico.yubikit.android.transport.usb.NoPermissionsException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
/* compiled from: ConnectionManager.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<? extends si.c>, a<?>> f51102c = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final UsbManager f51103a;

    /* renamed from: b  reason: collision with root package name */
    private final UsbDevice f51104b;

    public b(UsbManager usbManager, UsbDevice usbDevice) {
        this.f51103a = usbManager;
        this.f51104b = usbDevice;
    }

    private <T extends si.c> a<T> a(Class<T> cls) {
        Map<Class<? extends si.c>, a<?>> map = f51102c;
        synchronized (map) {
            for (Map.Entry<Class<? extends si.c>, a<?>> entry : map.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    return (a<T>) entry.getValue();
                }
            }
            return null;
        }
    }

    private UsbDeviceConnection c(UsbDevice usbDevice) {
        if (this.f51103a.hasPermission(usbDevice)) {
            return this.f51103a.openDevice(usbDevice);
        }
        throw new NoPermissionsException(usbDevice);
    }

    public static <T extends si.c> void d(Class<T> cls, a<? extends T> aVar) {
        Map<Class<? extends si.c>, a<?>> map = f51102c;
        synchronized (map) {
            map.put(cls, aVar);
        }
    }

    public <T extends si.c> T b(Class<T> cls) {
        a<T> a10 = a(cls);
        if (a10 != null) {
            UsbDeviceConnection c10 = c(this.f51104b);
            try {
                return a10.a(this.f51104b, c10);
            } catch (IOException e10) {
                c10.close();
                throw e10;
            }
        }
        throw new IllegalStateException("The connection type is not available via this transport");
    }

    public boolean e(Class<? extends si.c> cls) {
        a a10 = a(cls);
        if (a10 != null && a10.b(this.f51104b)) {
            return true;
        }
        return false;
    }
}
