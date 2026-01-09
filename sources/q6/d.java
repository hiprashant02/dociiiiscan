package q6;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
/* compiled from: JSSEProvider.java */
/* loaded from: classes2.dex */
public final class d extends Provider {

    /* compiled from: JSSEProvider.java */
    /* loaded from: classes2.dex */
    class a implements PrivilegedAction<Void> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* renamed from: a */
        public Void run() {
            d.this.put("SSLContext.TLS", "org.apache.harmony.xnet.provider.jsse.SSLContextImpl");
            d.this.put("Alg.Alias.SSLContext.TLSv1", "TLS");
            d.this.put("KeyManagerFactory.X509", "org.apache.harmony.xnet.provider.jsse.KeyManagerFactoryImpl");
            d.this.put("TrustManagerFactory.X509", "org.apache.harmony.xnet.provider.jsse.TrustManagerFactoryImpl");
            return null;
        }
    }

    public d() {
        super("HarmonyJSSE", 1.0d, "Harmony JSSE Provider");
        AccessController.doPrivileged(new a());
    }
}
