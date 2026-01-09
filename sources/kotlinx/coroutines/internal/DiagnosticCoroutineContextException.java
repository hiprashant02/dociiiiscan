package kotlinx.coroutines.internal;

import bk.i;
/* compiled from: CoroutineExceptionHandlerImpl.kt */
/* loaded from: classes5.dex */
public final class DiagnosticCoroutineContextException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final transient i f48112a;

    public DiagnosticCoroutineContextException(i iVar) {
        this.f48112a = iVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f48112a.toString();
    }
}
