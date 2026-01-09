package hl;

import java.util.Set;
/* compiled from: StreamingJsonEncoder.kt */
/* loaded from: classes5.dex */
public final class r0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<el.f> f44633a;

    static {
        Set<el.f> g10;
        g10 = yj.r0.g(dl.a.E(xj.x.f54875b).getDescriptor(), dl.a.F(xj.z.f54880b).getDescriptor(), dl.a.D(xj.v.f54870b).getDescriptor(), dl.a.G(xj.c0.f54834b).getDescriptor());
        f44633a = g10;
    }

    public static final boolean a(el.f fVar) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        if (fVar.isInline() && f44633a.contains(fVar)) {
            return true;
        }
        return false;
    }
}
