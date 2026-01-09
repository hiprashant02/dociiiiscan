package e8;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
/* compiled from: HTTPClientHolder.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static OkHttpClient f41927a;

    public static OkHttpClient a() {
        OkHttpClient okHttpClient = f41927a;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = builder.connectTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).readTimeout(20L, timeUnit).cache(null).build();
        f41927a = build;
        return build;
    }
}
