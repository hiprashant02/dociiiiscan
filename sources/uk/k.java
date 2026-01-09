package uk;

import java.util.concurrent.CancellationException;
import sk.d1;
/* compiled from: Channels.common.kt */
/* loaded from: classes5.dex */
final /* synthetic */ class k {
    public static final void a(q<?> qVar, Throwable th2) {
        CancellationException cancellationException = null;
        if (th2 != null) {
            if (th2 instanceof CancellationException) {
                cancellationException = (CancellationException) th2;
            }
            if (cancellationException == null) {
                cancellationException = d1.a("Channel was consumed, consumer had failed", th2);
            }
        }
        qVar.b(cancellationException);
    }
}
