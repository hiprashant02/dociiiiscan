package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.r;
import sk.o1;
/* compiled from: Exceptions.kt */
/* loaded from: classes5.dex */
public final class JobCancellationException extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient o1 f48111a;

    public JobCancellationException(String str, Throwable th2, o1 o1Var) {
        super(str);
        this.f48111a = o1Var;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!r.b(jobCancellationException.getMessage(), getMessage()) || !r.b(jobCancellationException.f48111a, this.f48111a) || !r.b(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        int i10;
        String message = getMessage();
        r.d(message);
        int hashCode = ((message.hashCode() * 31) + this.f48111a.hashCode()) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i10 = cause.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f48111a;
    }
}
