package io.grpc;
/* compiled from: ConnectivityStateInfo.java */
/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final ConnectivityState f46283a;

    /* renamed from: b  reason: collision with root package name */
    private final Status f46284b;

    private o(ConnectivityState connectivityState, Status status) {
        this.f46283a = (ConnectivityState) com.google.common.base.o.o(connectivityState, "state is null");
        this.f46284b = (Status) com.google.common.base.o.o(status, "status is null");
    }

    public static o a(ConnectivityState connectivityState) {
        boolean z10;
        if (connectivityState != ConnectivityState.TRANSIENT_FAILURE) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.e(z10, "state is TRANSIENT_ERROR. Use forError() instead");
        return new o(connectivityState, Status.f45239f);
    }

    public static o b(Status status) {
        com.google.common.base.o.e(!status.o(), "The error status must not be OK");
        return new o(ConnectivityState.TRANSIENT_FAILURE, status);
    }

    public ConnectivityState c() {
        return this.f46283a;
    }

    public Status d() {
        return this.f46284b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!this.f46283a.equals(oVar.f46283a) || !this.f46284b.equals(oVar.f46284b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f46283a.hashCode() ^ this.f46284b.hashCode();
    }

    public String toString() {
        if (this.f46284b.o()) {
            return this.f46283a.toString();
        }
        return this.f46283a + "(" + this.f46284b + ")";
    }
}
