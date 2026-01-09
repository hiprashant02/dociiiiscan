package qi;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
/* compiled from: OtpConnectionHandler.java */
/* loaded from: classes5.dex */
public class d extends c<f> {
    public d() {
        super(3, 1);
    }

    @Override // qi.c, qi.a
    public /* bridge */ /* synthetic */ boolean b(UsbDevice usbDevice) {
        return super.b(usbDevice);
    }

    @Override // qi.a
    /* renamed from: e */
    public f a(UsbDevice usbDevice, UsbDeviceConnection usbDeviceConnection) {
        return new f(usbDeviceConnection, c(usbDevice, usbDeviceConnection));
    }
}
