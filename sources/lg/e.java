package lg;

import com.google.api.client.http.HttpMethods;
import com.microsoft.graph.httpcore.middlewareoption.MiddlewareType;
import java.io.IOException;
import java.util.Objects;
import mg.g;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
/* compiled from: RetryHandler.java */
/* loaded from: classes4.dex */
public class e implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final MiddlewareType f48518a;

    /* renamed from: b  reason: collision with root package name */
    private mg.f f48519b;

    /* renamed from: c  reason: collision with root package name */
    private final ng.b f48520c;

    public e(mg.f fVar) {
        this(new ng.a(), fVar);
    }

    boolean a(int i10) {
        if (i10 != 429 && i10 != 503 && i10 != 504) {
            return false;
        }
        return true;
    }

    long b(Response response, long j10, int i10) {
        double d10;
        double random;
        String header = response.header("Retry-After");
        if (header != null) {
            random = Long.parseLong(header) * 1000;
        } else {
            double pow = (Math.pow(2.0d, i10) - 1.0d) * 0.5d;
            if (i10 < 2) {
                d10 = j10;
            } else {
                d10 = j10 + pow;
            }
            random = (d10 + Math.random()) * 1000.0d;
        }
        return (long) Math.min(random, 180000.0d);
    }

    boolean c(Request request) {
        boolean z10;
        String method = request.method();
        if (!method.equalsIgnoreCase("POST") && !method.equalsIgnoreCase(HttpMethods.PUT) && !method.equalsIgnoreCase(HttpMethods.PATCH)) {
            z10 = false;
        } else {
            z10 = true;
        }
        RequestBody body = request.body();
        if (!z10 || body == null) {
            return true;
        }
        try {
            if (body.contentLength() == -1) {
                return false;
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    boolean d(Response response, int i10, Request request, mg.f fVar) {
        mg.b bVar;
        boolean z10;
        if (fVar != null) {
            bVar = fVar.e();
        } else {
            bVar = null;
        }
        mg.b bVar2 = bVar;
        int code = response.code();
        if (fVar != null && i10 <= fVar.d() && a(code) && c(request) && bVar2 != null && bVar2.a(fVar.b(), i10, request, response)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                Thread.sleep(b(response, fVar.b(), i10));
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f48520c.logError("error retrying the request", e10);
            }
        }
        return z10;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        g gVar = (g) request.tag(g.class);
        if (gVar == null) {
            gVar = new g();
            request = request.newBuilder().tag(g.class, gVar).build();
        }
        gVar.c(2);
        Response proceed = chain.proceed(request);
        mg.f fVar = (mg.f) request.tag(mg.f.class);
        if (fVar == null) {
            fVar = this.f48519b;
        }
        int i10 = 1;
        while (d(proceed, i10, request, fVar)) {
            request = request.newBuilder().addHeader("Retry-Attempt", String.valueOf(i10)).build();
            i10++;
            if (proceed != null) {
                ResponseBody body = proceed.body();
                if (body != null) {
                    body.close();
                }
                proceed.close();
            }
            proceed = chain.proceed(request);
        }
        return proceed;
    }

    public e(ng.b bVar, mg.f fVar) {
        this.f48518a = MiddlewareType.RETRY;
        Objects.requireNonNull(bVar, "logger parameter cannot be null");
        this.f48520c = bVar;
        this.f48519b = fVar;
        if (fVar == null) {
            this.f48519b = new mg.f();
        }
    }

    public e() {
        this(null);
    }
}
