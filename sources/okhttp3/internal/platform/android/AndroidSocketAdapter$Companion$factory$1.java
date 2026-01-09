package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
/* compiled from: AndroidSocketAdapter.kt */
/* loaded from: classes5.dex */
public final class AndroidSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    final /* synthetic */ String $packageName;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidSocketAdapter$Companion$factory$1(String str) {
        this.$packageName = str;
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public SocketAdapter create(SSLSocket sslSocket) {
        AndroidSocketAdapter build;
        r.g(sslSocket, "sslSocket");
        build = AndroidSocketAdapter.Companion.build(sslSocket.getClass());
        return build;
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public boolean matchesSocket(SSLSocket sslSocket) {
        boolean K;
        r.g(sslSocket, "sslSocket");
        String name = sslSocket.getClass().getName();
        r.f(name, "sslSocket.javaClass.name");
        K = u.K(name, this.$packageName + '.', false, 2, null);
        return K;
    }
}
