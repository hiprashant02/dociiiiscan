package lg;

import mg.g;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
/* compiled from: TelemetryHandler.java */
/* loaded from: classes4.dex */
public class f implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    private String f48521a;

    private String a() {
        if (this.f48521a == null) {
            this.f48521a = b();
        }
        return this.f48521a;
    }

    private String b() {
        Class<?> cls;
        try {
            Class<?>[] declaredClasses = Class.forName("android.os.Build").getDeclaredClasses();
            int length = declaredClasses.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    cls = declaredClasses[i10];
                    if (cls.getName().endsWith("VERSION")) {
                        break;
                    }
                    i10++;
                } else {
                    cls = null;
                    break;
                }
            }
            if (cls == null) {
                return "0";
            }
            String valueOf = String.valueOf(cls.getField("SDK_INT").get(null));
            if (valueOf.equals("")) {
                return "0";
            }
            return valueOf;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return "0";
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        String str;
        Request request = chain.request();
        Request.Builder newBuilder = request.newBuilder();
        g gVar = (g) request.tag(g.class);
        if (gVar == null) {
            gVar = new g();
        }
        String property = System.getProperty("java.version");
        String a10 = a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("graph-java-core/v2.0.20 ");
        sb2.append("(featureUsage=" + gVar.b() + ")");
        String str2 = "";
        if ("0".equals(property)) {
            str = "";
        } else {
            str = ", java/" + property;
        }
        sb2.append(str);
        if (!"0".equals(a10)) {
            str2 = ", android/" + a10;
        }
        sb2.append(str2);
        newBuilder.addHeader("SdkVersion", sb2.toString());
        if (request.header("client-request-id") == null) {
            newBuilder.addHeader("client-request-id", gVar.a());
        }
        return chain.proceed(newBuilder.build());
    }
}
