package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: EventListener.kt */
/* loaded from: classes5.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener$Companion$NONE$1();

    /* compiled from: EventListener.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }
    }

    /* compiled from: EventListener.kt */
    /* loaded from: classes5.dex */
    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response cachedResponse) {
        r.g(call, "call");
        r.g(cachedResponse, "cachedResponse");
    }

    public void cacheHit(Call call, Response response) {
        r.g(call, "call");
        r.g(response, "response");
    }

    public void cacheMiss(Call call) {
        r.g(call, "call");
    }

    public void callEnd(Call call) {
        r.g(call, "call");
    }

    public void callFailed(Call call, IOException ioe) {
        r.g(call, "call");
        r.g(ioe, "ioe");
    }

    public void callStart(Call call) {
        r.g(call, "call");
    }

    public void canceled(Call call) {
        r.g(call, "call");
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        r.g(call, "call");
        r.g(inetSocketAddress, "inetSocketAddress");
        r.g(proxy, "proxy");
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        r.g(call, "call");
        r.g(inetSocketAddress, "inetSocketAddress");
        r.g(proxy, "proxy");
        r.g(ioe, "ioe");
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        r.g(call, "call");
        r.g(inetSocketAddress, "inetSocketAddress");
        r.g(proxy, "proxy");
    }

    public void connectionAcquired(Call call, Connection connection) {
        r.g(call, "call");
        r.g(connection, "connection");
    }

    public void connectionReleased(Call call, Connection connection) {
        r.g(call, "call");
        r.g(connection, "connection");
    }

    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList) {
        r.g(call, "call");
        r.g(domainName, "domainName");
        r.g(inetAddressList, "inetAddressList");
    }

    public void dnsStart(Call call, String domainName) {
        r.g(call, "call");
        r.g(domainName, "domainName");
    }

    public void proxySelectEnd(Call call, HttpUrl url, List<Proxy> proxies) {
        r.g(call, "call");
        r.g(url, "url");
        r.g(proxies, "proxies");
    }

    public void proxySelectStart(Call call, HttpUrl url) {
        r.g(call, "call");
        r.g(url, "url");
    }

    public void requestBodyEnd(Call call, long j10) {
        r.g(call, "call");
    }

    public void requestBodyStart(Call call) {
        r.g(call, "call");
    }

    public void requestFailed(Call call, IOException ioe) {
        r.g(call, "call");
        r.g(ioe, "ioe");
    }

    public void requestHeadersEnd(Call call, Request request) {
        r.g(call, "call");
        r.g(request, "request");
    }

    public void requestHeadersStart(Call call) {
        r.g(call, "call");
    }

    public void responseBodyEnd(Call call, long j10) {
        r.g(call, "call");
    }

    public void responseBodyStart(Call call) {
        r.g(call, "call");
    }

    public void responseFailed(Call call, IOException ioe) {
        r.g(call, "call");
        r.g(ioe, "ioe");
    }

    public void responseHeadersEnd(Call call, Response response) {
        r.g(call, "call");
        r.g(response, "response");
    }

    public void responseHeadersStart(Call call) {
        r.g(call, "call");
    }

    public void satisfactionFailure(Call call, Response response) {
        r.g(call, "call");
        r.g(response, "response");
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        r.g(call, "call");
    }

    public void secureConnectStart(Call call) {
        r.g(call, "call");
    }
}
