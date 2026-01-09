package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
/* compiled from: JvmOkio.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class r {

    /* renamed from: a */
    private static final Logger f49635a = Logger.getLogger("okio.Okio");

    public static final b0 b(File file) {
        kotlin.jvm.internal.r.g(file, "<this>");
        return q.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        boolean z10;
        kotlin.jvm.internal.r.g(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        if (message != null) {
            z10 = kotlin.text.x.Q(message, "getsockname failed", false, 2, null);
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public static final b0 d(File file) {
        b0 h10;
        kotlin.jvm.internal.r.g(file, "<this>");
        h10 = h(file, false, 1, null);
        return h10;
    }

    public static final b0 e(File file, boolean z10) {
        kotlin.jvm.internal.r.g(file, "<this>");
        return q.h(new FileOutputStream(file, z10));
    }

    public static final b0 f(OutputStream outputStream) {
        kotlin.jvm.internal.r.g(outputStream, "<this>");
        return new u(outputStream, new e0());
    }

    public static final b0 g(Socket socket) {
        kotlin.jvm.internal.r.g(socket, "<this>");
        c0 c0Var = new c0(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.r.f(outputStream, "getOutputStream(...)");
        return c0Var.sink(new u(outputStream, c0Var));
    }

    public static /* synthetic */ b0 h(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return q.g(file, z10);
    }

    public static final d0 i(File file) {
        kotlin.jvm.internal.r.g(file, "<this>");
        return new p(new FileInputStream(file), e0.NONE);
    }

    public static final d0 j(InputStream inputStream) {
        kotlin.jvm.internal.r.g(inputStream, "<this>");
        return new p(inputStream, new e0());
    }

    public static final d0 k(Socket socket) {
        kotlin.jvm.internal.r.g(socket, "<this>");
        c0 c0Var = new c0(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.r.f(inputStream, "getInputStream(...)");
        return c0Var.source(new p(inputStream, c0Var));
    }
}
