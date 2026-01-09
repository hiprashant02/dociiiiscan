package qi;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
/* compiled from: UsbOtpConnection.java */
/* loaded from: classes5.dex */
public class f extends h implements ui.a {

    /* renamed from: c  reason: collision with root package name */
    private final UsbDeviceConnection f51107c;

    /* renamed from: d  reason: collision with root package name */
    private final UsbInterface f51108d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f51109e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(UsbDeviceConnection usbDeviceConnection, UsbInterface usbInterface) {
        super(usbDeviceConnection, usbInterface);
        this.f51109e = false;
        this.f51107c = usbDeviceConnection;
        this.f51108d = usbInterface;
    }

    @Override // qi.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f51109e = true;
        super.close();
    }
}
