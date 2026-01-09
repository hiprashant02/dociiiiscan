package io.grpc;
/* loaded from: classes5.dex */
public class StatusException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final Status f45263a;

    /* renamed from: b  reason: collision with root package name */
    private final p0 f45264b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f45265c;

    public StatusException(Status status) {
        this(status, null);
    }

    public final Status a() {
        return this.f45263a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        Throwable th2;
        if (this.f45265c) {
            th2 = super.fillInStackTrace();
        } else {
            th2 = this;
        }
        return th2;
    }

    public StatusException(Status status, p0 p0Var) {
        this(status, p0Var, true);
    }

    StatusException(Status status, p0 p0Var, boolean z10) {
        super(Status.g(status), status.l());
        this.f45263a = status;
        this.f45264b = p0Var;
        this.f45265c = z10;
        fillInStackTrace();
    }
}
