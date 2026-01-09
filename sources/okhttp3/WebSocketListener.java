package okhttp3;

import kotlin.jvm.internal.r;
import okio.h;
/* compiled from: WebSocketListener.kt */
/* loaded from: classes5.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i10, String reason) {
        r.g(webSocket, "webSocket");
        r.g(reason, "reason");
    }

    public void onClosing(WebSocket webSocket, int i10, String reason) {
        r.g(webSocket, "webSocket");
        r.g(reason, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable t10, Response response) {
        r.g(webSocket, "webSocket");
        r.g(t10, "t");
    }

    public void onMessage(WebSocket webSocket, String text) {
        r.g(webSocket, "webSocket");
        r.g(text, "text");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        r.g(webSocket, "webSocket");
        r.g(response, "response");
    }

    public void onMessage(WebSocket webSocket, h bytes) {
        r.g(webSocket, "webSocket");
        r.g(bytes, "bytes");
    }
}
