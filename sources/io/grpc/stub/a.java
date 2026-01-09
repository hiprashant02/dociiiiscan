package io.grpc.stub;

import io.grpc.c;
import io.grpc.d;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.a;
import io.grpc.stub.b;
/* compiled from: AbstractAsyncStub.java */
/* loaded from: classes5.dex */
public abstract class a<S extends a<S>> extends b<S> {
    /* JADX INFO: Access modifiers changed from: protected */
    public a(d dVar, c cVar) {
        super(dVar, cVar);
    }

    public static <T extends b<T>> T e(b.a<T> aVar, d dVar) {
        return (T) f(aVar, dVar, c.f45281k);
    }

    public static <T extends b<T>> T f(b.a<T> aVar, d dVar, c cVar) {
        return aVar.a(dVar, cVar.p(ClientCalls.f46559c, ClientCalls.StubType.ASYNC));
    }
}
