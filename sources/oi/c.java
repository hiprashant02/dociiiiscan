package oi;

import android.nfc.NfcAdapter;
import android.nfc.Tag;
import oi.b;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements NfcAdapter.ReaderCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b.a f49551a;

    @Override // android.nfc.NfcAdapter.ReaderCallback
    public final void onTagDiscovered(Tag tag) {
        this.f49551a.a(tag);
    }
}
