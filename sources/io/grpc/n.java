package io.grpc;

import io.grpc.k;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* compiled from: CompressorRegistry.java */
/* loaded from: classes5.dex */
public final class n {

    /* renamed from: b  reason: collision with root package name */
    private static final n f46281b = new n(new k.a(), k.b.f46247a);

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentMap<String, m> f46282a = new ConcurrentHashMap();

    n(m... mVarArr) {
        for (m mVar : mVarArr) {
            this.f46282a.put(mVar.a(), mVar);
        }
    }

    public static n a() {
        return f46281b;
    }

    public m b(String str) {
        return this.f46282a.get(str);
    }
}
