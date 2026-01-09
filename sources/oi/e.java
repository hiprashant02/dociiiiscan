package oi;

import android.nfc.tech.IsoDep;
import com.yubico.yubikit.core.Transport;
/* compiled from: NfcSmartCardConnection.java */
/* loaded from: classes5.dex */
public class e implements vi.d {

    /* renamed from: a  reason: collision with root package name */
    private final IsoDep f49553a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(IsoDep isoDep) {
        this.f49553a = isoDep;
        si.a.a("nfc connection opened");
    }

    @Override // vi.d
    public byte[] D0(byte[] bArr) {
        si.a.a("sent: " + wi.e.a(bArr));
        byte[] transceive = this.f49553a.transceive(bArr);
        si.a.a("received: " + wi.e.a(transceive));
        return transceive;
    }

    @Override // vi.d
    public Transport F() {
        return Transport.NFC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49553a.close();
        si.a.a("nfc connection closed");
    }

    @Override // vi.d
    public boolean j1() {
        return this.f49553a.isExtendedLengthApduSupported();
    }
}
