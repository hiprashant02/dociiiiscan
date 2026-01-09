package sc;

import com.google.firebase.firestore.model.r;
import com.google.firebase.firestore.model.v;
import com.google.firestore.v1.Value;
import com.google.firestore.v1.i;
import com.google.protobuf.r1;
import java.util.Map;
/* compiled from: FirestoreIndexValueWriter.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f52371a = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FirestoreIndexValueWriter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f52372a;

        static {
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            f52372a = iArr;
            try {
                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52372a[Value.ValueTypeCase.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52372a[Value.ValueTypeCase.DOUBLE_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52372a[Value.ValueTypeCase.INTEGER_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f52372a[Value.ValueTypeCase.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f52372a[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f52372a[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f52372a[Value.ValueTypeCase.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f52372a[Value.ValueTypeCase.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f52372a[Value.ValueTypeCase.MAP_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f52372a[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private c() {
    }

    private void a(com.google.firestore.v1.a aVar, b bVar) {
        i(bVar, 50);
        for (Value value : aVar.a()) {
            f(value, bVar);
        }
    }

    private void b(String str, b bVar) {
        i(bVar, 37);
        r o10 = r.o(str);
        int j10 = o10.j();
        for (int i10 = 5; i10 < j10; i10++) {
            String g10 = o10.g(i10);
            i(bVar, 60);
            h(g10, bVar);
        }
    }

    private void c(i iVar, b bVar) {
        i(bVar, 55);
        for (Map.Entry<String, Value> entry : iVar.f().entrySet()) {
            d(entry.getKey(), bVar);
            f(entry.getValue(), bVar);
        }
    }

    private void d(String str, b bVar) {
        i(bVar, 25);
        h(str, bVar);
    }

    private void f(Value value, b bVar) {
        long j10;
        switch (a.f52372a[value.y().ordinal()]) {
            case 1:
                i(bVar, 5);
                return;
            case 2:
                i(bVar, 10);
                if (value.o()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                bVar.d(j10);
                return;
            case 3:
                double r10 = value.r();
                if (Double.isNaN(r10)) {
                    i(bVar, 13);
                    return;
                }
                i(bVar, 15);
                if (r10 == -0.0d) {
                    bVar.b(0.0d);
                    return;
                } else {
                    bVar.b(r10);
                    return;
                }
            case 4:
                i(bVar, 15);
                bVar.b(value.t());
                return;
            case 5:
                r1 x10 = value.x();
                i(bVar, 20);
                bVar.d(x10.getSeconds());
                bVar.d(x10.getNanos());
                return;
            case 6:
                d(value.w(), bVar);
                g(bVar);
                return;
            case 7:
                i(bVar, 30);
                bVar.a(value.p());
                g(bVar);
                return;
            case 8:
                b(value.v(), bVar);
                return;
            case 9:
                de.a s10 = value.s();
                i(bVar, 45);
                bVar.b(s10.f());
                bVar.b(s10.g());
                return;
            case 10:
                if (v.x(value)) {
                    i(bVar, Integer.MAX_VALUE);
                    return;
                }
                c(value.u(), bVar);
                g(bVar);
                return;
            case 11:
                a(value.n(), bVar);
                g(bVar);
                return;
            default:
                throw new IllegalArgumentException("unknown index value type " + value.y());
        }
    }

    private void g(b bVar) {
        bVar.d(2L);
    }

    private void h(String str, b bVar) {
        bVar.e(str);
    }

    private void i(b bVar, int i10) {
        bVar.d(i10);
    }

    public void e(Value value, b bVar) {
        f(value, bVar);
        bVar.c();
    }
}
