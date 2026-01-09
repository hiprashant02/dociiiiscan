package oi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import com.yubico.yubikit.android.transport.nfc.NfcNotAvailable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: NfcYubiKeyManager.java */
/* loaded from: classes5.dex */
public class j {

    /* renamed from: a */
    private final Context f49566a;

    /* renamed from: b */
    private final NfcAdapter f49567b;

    /* renamed from: c */
    private final b f49568c;

    /* renamed from: d */
    private ExecutorService f49569d = null;

    public j(Context context, b bVar) {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        this.f49567b = defaultAdapter;
        if (defaultAdapter != null) {
            this.f49568c = bVar == null ? new d(defaultAdapter) : bVar;
            this.f49566a = context;
            return;
        }
        throw new NfcNotAvailable("NFC unavailable on this device", false);
    }

    private boolean b(boolean z10) {
        if (this.f49567b.isEnabled()) {
            return true;
        }
        if (z10) {
            this.f49566a.startActivity(new Intent("android.settings.NFC_SETTINGS"));
            return false;
        }
        throw new NfcNotAvailable("Please activate NFC_TRANSPORT", true);
    }

    public static /* synthetic */ void e(wi.a aVar, a aVar2, ExecutorService executorService, Tag tag) {
        aVar.invoke(new h(tag, aVar2.a(), executorService));
    }

    public void c(Activity activity) {
        ExecutorService executorService = this.f49569d;
        if (executorService != null) {
            executorService.shutdown();
            this.f49569d = null;
        }
        this.f49568c.a(activity);
    }

    public void d(Activity activity, a aVar, wi.a<? super h> aVar2) {
        if (b(aVar.c())) {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            this.f49568c.b(activity, aVar, new i(aVar2, aVar, newSingleThreadExecutor));
            this.f49569d = newSingleThreadExecutor;
        }
    }
}
