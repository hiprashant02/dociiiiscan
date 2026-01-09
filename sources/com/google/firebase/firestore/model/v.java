package com.google.firebase.firestore.model;

import com.google.firestore.v1.Value;
import com.google.protobuf.NullValue;
import com.google.protobuf.r1;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import xc.w;
/* compiled from: Values.java */
/* loaded from: classes2.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public static final Value f19132a = Value.z().g(Double.NaN).build();

    /* renamed from: b  reason: collision with root package name */
    public static final Value f19133b;

    /* renamed from: c  reason: collision with root package name */
    public static final Value f19134c;

    /* renamed from: d  reason: collision with root package name */
    private static final Value f19135d;

    /* renamed from: e  reason: collision with root package name */
    public static final Value f19136e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Values.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19137a;

        static {
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            f19137a = iArr;
            try {
                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19137a[Value.ValueTypeCase.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19137a[Value.ValueTypeCase.INTEGER_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19137a[Value.ValueTypeCase.DOUBLE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19137a[Value.ValueTypeCase.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19137a[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19137a[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19137a[Value.ValueTypeCase.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19137a[Value.ValueTypeCase.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19137a[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19137a[Value.ValueTypeCase.MAP_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    static {
        Value build = Value.z().l(NullValue.NULL_VALUE).build();
        f19133b = build;
        f19134c = build;
        Value build2 = Value.z().o("__max__").build();
        f19135d = build2;
        f19136e = Value.z().j(com.google.firestore.v1.i.l().d("__type__", build2)).build();
    }

    public static boolean A(Value value) {
        if (!v(value) && !u(value)) {
            return false;
        }
        return true;
    }

    public static boolean B(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.REFERENCE_VALUE) {
            return true;
        }
        return false;
    }

    public static int C(Value value, boolean z10, Value value2, boolean z11) {
        int i10 = i(value, value2);
        if (i10 != 0) {
            return i10;
        }
        if (z10 && !z11) {
            return -1;
        }
        if (!z10 && z11) {
            return 1;
        }
        return 0;
    }

    private static boolean D(Value value, Value value2) {
        Value.ValueTypeCase y10 = value.y();
        Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        if (y10 == valueTypeCase && value2.y() == valueTypeCase) {
            if (value.t() == value2.t()) {
                return true;
            }
            return false;
        }
        Value.ValueTypeCase y11 = value.y();
        Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        if (y11 == valueTypeCase2 && value2.y() == valueTypeCase2 && Double.doubleToLongBits(value.r()) == Double.doubleToLongBits(value2.r())) {
            return true;
        }
        return false;
    }

    private static boolean E(Value value, Value value2) {
        com.google.firestore.v1.i u10 = value.u();
        com.google.firestore.v1.i u11 = value2.u();
        if (u10.e() != u11.e()) {
            return false;
        }
        for (Map.Entry<String, Value> entry : u10.f().entrySet()) {
            if (!q(entry.getValue(), u11.f().get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static Value F(f fVar, k kVar) {
        return Value.z().m(String.format("projects/%s/databases/%s/documents/%s", fVar.e(), fVar.d(), kVar.toString())).build();
    }

    public static int G(Value value) {
        switch (a.f19137a[value.y().ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 3;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                if (s.c(value)) {
                    return 4;
                }
                if (x(value)) {
                    return Integer.MAX_VALUE;
                }
                return 10;
            default:
                throw xc.b.a("Invalid value type: " + value.y(), new Object[0]);
        }
    }

    public static int H(Value value, boolean z10, Value value2, boolean z11) {
        int i10 = i(value, value2);
        if (i10 != 0) {
            return i10;
        }
        if (z10 && !z11) {
            return 1;
        }
        if (!z10 && z11) {
            return -1;
        }
        return 0;
    }

    private static boolean a(Value value, Value value2) {
        com.google.firestore.v1.a n10 = value.n();
        com.google.firestore.v1.a n11 = value2.n();
        if (n10.k() != n11.k()) {
            return false;
        }
        for (int i10 = 0; i10 < n10.k(); i10++) {
            if (!q(n10.j(i10), n11.j(i10))) {
                return false;
            }
        }
        return true;
    }

    public static String b(Value value) {
        StringBuilder sb2 = new StringBuilder();
        h(sb2, value);
        return sb2.toString();
    }

    private static void c(StringBuilder sb2, com.google.firestore.v1.a aVar) {
        sb2.append(b9.i.f23666d);
        for (int i10 = 0; i10 < aVar.k(); i10++) {
            h(sb2, aVar.j(i10));
            if (i10 != aVar.k() - 1) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        sb2.append(b9.i.f23668e);
    }

    private static void d(StringBuilder sb2, de.a aVar) {
        sb2.append(String.format("geo(%s,%s)", Double.valueOf(aVar.f()), Double.valueOf(aVar.g())));
    }

    private static void e(StringBuilder sb2, com.google.firestore.v1.i iVar) {
        ArrayList<String> arrayList = new ArrayList(iVar.f().keySet());
        Collections.sort(arrayList);
        sb2.append("{");
        boolean z10 = true;
        for (String str : arrayList) {
            if (!z10) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            } else {
                z10 = false;
            }
            sb2.append(str);
            sb2.append(":");
            h(sb2, iVar.h(str));
        }
        sb2.append("}");
    }

    private static void f(StringBuilder sb2, Value value) {
        xc.b.d(B(value), "Value should be a ReferenceValue", new Object[0]);
        sb2.append(k.e(value.v()));
    }

    private static void g(StringBuilder sb2, r1 r1Var) {
        sb2.append(String.format("time(%s,%s)", Long.valueOf(r1Var.getSeconds()), Integer.valueOf(r1Var.getNanos())));
    }

    private static void h(StringBuilder sb2, Value value) {
        switch (a.f19137a[value.y().ordinal()]) {
            case 1:
                sb2.append("null");
                return;
            case 2:
                sb2.append(value.o());
                return;
            case 3:
                sb2.append(value.t());
                return;
            case 4:
                sb2.append(value.r());
                return;
            case 5:
                g(sb2, value.x());
                return;
            case 6:
                sb2.append(value.w());
                return;
            case 7:
                sb2.append(w.y(value.p()));
                return;
            case 8:
                f(sb2, value);
                return;
            case 9:
                d(sb2, value.s());
                return;
            case 10:
                c(sb2, value.n());
                return;
            case 11:
                e(sb2, value.u());
                return;
            default:
                throw xc.b.a("Invalid value type: " + value.y(), new Object[0]);
        }
    }

    public static int i(Value value, Value value2) {
        int G = G(value);
        int G2 = G(value2);
        if (G != G2) {
            return w.k(G, G2);
        }
        if (G != Integer.MAX_VALUE) {
            switch (G) {
                case 0:
                    break;
                case 1:
                    return w.g(value.o(), value2.o());
                case 2:
                    return m(value, value2);
                case 3:
                    return o(value.x(), value2.x());
                case 4:
                    return o(s.a(value), s.a(value2));
                case 5:
                    return value.w().compareTo(value2.w());
                case 6:
                    return w.i(value.p(), value2.p());
                case 7:
                    return n(value.v(), value2.v());
                case 8:
                    return k(value.s(), value2.s());
                case 9:
                    return j(value.n(), value2.n());
                case 10:
                    return l(value.u(), value2.u());
                default:
                    throw xc.b.a("Invalid value type: " + G, new Object[0]);
            }
        }
        return 0;
    }

    private static int j(com.google.firestore.v1.a aVar, com.google.firestore.v1.a aVar2) {
        int min = Math.min(aVar.k(), aVar2.k());
        for (int i10 = 0; i10 < min; i10++) {
            int i11 = i(aVar.j(i10), aVar2.j(i10));
            if (i11 != 0) {
                return i11;
            }
        }
        return w.k(aVar.k(), aVar2.k());
    }

    private static int k(de.a aVar, de.a aVar2) {
        int j10 = w.j(aVar.f(), aVar2.f());
        if (j10 == 0) {
            return w.j(aVar.g(), aVar2.g());
        }
        return j10;
    }

    private static int l(com.google.firestore.v1.i iVar, com.google.firestore.v1.i iVar2) {
        Iterator it2 = new TreeMap(iVar.f()).entrySet().iterator();
        Iterator it3 = new TreeMap(iVar2.f()).entrySet().iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Map.Entry entry2 = (Map.Entry) it3.next();
            int compareTo = ((String) entry.getKey()).compareTo((String) entry2.getKey());
            if (compareTo != 0) {
                return compareTo;
            }
            int i10 = i((Value) entry.getValue(), (Value) entry2.getValue());
            if (i10 != 0) {
                return i10;
            }
        }
        return w.g(it2.hasNext(), it3.hasNext());
    }

    private static int m(Value value, Value value2) {
        Value.ValueTypeCase y10 = value.y();
        Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.DOUBLE_VALUE;
        if (y10 == valueTypeCase) {
            double r10 = value.r();
            if (value2.y() == valueTypeCase) {
                return w.j(r10, value2.r());
            }
            if (value2.y() == Value.ValueTypeCase.INTEGER_VALUE) {
                return w.m(r10, value2.t());
            }
        } else {
            Value.ValueTypeCase y11 = value.y();
            Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.INTEGER_VALUE;
            if (y11 == valueTypeCase2) {
                long t10 = value.t();
                if (value2.y() == valueTypeCase2) {
                    return w.l(t10, value2.t());
                }
                if (value2.y() == valueTypeCase) {
                    return w.m(value2.r(), t10) * (-1);
                }
            }
        }
        throw xc.b.a("Unexpected values: %s vs %s", value, value2);
    }

    private static int n(String str, String str2) {
        String[] split = str.split("/", -1);
        String[] split2 = str2.split("/", -1);
        int min = Math.min(split.length, split2.length);
        for (int i10 = 0; i10 < min; i10++) {
            int compareTo = split[i10].compareTo(split2[i10]);
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return w.k(split.length, split2.length);
    }

    private static int o(r1 r1Var, r1 r1Var2) {
        int l10 = w.l(r1Var.getSeconds(), r1Var2.getSeconds());
        if (l10 != 0) {
            return l10;
        }
        return w.k(r1Var.getNanos(), r1Var2.getNanos());
    }

    public static boolean p(ld.a aVar, Value value) {
        for (Value value2 : aVar.a()) {
            if (q(value2, value)) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(Value value, Value value2) {
        int G;
        if (value == value2) {
            return true;
        }
        if (value == null || value2 == null || (G = G(value)) != G(value2)) {
            return false;
        }
        if (G != 2) {
            if (G != 4) {
                if (G == Integer.MAX_VALUE) {
                    return true;
                }
                if (G != 9) {
                    if (G != 10) {
                        return value.equals(value2);
                    }
                    return E(value, value2);
                }
                return a(value, value2);
            }
            return s.a(value).equals(s.a(value2));
        }
        return D(value, value2);
    }

    public static Value r(Value.ValueTypeCase valueTypeCase) {
        switch (a.f19137a[valueTypeCase.ordinal()]) {
            case 1:
                return f19133b;
            case 2:
                return Value.z().d(false).build();
            case 3:
            case 4:
                return Value.z().g(Double.NaN).build();
            case 5:
                return Value.z().p(r1.newBuilder().setSeconds(Long.MIN_VALUE)).build();
            case 6:
                return Value.z().o("").build();
            case 7:
                return Value.z().e(com.google.protobuf.k.EMPTY).build();
            case 8:
                return F(f.f19110c, k.c());
            case 9:
                return Value.z().h(de.a.h().b(-90.0d).c(-180.0d)).build();
            case 10:
                return Value.z().c(com.google.firestore.v1.a.i()).build();
            case 11:
                return Value.z().k(com.google.firestore.v1.i.d()).build();
            default:
                throw new IllegalArgumentException("Unknown value type: " + valueTypeCase);
        }
    }

    public static Value s(Value.ValueTypeCase valueTypeCase) {
        switch (a.f19137a[valueTypeCase.ordinal()]) {
            case 1:
                return r(Value.ValueTypeCase.BOOLEAN_VALUE);
            case 2:
                return r(Value.ValueTypeCase.INTEGER_VALUE);
            case 3:
            case 4:
                return r(Value.ValueTypeCase.TIMESTAMP_VALUE);
            case 5:
                return r(Value.ValueTypeCase.STRING_VALUE);
            case 6:
                return r(Value.ValueTypeCase.BYTES_VALUE);
            case 7:
                return r(Value.ValueTypeCase.REFERENCE_VALUE);
            case 8:
                return r(Value.ValueTypeCase.GEO_POINT_VALUE);
            case 9:
                return r(Value.ValueTypeCase.ARRAY_VALUE);
            case 10:
                return r(Value.ValueTypeCase.MAP_VALUE);
            case 11:
                return f19136e;
            default:
                throw new IllegalArgumentException("Unknown value type: " + valueTypeCase);
        }
    }

    public static boolean t(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.ARRAY_VALUE) {
            return true;
        }
        return false;
    }

    public static boolean u(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.DOUBLE_VALUE) {
            return true;
        }
        return false;
    }

    public static boolean v(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.INTEGER_VALUE) {
            return true;
        }
        return false;
    }

    public static boolean w(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.MAP_VALUE) {
            return true;
        }
        return false;
    }

    public static boolean x(Value value) {
        return f19135d.equals(value.u().f().get("__type__"));
    }

    public static boolean y(Value value) {
        if (value != null && Double.isNaN(value.r())) {
            return true;
        }
        return false;
    }

    public static boolean z(Value value) {
        if (value != null && value.y() == Value.ValueTypeCase.NULL_VALUE) {
            return true;
        }
        return false;
    }
}
