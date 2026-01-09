package com.yubico.yubikit.android.transport.usb;

import android.hardware.usb.UsbDevice;
import java.io.IOException;
/* loaded from: classes5.dex */
public class NoPermissionsException extends IOException {
    public NoPermissionsException(UsbDevice usbDevice) {
        super("No permission granted to communicate with device " + usbDevice.getProductName());
    }
}
