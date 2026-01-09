package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.r;
import okhttp3.internal.platform.BouncyCastlePlatform;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.bouncycastle.jsse.BCSSLSocket;
/* compiled from: BouncyCastleSocketAdapter.kt */
/* loaded from: classes5.dex */
public final class BouncyCastleSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public SocketAdapter create(SSLSocket sslSocket) {
        r.g(sslSocket, "sslSocket");
        return new BouncyCastleSocketAdapter();
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public boolean matchesSocket(SSLSocket sslSocket) {
        r.g(sslSocket, "sslSocket");
        if (BouncyCastlePlatform.Companion.isSupported() && (sslSocket instanceof BCSSLSocket)) {
            return true;
        }
        return false;
    }
}
