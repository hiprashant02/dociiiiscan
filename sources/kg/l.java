package kg;

import com.microsoft.graph.http.HttpMethod;
import java.net.URL;
import java.util.List;
/* compiled from: IHttpRequest.java */
/* loaded from: classes4.dex */
public interface l {
    int a();

    mg.b b();

    int c();

    mg.a d();

    long e();

    List<pg.b> getHeaders();

    HttpMethod getHttpMethod();

    URL getRequestUrl();
}
