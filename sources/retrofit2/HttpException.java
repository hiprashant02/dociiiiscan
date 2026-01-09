package retrofit2;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import dp.x;
import java.util.Objects;
/* loaded from: classes5.dex */
public class HttpException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final int f51881a;

    /* renamed from: b  reason: collision with root package name */
    private final String f51882b;

    /* renamed from: c  reason: collision with root package name */
    private final transient x<?> f51883c;

    public HttpException(x<?> xVar) {
        super(a(xVar));
        this.f51881a = xVar.b();
        this.f51882b = xVar.f();
        this.f51883c = xVar;
    }

    private static String a(x<?> xVar) {
        Objects.requireNonNull(xVar, "response == null");
        return "HTTP " + xVar.b() + TokenAuthenticationScheme.SCHEME_DELIMITER + xVar.f();
    }
}
