package okhttp3.internal.http;

import com.google.api.client.http.HttpMethods;
import kotlin.jvm.internal.r;
/* compiled from: HttpMethod.kt */
/* loaded from: classes5.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String method) {
        r.g(method, "method");
        if (!r.b(method, "GET") && !r.b(method, HttpMethods.HEAD)) {
            return true;
        }
        return false;
    }

    public static final boolean requiresRequestBody(String method) {
        r.g(method, "method");
        if (!r.b(method, "POST") && !r.b(method, HttpMethods.PUT) && !r.b(method, HttpMethods.PATCH) && !r.b(method, "PROPPATCH") && !r.b(method, "REPORT")) {
            return false;
        }
        return true;
    }

    public final boolean invalidatesCache(String method) {
        r.g(method, "method");
        if (!r.b(method, "POST") && !r.b(method, HttpMethods.PATCH) && !r.b(method, HttpMethods.PUT) && !r.b(method, HttpMethods.DELETE) && !r.b(method, "MOVE")) {
            return false;
        }
        return true;
    }

    public final boolean redirectsToGet(String method) {
        r.g(method, "method");
        return !r.b(method, "PROPFIND");
    }

    public final boolean redirectsWithBody(String method) {
        r.g(method, "method");
        return r.b(method, "PROPFIND");
    }
}
