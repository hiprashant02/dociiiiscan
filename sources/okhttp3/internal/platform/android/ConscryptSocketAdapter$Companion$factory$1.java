package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.r;
import okhttp3.internal.platform.ConscryptPlatform;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.conscrypt.Conscrypt;
/* compiled from: ConscryptSocketAdapter.kt */
/* loaded from: classes5.dex */
public final class ConscryptSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public SocketAdapter create(SSLSocket sslSocket) {
        r.g(sslSocket, "sslSocket");
        return new ConscryptSocketAdapter();
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public boolean matchesSocket(SSLSocket sslSocket) {
        r.g(sslSocket, "sslSocket");
        if (ConscryptPlatform.Companion.isSupported() && Conscrypt.isConscrypt(sslSocket)) {
            return true;
        }
        return false;
    }
}
