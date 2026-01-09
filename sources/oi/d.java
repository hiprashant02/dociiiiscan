package oi;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import java.util.Objects;
import oi.b;
/* compiled from: NfcReaderDispatcher.java */
/* loaded from: classes5.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private final NfcAdapter f49552a;

    public d(NfcAdapter nfcAdapter) {
        this.f49552a = nfcAdapter;
    }

    private void c(Activity activity) {
        this.f49552a.disableReaderMode(activity);
    }

    private void d(Activity activity, a aVar, b.a aVar2) {
        int i10;
        Bundle bundle = new Bundle();
        bundle.putInt("presence", 50);
        if (aVar.b()) {
            i10 = 259;
        } else {
            i10 = 3;
        }
        if (aVar.d()) {
            i10 |= 128;
        }
        NfcAdapter nfcAdapter = this.f49552a;
        Objects.requireNonNull(aVar2);
        nfcAdapter.enableReaderMode(activity, new c(aVar2), i10, bundle);
    }

    @Override // oi.b
    public void a(Activity activity) {
        c(activity);
    }

    @Override // oi.b
    public void b(Activity activity, a aVar, b.a aVar2) {
        c(activity);
        d(activity, aVar, aVar2);
    }
}
