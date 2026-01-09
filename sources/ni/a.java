package ni;

import android.app.Activity;
import android.content.Context;
import com.yubico.yubikit.android.transport.nfc.NfcNotAvailable;
import oi.j;
import pi.f;
import pi.h;
/* compiled from: YubiKitManager.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final h f49265a;

    /* renamed from: b  reason: collision with root package name */
    private final j f49266b;

    public a(Context context) {
        this(new h(context.getApplicationContext()), a(context.getApplicationContext()));
    }

    private static j a(Context context) {
        try {
            return new j(context, null);
        } catch (NfcNotAvailable unused) {
            return null;
        }
    }

    public void b(oi.a aVar, Activity activity, wi.a<? super oi.h> aVar2) {
        j jVar = this.f49266b;
        if (jVar != null) {
            jVar.d(activity, aVar, aVar2);
            return;
        }
        throw new NfcNotAvailable("NFC is not available on this device", false);
    }

    public void c(pi.a aVar, wi.a<? super f> aVar2) {
        this.f49265a.e(aVar, aVar2);
    }

    public void d(Activity activity) {
        j jVar = this.f49266b;
        if (jVar != null) {
            jVar.c(activity);
        }
    }

    public void e() {
        this.f49265a.d();
    }

    public a(h hVar, j jVar) {
        this.f49265a = hVar;
        this.f49266b = jVar;
    }
}
