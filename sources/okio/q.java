package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
/* loaded from: classes5.dex */
public final class q {
    public static final b0 a(File file) {
        return r.b(file);
    }

    public static final b0 b() {
        return s.a();
    }

    public static final f c(b0 b0Var) {
        return s.b(b0Var);
    }

    public static final g d(d0 d0Var) {
        return s.c(d0Var);
    }

    public static final boolean e(AssertionError assertionError) {
        return r.c(assertionError);
    }

    public static final b0 f(File file) {
        return r.d(file);
    }

    public static final b0 g(File file, boolean z10) {
        return r.e(file, z10);
    }

    public static final b0 h(OutputStream outputStream) {
        return r.f(outputStream);
    }

    public static final b0 i(Socket socket) {
        return r.g(socket);
    }

    public static /* synthetic */ b0 j(File file, boolean z10, int i10, Object obj) {
        return r.h(file, z10, i10, obj);
    }

    public static final d0 k(File file) {
        return r.i(file);
    }

    public static final d0 l(InputStream inputStream) {
        return r.j(inputStream);
    }

    public static final d0 m(Socket socket) {
        return r.k(socket);
    }
}
