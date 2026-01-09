package gl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.SerializationException;
/* compiled from: Platform.common.kt */
/* loaded from: classes5.dex */
public final class o1 {

    /* renamed from: a  reason: collision with root package name */
    private static final el.f[] f43924a = new el.f[0];

    public static final Set<String> a(el.f fVar) {
        kotlin.jvm.internal.r.g(fVar, "<this>");
        if (fVar instanceof n) {
            return ((n) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.e());
        int e10 = fVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            hashSet.add(fVar.f(i10));
        }
        return hashSet;
    }

    public static final el.f[] b(List<? extends el.f> list) {
        boolean z10;
        List<? extends el.f> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new el.f[0]);
            kotlin.jvm.internal.r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            el.f[] fVarArr = (el.f[]) array;
            if (fVarArr != null) {
                return fVarArr;
            }
        }
        return f43924a;
    }

    public static final pk.c<Object> c(pk.k kVar) {
        kotlin.jvm.internal.r.g(kVar, "<this>");
        pk.d d10 = kVar.d();
        if (d10 instanceof pk.c) {
            return (pk.c) d10;
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + d10).toString());
    }

    public static final Void d(pk.c<?> cVar) {
        kotlin.jvm.internal.r.g(cVar, "<this>");
        throw new SerializationException("Serializer for class '" + cVar.e() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}
