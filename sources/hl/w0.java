package hl;

import el.j;
import el.k;
import kotlinx.serialization.json.internal.WriteMode;
/* compiled from: WriteMode.kt */
/* loaded from: classes5.dex */
public final class w0 {
    public static final el.f a(el.f fVar, il.c module) {
        el.f a10;
        kotlin.jvm.internal.r.g(fVar, "<this>");
        kotlin.jvm.internal.r.g(module, "module");
        if (kotlin.jvm.internal.r.b(fVar.d(), j.a.f42176a)) {
            el.f b10 = el.b.b(module, fVar);
            if (b10 != null && (a10 = a(b10, module)) != null) {
                return a10;
            }
            return fVar;
        } else if (fVar.isInline()) {
            return a(fVar.h(0), module);
        } else {
            return fVar;
        }
    }

    public static final WriteMode b(kotlinx.serialization.json.a aVar, el.f desc) {
        kotlin.jvm.internal.r.g(aVar, "<this>");
        kotlin.jvm.internal.r.g(desc, "desc");
        el.j d10 = desc.d();
        if (d10 instanceof el.d) {
            return WriteMode.POLY_OBJ;
        }
        if (kotlin.jvm.internal.r.b(d10, k.b.f42179a)) {
            return WriteMode.LIST;
        }
        if (kotlin.jvm.internal.r.b(d10, k.c.f42180a)) {
            el.f a10 = a(desc.h(0), aVar.a());
            el.j d11 = a10.d();
            if (!(d11 instanceof el.e) && !kotlin.jvm.internal.r.b(d11, j.b.f42177a)) {
                if (aVar.e().b()) {
                    return WriteMode.LIST;
                }
                throw y.d(a10);
            }
            return WriteMode.MAP;
        }
        return WriteMode.OBJ;
    }
}
