package lg;

import com.microsoft.graph.httpcore.middlewareoption.MiddlewareType;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import mg.g;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
/* compiled from: AuthenticationHandler.java */
/* loaded from: classes4.dex */
public class a implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final MiddlewareType f48514a = MiddlewareType.AUTHENTICATION;

    /* renamed from: b  reason: collision with root package name */
    private ig.b f48515b;

    public a(ig.b bVar) {
        this.f48515b = bVar;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        g gVar = (g) request.tag(g.class);
        if (gVar == null) {
            gVar = new g();
            request = request.newBuilder().tag(g.class, gVar).build();
        }
        gVar.c(4);
        try {
            String str = this.f48515b.a(request.url().url()).get();
            if (str == null) {
                return chain.proceed(request);
            }
            Request.Builder newBuilder = request.newBuilder();
            return chain.proceed(newBuilder.addHeader("Authorization", "Bearer " + str).build());
        } catch (InterruptedException | ExecutionException e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IOException(e10);
        }
    }
}
