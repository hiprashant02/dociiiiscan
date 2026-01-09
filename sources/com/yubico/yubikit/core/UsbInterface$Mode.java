package com.yubico.yubikit.core;
/* loaded from: classes5.dex */
public enum UsbInterface$Mode {
    OTP((byte) 0, 1),
    CCID((byte) 1, 4),
    OTP_CCID((byte) 2, 5),
    FIDO((byte) 3, 2),
    OTP_FIDO((byte) 4, 3),
    FIDO_CCID((byte) 5, 6),
    OTP_FIDO_CCID((byte) 6, 7);
    
    public final int interfaces;
    public final byte value;

    UsbInterface$Mode(byte b10, int i10) {
        this.value = b10;
        this.interfaces = i10;
    }

    public static UsbInterface$Mode getMode(int i10) {
        UsbInterface$Mode[] values;
        for (UsbInterface$Mode usbInterface$Mode : values()) {
            if (usbInterface$Mode.interfaces == i10) {
                return usbInterface$Mode;
            }
        }
        throw new IllegalArgumentException("Invalid interfaces for Mode");
    }
}
