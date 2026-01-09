package io.grpc;

import com.ironsource.b9;
import io.grpc.a;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: EquivalentAddressGroup.java */
/* loaded from: classes5.dex */
public final class u {

    /* renamed from: d  reason: collision with root package name */
    public static final a.c<String> f46562d = a.c.a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* renamed from: a  reason: collision with root package name */
    private final List<SocketAddress> f46563a;

    /* renamed from: b  reason: collision with root package name */
    private final a f46564b;

    /* renamed from: c  reason: collision with root package name */
    private final int f46565c;

    public u(List<SocketAddress> list) {
        this(list, a.f45270c);
    }

    public List<SocketAddress> a() {
        return this.f46563a;
    }

    public a b() {
        return this.f46564b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f46563a.size() != uVar.f46563a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f46563a.size(); i10++) {
            if (!this.f46563a.get(i10).equals(uVar.f46563a.get(i10))) {
                return false;
            }
        }
        if (!this.f46564b.equals(uVar.f46564b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f46565c;
    }

    public String toString() {
        return b9.i.f23666d + this.f46563a + "/" + this.f46564b + b9.i.f23668e;
    }

    public u(List<SocketAddress> list, a aVar) {
        com.google.common.base.o.e(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f46563a = unmodifiableList;
        this.f46564b = (a) com.google.common.base.o.o(aVar, "attrs");
        this.f46565c = unmodifiableList.hashCode();
    }

    public u(SocketAddress socketAddress) {
        this(socketAddress, a.f45270c);
    }

    public u(SocketAddress socketAddress, a aVar) {
        this(Collections.singletonList(socketAddress), aVar);
    }
}
