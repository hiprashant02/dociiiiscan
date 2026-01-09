package com.vungle.ads.internal.network;

import kotlin.jvm.internal.r;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;
/* compiled from: Response.kt */
/* loaded from: classes5.dex */
public final class e<T> {
    public static final a Companion = new a(null);
    private final T body;
    private final ResponseBody errorBody;
    private final Response rawResponse;

    /* compiled from: Response.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final <T> e<T> error(ResponseBody responseBody, Response rawResponse) {
            r.g(rawResponse, "rawResponse");
            if (!rawResponse.isSuccessful()) {
                return new e<>(rawResponse, null, responseBody, null);
            }
            throw new IllegalArgumentException("rawResponse should not be successful response".toString());
        }

        public final <T> e<T> success(T t10, Response rawResponse) {
            r.g(rawResponse, "rawResponse");
            if (rawResponse.isSuccessful()) {
                return new e<>(rawResponse, t10, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response".toString());
        }
    }

    public /* synthetic */ e(Response response, Object obj, ResponseBody responseBody, kotlin.jvm.internal.j jVar) {
        this(response, obj, responseBody);
    }

    public final T body() {
        return this.body;
    }

    public final int code() {
        return this.rawResponse.code();
    }

    public final ResponseBody errorBody() {
        return this.errorBody;
    }

    public final Headers headers() {
        return this.rawResponse.headers();
    }

    public final boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    public final String message() {
        return this.rawResponse.message();
    }

    public final Response raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    private e(Response response, T t10, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = t10;
        this.errorBody = responseBody;
    }
}
