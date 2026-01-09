package io.grpc;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import io.grpc.k;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: DecompressorRegistry.java */
/* loaded from: classes5.dex */
public final class s {

    /* renamed from: c  reason: collision with root package name */
    static final com.google.common.base.h f46544c = com.google.common.base.h.f(',');

    /* renamed from: d  reason: collision with root package name */
    private static final s f46545d = a().f(new k.a(), true).f(k.b.f46247a, false);

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f46546a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f46547b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecompressorRegistry.java */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final r f46548a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f46549b;

        a(r rVar, boolean z10) {
            this.f46548a = (r) com.google.common.base.o.o(rVar, "decompressor");
            this.f46549b = z10;
        }
    }

    private s(r rVar, boolean z10, s sVar) {
        String a10 = rVar.a();
        com.google.common.base.o.e(!a10.contains(SchemaConstants.SEPARATOR_COMMA), "Comma is currently not allowed in message encoding");
        int size = sVar.f46546a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(sVar.f46546a.containsKey(rVar.a()) ? size : size + 1);
        for (a aVar : sVar.f46546a.values()) {
            String a11 = aVar.f46548a.a();
            if (!a11.equals(a10)) {
                linkedHashMap.put(a11, new a(aVar.f46548a, aVar.f46549b));
            }
        }
        linkedHashMap.put(a10, new a(rVar, z10));
        this.f46546a = Collections.unmodifiableMap(linkedHashMap);
        this.f46547b = f46544c.d(b()).getBytes(Charset.forName("US-ASCII"));
    }

    public static s a() {
        return new s();
    }

    public static s c() {
        return f46545d;
    }

    public Set<String> b() {
        HashSet hashSet = new HashSet(this.f46546a.size());
        for (Map.Entry<String, a> entry : this.f46546a.entrySet()) {
            if (entry.getValue().f46549b) {
                hashSet.add(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] d() {
        return this.f46547b;
    }

    public r e(String str) {
        a aVar = this.f46546a.get(str);
        if (aVar != null) {
            return aVar.f46548a;
        }
        return null;
    }

    public s f(r rVar, boolean z10) {
        return new s(rVar, z10, this);
    }

    private s() {
        this.f46546a = new LinkedHashMap(0);
        this.f46547b = new byte[0];
    }
}
