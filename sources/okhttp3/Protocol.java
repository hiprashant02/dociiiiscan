package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: Protocol.kt */
/* loaded from: classes5.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final Companion Companion = new Companion(null);
    private final String protocol;

    /* compiled from: Protocol.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public final Protocol get(String protocol) {
            r.g(protocol, "protocol");
            Protocol protocol2 = Protocol.HTTP_1_0;
            if (!r.b(protocol, protocol2.protocol)) {
                protocol2 = Protocol.HTTP_1_1;
                if (!r.b(protocol, protocol2.protocol)) {
                    protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (!r.b(protocol, protocol2.protocol)) {
                        protocol2 = Protocol.HTTP_2;
                        if (!r.b(protocol, protocol2.protocol)) {
                            protocol2 = Protocol.SPDY_3;
                            if (!r.b(protocol, protocol2.protocol)) {
                                protocol2 = Protocol.QUIC;
                                if (!r.b(protocol, protocol2.protocol)) {
                                    throw new IOException("Unexpected protocol: " + protocol);
                                }
                            }
                        }
                    }
                }
            }
            return protocol2;
        }
    }

    Protocol(String str) {
        this.protocol = str;
    }

    public static final Protocol get(String str) {
        return Companion.get(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
