package gl;

import java.util.Arrays;
import java.util.Iterator;
/* compiled from: PluginGeneratedSerialDescriptor.kt */
/* loaded from: classes5.dex */
public final class r1 {
    public static final int a(el.f fVar, el.f[] typeParams) {
        int i10;
        kotlin.jvm.internal.r.g(fVar, "<this>");
        kotlin.jvm.internal.r.g(typeParams, "typeParams");
        int hashCode = (fVar.i().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable<el.f> a10 = el.h.a(fVar);
        Iterator<el.f> it2 = a10.iterator();
        int i11 = 1;
        int i12 = 1;
        while (true) {
            int i13 = 0;
            if (!it2.hasNext()) {
                break;
            }
            int i14 = i12 * 31;
            String i15 = it2.next().i();
            if (i15 != null) {
                i13 = i15.hashCode();
            }
            i12 = i14 + i13;
        }
        for (el.f fVar2 : a10) {
            int i16 = i11 * 31;
            el.j d10 = fVar2.d();
            if (d10 != null) {
                i10 = d10.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i16 + i10;
        }
        return (((hashCode * 31) + i12) * 31) + i11;
    }
}
