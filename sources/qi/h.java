package qi;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
/* compiled from: UsbYubiKeyConnection.java */
/* loaded from: classes5.dex */
abstract class h implements si.c {

    /* renamed from: a  reason: collision with root package name */
    private final UsbDeviceConnection f51123a;

    /* renamed from: b  reason: collision with root package name */
    private final UsbInterface f51124b;

    /* JADX INFO: Access modifiers changed from: protected */
    public h(UsbDeviceConnection usbDeviceConnection, UsbInterface usbInterface) {
        this.f51123a = usbDeviceConnection;
        this.f51124b = usbInterface;
        si.a.a("USB connection opened: " + this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f51123a.releaseInterface(this.f51124b);
        this.f51123a.close();
        si.a.a("USB connection closed: " + this);
    }
}
