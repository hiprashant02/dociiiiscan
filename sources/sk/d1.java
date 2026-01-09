package sk;

import java.util.concurrent.CancellationException;
/* compiled from: Exceptions.kt */
/* loaded from: classes5.dex */
public final class d1 {
    public static final CancellationException a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }
}
