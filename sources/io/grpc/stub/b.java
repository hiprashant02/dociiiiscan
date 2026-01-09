package io.grpc.stub;

import com.google.common.base.o;
import io.grpc.c;
import io.grpc.d;
import io.grpc.stub.b;
import java.util.concurrent.Executor;
/* compiled from: AbstractStub.java */
/* loaded from: classes5.dex */
public abstract class b<S extends b<S>> {

    /* renamed from: a  reason: collision with root package name */
    private final d f46560a;

    /* renamed from: b  reason: collision with root package name */
    private final c f46561b;

    /* compiled from: AbstractStub.java */
    /* loaded from: classes5.dex */
    public interface a<T extends b<T>> {
        T a(d dVar, c cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(d dVar, c cVar) {
        this.f46560a = (d) o.o(dVar, "channel");
        this.f46561b = (c) o.o(cVar, "callOptions");
    }

    protected abstract S a(d dVar, c cVar);

    public final c b() {
        return this.f46561b;
    }

    public final S c(io.grpc.b bVar) {
        return a(this.f46560a, this.f46561b.k(bVar));
    }

    public final S d(Executor executor) {
        return a(this.f46560a, this.f46561b.m(executor));
    }
}
