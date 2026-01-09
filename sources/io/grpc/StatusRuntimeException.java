package io.grpc;
/* loaded from: classes5.dex */
public class StatusRuntimeException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final Status f45266a;

    /* renamed from: b  reason: collision with root package name */
    private final p0 f45267b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f45268c;

    public StatusRuntimeException(Status status) {
        this(status, null);
    }

    public final Status a() {
        return this.f45266a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        Throwable th2;
        if (this.f45268c) {
            th2 = super.fillInStackTrace();
        } else {
            th2 = this;
        }
        return th2;
    }

    public StatusRuntimeException(Status status, p0 p0Var) {
        this(status, p0Var, true);
    }

    StatusRuntimeException(Status status, p0 p0Var, boolean z10) {
        super(Status.g(status), status.l());
        this.f45266a = status;
        this.f45267b = p0Var;
        this.f45268c = z10;
        fillInStackTrace();
    }
}
