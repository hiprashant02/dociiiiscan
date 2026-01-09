package kotlinx.serialization.json;

import hl.t0;
import kotlin.jvm.internal.g0;
/* compiled from: JsonElement.kt */
/* loaded from: classes5.dex */
public final class p extends x {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f48183c;

    /* renamed from: d  reason: collision with root package name */
    private final String f48184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Object body, boolean z10) {
        super(null);
        kotlin.jvm.internal.r.g(body, "body");
        this.f48183c = z10;
        this.f48184d = body.toString();
    }

    @Override // kotlinx.serialization.json.x
    public String a() {
        return this.f48184d;
    }

    public boolean b() {
        return this.f48183c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.r.b(g0.b(p.class), g0.b(obj.getClass()))) {
            return false;
        }
        p pVar = (p) obj;
        if (b() == pVar.b() && kotlin.jvm.internal.r.b(a(), pVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (Boolean.hashCode(b()) * 31) + a().hashCode();
    }

    @Override // kotlinx.serialization.json.x
    public String toString() {
        if (b()) {
            StringBuilder sb2 = new StringBuilder();
            t0.c(sb2, a());
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "StringBuilder().apply(builderAction).toString()");
            return sb3;
        }
        return a();
    }
}
