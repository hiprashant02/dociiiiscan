package el;

import gl.z1;
import kotlin.jvm.internal.r;
/* compiled from: ContextAware.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final pk.c<?> a(f fVar) {
        r.g(fVar, "<this>");
        if (fVar instanceof c) {
            return ((c) fVar).f42142b;
        }
        if (fVar instanceof z1) {
            return a(((z1) fVar).k());
        }
        return null;
    }

    public static final f b(il.c cVar, f descriptor) {
        cl.c c10;
        r.g(cVar, "<this>");
        r.g(descriptor, "descriptor");
        pk.c<?> a10 = a(descriptor);
        if (a10 == null || (c10 = il.c.c(cVar, a10, null, 2, null)) == null) {
            return null;
        }
        return c10.getDescriptor();
    }

    public static final f c(f fVar, pk.c<?> context) {
        r.g(fVar, "<this>");
        r.g(context, "context");
        return new c(fVar, context);
    }
}
