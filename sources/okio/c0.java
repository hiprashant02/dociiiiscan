package okio;

import com.ironsource.f4;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JvmOkio.kt */
/* loaded from: classes5.dex */
public final class c0 extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Socket f49598a;

    public c0(Socket socket) {
        kotlin.jvm.internal.r.g(socket, "socket");
        this.f49598a = socket;
    }

    @Override // okio.c
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(f4.f24321f);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.c
    protected void timedOut() {
        Logger logger;
        Logger logger2;
        try {
            this.f49598a.close();
        } catch (AssertionError e10) {
            if (q.e(e10)) {
                logger2 = r.f49635a;
                Level level = Level.WARNING;
                logger2.log(level, "Failed to close timed out socket " + this.f49598a, (Throwable) e10);
                return;
            }
            throw e10;
        } catch (Exception e11) {
            logger = r.f49635a;
            Level level2 = Level.WARNING;
            logger.log(level2, "Failed to close timed out socket " + this.f49598a, (Throwable) e11);
        }
    }
}
