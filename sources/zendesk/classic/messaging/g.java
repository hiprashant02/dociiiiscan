package zendesk.classic.messaging;

import android.os.Handler;
import android.os.Looper;
/* compiled from: MessagingActivityModule.java */
/* loaded from: classes5.dex */
abstract class g {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static zendesk.belvedere.e a(androidx.appcompat.app.d dVar) {
        return zendesk.belvedere.b.b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ip.a b() {
        return new ip.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Handler c() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(n nVar) {
        return nVar.e().e();
    }
}
