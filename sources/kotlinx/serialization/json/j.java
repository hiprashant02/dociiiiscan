package kotlinx.serialization.json;

import hl.t0;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.g0;
/* compiled from: JsonElement.kt */
/* loaded from: classes5.dex */
public final class j {
    public static final x a(Boolean bool) {
        if (bool == null) {
            return s.f48187c;
        }
        return new p(bool, false);
    }

    public static final x b(Number number) {
        if (number == null) {
            return s.f48187c;
        }
        return new p(number, false);
    }

    public static final x c(String str) {
        if (str == null) {
            return s.f48187c;
        }
        return new p(str, true);
    }

    private static final Void d(h hVar, String str) {
        throw new IllegalArgumentException("Element " + g0.b(hVar.getClass()) + " is not a " + str);
    }

    public static final Boolean e(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        return t0.d(xVar.a());
    }

    public static final String f(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        if (xVar instanceof s) {
            return null;
        }
        return xVar.a();
    }

    public static final double g(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        return Double.parseDouble(xVar.a());
    }

    public static final Double h(x xVar) {
        Double n10;
        kotlin.jvm.internal.r.g(xVar, "<this>");
        n10 = kotlin.text.s.n(xVar.a());
        return n10;
    }

    public static final float i(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        return Float.parseFloat(xVar.a());
    }

    public static final int j(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        return Integer.parseInt(xVar.a());
    }

    public static final u k(h hVar) {
        u uVar;
        kotlin.jvm.internal.r.g(hVar, "<this>");
        if (hVar instanceof u) {
            uVar = (u) hVar;
        } else {
            uVar = null;
        }
        if (uVar != null) {
            return uVar;
        }
        d(hVar, "JsonObject");
        throw new KotlinNothingValueException();
    }

    public static final x l(h hVar) {
        x xVar;
        kotlin.jvm.internal.r.g(hVar, "<this>");
        if (hVar instanceof x) {
            xVar = (x) hVar;
        } else {
            xVar = null;
        }
        if (xVar != null) {
            return xVar;
        }
        d(hVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final long m(x xVar) {
        kotlin.jvm.internal.r.g(xVar, "<this>");
        return Long.parseLong(xVar.a());
    }

    public static final Long n(x xVar) {
        Long r10;
        kotlin.jvm.internal.r.g(xVar, "<this>");
        r10 = kotlin.text.t.r(xVar.a());
        return r10;
    }
}
