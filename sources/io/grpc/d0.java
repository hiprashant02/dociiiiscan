package io.grpc;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: InternalLogId.java */
/* loaded from: classes5.dex */
public final class d0 {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicLong f45294d = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    private final String f45295a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45296b;

    /* renamed from: c  reason: collision with root package name */
    private final long f45297c;

    d0(String str, String str2, long j10) {
        com.google.common.base.o.o(str, "typeName");
        com.google.common.base.o.e(!str.isEmpty(), "empty type");
        this.f45295a = str;
        this.f45296b = str2;
        this.f45297c = j10;
    }

    public static d0 a(Class<?> cls, String str) {
        return b(c(cls), str);
    }

    public static d0 b(String str, String str2) {
        return new d0(str, str2, e());
    }

    private static String c(Class<?> cls) {
        String simpleName = ((Class) com.google.common.base.o.o(cls, "type")).getSimpleName();
        if (!simpleName.isEmpty()) {
            return simpleName;
        }
        return cls.getName().substring(cls.getPackage().getName().length() + 1);
    }

    static long e() {
        return f45294d.incrementAndGet();
    }

    public long d() {
        return this.f45297c;
    }

    public String f() {
        return this.f45295a + "<" + this.f45297c + ">";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f());
        if (this.f45296b != null) {
            sb2.append(": (");
            sb2.append(this.f45296b);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
