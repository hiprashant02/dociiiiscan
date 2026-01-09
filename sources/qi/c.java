package qi;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import java.io.IOException;
import si.c;
/* compiled from: InterfaceConnectionHandler.java */
/* loaded from: classes5.dex */
abstract class c<T extends si.c> implements a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f51105a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51106b;

    /* JADX INFO: Access modifiers changed from: protected */
    public c(int i10, int i11) {
        this.f51105a = i10;
        this.f51106b = i11;
    }

    private UsbInterface d(UsbDevice usbDevice) {
        for (int i10 = 0; i10 < usbDevice.getInterfaceCount(); i10++) {
            UsbInterface usbInterface = usbDevice.getInterface(i10);
            if (usbInterface.getInterfaceClass() == this.f51105a && usbInterface.getInterfaceSubclass() == this.f51106b) {
                return usbInterface;
            }
        }
        return null;
    }

    @Override // qi.a
    public boolean b(UsbDevice usbDevice) {
        if (d(usbDevice) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public UsbInterface c(UsbDevice usbDevice, UsbDeviceConnection usbDeviceConnection) {
        UsbInterface d10 = d(usbDevice);
        if (d10 != null) {
            if (usbDeviceConnection.claimInterface(d10, true)) {
                return d10;
            }
            throw new IOException("Unable to claim interface");
        }
        throw new IllegalStateException("The connection type is not available via this transport");
    }
}
