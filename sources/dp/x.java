package dp;

import java.util.Objects;
import okhttp3.Response;
import okhttp3.ResponseBody;
/* compiled from: Response.java */
/* loaded from: classes5.dex */
public final class x<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Response f41717a;

    /* renamed from: b  reason: collision with root package name */
    private final T f41718b;

    /* renamed from: c  reason: collision with root package name */
    private final ResponseBody f41719c;

    private x(Response response, T t10, ResponseBody responseBody) {
        this.f41717a = response;
        this.f41718b = t10;
        this.f41719c = responseBody;
    }

    public static <T> x<T> c(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new x<>(response, null, responseBody);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> x<T> h(T t10, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new x<>(response, t10, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f41718b;
    }

    public int b() {
        return this.f41717a.code();
    }

    public ResponseBody d() {
        return this.f41719c;
    }

    public boolean e() {
        return this.f41717a.isSuccessful();
    }

    public String f() {
        return this.f41717a.message();
    }

    public Response g() {
        return this.f41717a;
    }

    public String toString() {
        return this.f41717a.toString();
    }
}
