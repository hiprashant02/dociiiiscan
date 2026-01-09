package lg;

import java.time.Duration;
import java.util.Objects;
import okhttp3.OkHttpClient;
/* compiled from: HttpClients.java */
/* loaded from: classes4.dex */
public class c {
    public static OkHttpClient a(ig.b bVar) {
        Objects.requireNonNull(bVar, "parameter auth cannot be null");
        return b().addInterceptor(new a(bVar)).addInterceptor(new e()).addInterceptor(new d()).build();
    }

    public static OkHttpClient.Builder b() {
        Duration ofSeconds;
        Duration ofSeconds2;
        Duration ofSeconds3;
        OkHttpClient.Builder followSslRedirects = new OkHttpClient.Builder().addInterceptor(new f()).followRedirects(false).followSslRedirects(false);
        ofSeconds = Duration.ofSeconds(100L);
        OkHttpClient.Builder connectTimeout = followSslRedirects.connectTimeout(ofSeconds);
        ofSeconds2 = Duration.ofSeconds(100L);
        OkHttpClient.Builder readTimeout = connectTimeout.readTimeout(ofSeconds2);
        ofSeconds3 = Duration.ofSeconds(100L);
        return readTimeout.callTimeout(ofSeconds3);
    }
}
