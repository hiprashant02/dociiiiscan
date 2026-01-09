package com.yubico.yubikit.android.transport.nfc;
/* loaded from: classes5.dex */
public class NfcNotAvailable extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41191a;

    public NfcNotAvailable(String str, boolean z10) {
        super(str);
        this.f41191a = z10;
    }

    public boolean a() {
        return this.f41191a;
    }
}
