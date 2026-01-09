package io.grpc.internal;

import io.grpc.q0;
import java.net.URI;
/* compiled from: DnsNameResolverProvider.java */
/* loaded from: classes5.dex */
public final class b0 extends io.grpc.r0 {
    @Override // io.grpc.q0.d
    public String a() {
        return "dns";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.r0
    public boolean d() {
        return true;
    }

    @Override // io.grpc.r0
    public int e() {
        return 5;
    }

    @Override // io.grpc.q0.d
    /* renamed from: f */
    public DnsNameResolver b(URI uri, q0.b bVar) {
        if ("dns".equals(uri.getScheme())) {
            String str = (String) com.google.common.base.o.o(uri.getPath(), "targetPath");
            com.google.common.base.o.k(str.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", str, uri);
            return new DnsNameResolver(uri.getAuthority(), str.substring(1), bVar, GrpcUtil.f45358t, com.google.common.base.s.c(), io.grpc.g0.a(b0.class.getClassLoader()));
        }
        return null;
    }
}
